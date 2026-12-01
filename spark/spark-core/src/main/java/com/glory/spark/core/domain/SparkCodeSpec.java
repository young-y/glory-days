/*
 * Copyright (c) 2025. Lorem ipsum dolor sit amet, consectetur adipiscing elit.
 * Morbi non lorem porttitor neque feugiat blandit. Ut vitae ipsum eget quam lacinia accumsan.
 * Etiam sed turpis ac ipsum condimentum fringilla. Maecenas magna.
 * Proin dapibus sapien vel ante. Aliquam erat volutpat. Pellentesque sagittis ligula eget metus.
 * Vestibulum commodo. Ut rhoncus gravida arcu.
 */

package com.glory.spark.core.domain;


import com.fasterxml.jackson.annotation.JsonIgnore;
import com.glory.foundation.basic.domain.PropertyDesc;
import com.glory.spark.core.context.SparkContext;
import com.glory.spark.core.domain.type.SourceFrom;
import com.glory.spark.core.snapshot.domain.bo.SnapshotBo;
import com.glory.spark.domain.core.bo.SparkCodeBo;
import com.glory.spark.core.utils.DateUtils;
import org.jspecify.annotations.NonNull;
import org.springframework.util.Assert;

import java.time.LocalDateTime;
import java.util.*;

/**
 * @author : YY
 * @date : 2025/11/3
 * @descprition :
 *
 */

@SuppressWarnings({"rawtypes", "unchecked"})
public class SparkCodeSpec implements PropertyDesc {

    private String sparkCode;
    private String type;
    private boolean enabled = true;
    private boolean sync = true;
    private String exceptionStrategy;
    private LocalDateTime startEffectiveTime;
    private LocalDateTime endEffectiveTime;
    private final Map<String, Object> properties = new HashMap<>(16);
    @JsonIgnore
    private transient SparkCodeBo sparkCodeBo;
    @JsonIgnore
    private transient SparkContext context;
    @JsonIgnore
    private transient SnapshotBo snapshot;

    public String getSparkCode() {
        return sparkCode;
    }

    public void setSparkCode(String sparkCode) {
        this.sparkCode = sparkCode;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public boolean isEnabled() {
        return enabled;
    }

    public void setEnabled(boolean enabled) {
        this.enabled = enabled;
    }

    public boolean isSync() {
        return sync;
    }

    public void setSync(boolean sync) {
        this.sync = sync;
    }

    public String getExceptionStrategy() {
        return exceptionStrategy;
    }

    public void setExceptionStrategy(String exceptionStrategy) {
        this.exceptionStrategy = exceptionStrategy;
    }

    public LocalDateTime getStartEffectiveTime() {
        return startEffectiveTime;
    }

    public void setStartEffectiveTime(LocalDateTime startEffectiveTime) {
        if (null != this.endEffectiveTime && null != startEffectiveTime) {
            Assert.isTrue(startEffectiveTime.isAfter(endEffectiveTime), "StartTime greater than EndTime.");
        }
        this.startEffectiveTime = startEffectiveTime;
    }

    public LocalDateTime getEndEffectiveTime() {
        return endEffectiveTime;
    }

    public void setEndEffectiveTime(LocalDateTime endEffectiveTime) {
        if (null != this.startEffectiveTime && null != endEffectiveTime) {
            Assert.isTrue(endEffectiveTime.isBefore(this.startEffectiveTime), "EndTimme less than StartTime.");
        }
        this.endEffectiveTime = endEffectiveTime;
    }

    @JsonIgnore
    public boolean isEffective(LocalDateTime dateTime) {
        return isEnabled() && DateUtils.isEffective(startEffectiveTime, endEffectiveTime, dateTime);
    }

    public Map<String, Object> getProperties() {
        return properties;
    }

    public void setProperties(@NonNull Map<String, Object> properties) {
        this.properties.putAll(properties);
    }

    @JsonIgnore
    public SparkCodeSpec addProperty(@NonNull String key, @NonNull Object value) {
        this.properties.put(key, value);
        return this;
    }

    @Override
    @JsonIgnore
    public Object getValue(String key) {
        return properties.get(key);
    }


    public SparkContext getContext() {
        return context;
    }

    public SparkCodeSpec setContext(SparkContext context) {
        this.context = context;
        this.context.setSparkCodeSpec(this);
        return this;
    }


    public SparkCodeBo getSparkCodeBo() {
        return sparkCodeBo;
    }


    public void setSparkCodeBo(SparkCodeBo sparkCodeBo) {
        this.sparkCodeBo = sparkCodeBo;
    }

    public SnapshotBo getSnapshot() {
        return snapshot;
    }

    public void setSnapshot(SnapshotBo snapshot) {
        this.snapshot = snapshot;
    }

    @JsonIgnore
    public String identity() {
        return String.format("TYPE[%s-%s]", sparkCode, type);
    }

    @JsonIgnore
    public <T> SparkContext<T> copy() {
        Assert.hasLength(type, "SparkType is empty.");
        Assert.isTrue(null != context, "SparkContext is null.");
        SparkContext<T> sparkContext = context.copy();
		this.setContext(sparkContext);
        sparkContext.setType(type);
        if (context.getSource() == SourceFrom.Compensate){
            setSnapshot(context.getSnapshot());
        }
//        sparkContext.setSnapshotInfo(context.getSnapshotInfo());
        Optional.ofNullable(exceptionStrategy).ifPresent(sparkContext::setExceptionStrategy);
        return sparkContext;
    }

    @JsonIgnore
    public boolean hasSparkCode() {
        return null != sparkCodeBo;
    }
    @JsonIgnore
    public List<SparkTaskSpec> getTaskSpecs(SparkContext context){
        List<SparkTaskSpec> list = new ArrayList<>();
        Optional.ofNullable(sparkCodeBo.getTasks()).ifPresent(tasks->{
            list.addAll(tasks.stream().map(task -> SparkTaskSpec.create(context,task, this)).toList());
        });
        return list;
    }

    public static SparkCodeSpec create(@NonNull SparkCodeBo sparkCode){
        SparkCodeSpec codeSpec = new SparkCodeSpec();
        codeSpec.setSparkCodeBo(sparkCode);
        codeSpec.setSparkCode(sparkCode.getCode());
        codeSpec.setType(sparkCode.getSparkType().getType());
        codeSpec.setExceptionStrategy(sparkCode.getExceptionStrategy());
        codeSpec.setStartEffectiveTime(sparkCode.getStartEffectiveTime());
        codeSpec.setEndEffectiveTime(sparkCode.getEndEffectiveTime());
        codeSpec.setSync(sparkCode.getSparkType().getSync().isTrue());
        codeSpec.setEnabled(sparkCode.getStatus().isTrue());
        codeSpec.setProperties(sparkCode.getDynamicFields());
        return codeSpec;
    }
}
