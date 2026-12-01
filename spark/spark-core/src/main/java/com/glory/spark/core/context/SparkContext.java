/*
 * Copyright (c) 2025-2026. Lorem ipsum dolor sit amet, consectetur adipiscing elit.
 * Morbi non lorem porttitor neque feugiat blandit. Ut vitae ipsum eget quam lacinia accumsan.
 * Etiam sed turpis ac ipsum condimentum fringilla. Maecenas magna.
 * Proin dapibus sapien vel ante. Aliquam erat volutpat. Pellentesque sagittis ligula eget metus.
 * Vestibulum commodo. Ut rhoncus gravida arcu.
 */

package com.glory.spark.core.context;


import com.fasterxml.jackson.annotation.JsonIgnore;
import com.glory.foundation.delegate.domain.DelegateContext;
import com.glory.spark.core.domain.SparkResult;
import com.glory.spark.core.domain.SparkTaskSpec;
import com.glory.spark.core.domain.SparkCodeSpec;
import com.glory.spark.core.domain.type.ConditionMode;
import com.glory.spark.core.domain.type.RetryStrategy;
import com.glory.spark.core.domain.type.SourceFrom;
import com.glory.spark.core.snapshot.domain.bo.SnapshotBo;
import com.glory.spark.core.snapshot.listener.SnapshotListener;
import org.jspecify.annotations.NonNull;
import org.springframework.util.Assert;
import org.springframework.util.StringUtils;

import java.time.LocalDateTime;
import java.util.*;

/**spark flow context
 * @author : YY
 * @date : 2025/10/28
 * @descprition :
 *
 */

@SuppressWarnings({"rawtypes","unchecked"})
public class SparkContext <T> extends DelegateContext {

    private T context;//master object of flow context
    private Object refObj;//the second object
    private String sparkCode;//require,the only identify of triggering
    private String taskCode;//unique identification of specific task
    private String type;//task category
	private String serialId;
	private int conditionMode = SparkConstant.PARAMETER_MODE_SPARK;
    private SourceFrom source = SourceFrom.Online;//trigger source
    private RetryStrategy retryStrategy;//compensate category
    private LocalDateTime processDate;
    private SparkCodeSpec sparkCodeSpec;
    private SparkTaskSpec taskSpec;
	private final Map<String, SparkTaskSpec> taskMap = new HashMap<>();
    private final Map<String, Object> properties = new HashMap<>(8);
    private String exceptionStrategy ;
    private SnapshotBo snapshotBo;
    @JsonIgnore
    private transient SnapshotListener listener;
    @JsonIgnore
    private transient SparkResult result;
    @JsonIgnore
    private transient SparkCodeCallback codeCallback=(spec)->{};
    @JsonIgnore
    private transient SparkTaskCallback taskCallback = (spec)->{};
    public T getContext() {
        return context;
    }

    public SparkContext<T> setContext(T context) {
        this.context = context;
        return this;
    }

    public <O> O getRefObj() {
        return (O) refObj;
    }

    public void setRefObj(Object refObj) {
        this.refObj = refObj;
    }

    public String getSparkCode() {
        return sparkCode;
    }

    public SparkContext<T> setSparkCode(String sparkCode) {
        this.sparkCode = sparkCode;
        return this;
    }

    public String getTaskCode() {
        return taskCode;
    }

    public void setTaskCode(String taskCode) {
        this.taskCode = taskCode;
    }

    public String getType() {
        return type;
    }

    public SparkContext<T>  setType(String type) {
        this.type = type;
        return this;
    }

	public String getSerialId() {
		if (!StringUtils.hasLength(serialId)){
			serialId = UUID.randomUUID().toString();
		}
		return serialId;
	}

	public void setSerialId(String serialId) {
		this.serialId = serialId;
    }

	public SourceFrom getSource() {
        return source;
    }

    public SparkContext<T> setSource(SourceFrom source) {
        this.source = source;
        return this;
    }

    public RetryStrategy getRetryStrategy() {
        return retryStrategy;
    }

    public void setRetryStrategy(RetryStrategy retryStrategy) {
        this.retryStrategy = retryStrategy;
    }

    public LocalDateTime getProcessDate() {
        return processDate;
    }

    public void setProcessDate(LocalDateTime processDate) {
        this.processDate = processDate;
    }

    public Map<String, Object> getProperties() {
        return properties;
    }

    public void setProperties(Map<String, Object> properties) {
        this.properties.putAll(properties);
    }

    public void addProperty(@NonNull String key, Object value){
        properties.put(key,value);
    }

    public <V> V getProperty(@NonNull String key){
        return (V) properties.get(key);
    }

    public String getExceptionStrategy() {
        return exceptionStrategy;
    }

    public void setExceptionStrategy(String exceptionStrategy) {
        this.exceptionStrategy = exceptionStrategy;
    }

    public SnapshotListener getListener() {
        return listener;
    }

    public void setListener(SnapshotListener listener) {
        this.listener = listener;
    }

    public SparkResult getResult() {
        return result;
    }

    public void setResult(SparkResult result) {
        this.result = result;
    }

    public SparkCodeSpec getSparkCodeSpec() {
        return sparkCodeSpec;
    }

    public void setSparkCodeSpec(SparkCodeSpec sparkCodeSpec) {
        this.sparkCodeSpec = sparkCodeSpec;
    }

    @JsonIgnore
    public List<SparkTaskSpec> getSparkTasks() {
        return sparkCodeSpec.getTaskSpecs(this);
    }

    public SparkTaskSpec getTaskSpec() {
        return taskSpec;
    }

    public void setTaskSpec(SparkTaskSpec taskSpec) {
		Optional.ofNullable(taskSpec).ifPresent(task->{
			Assert.isTrue(!taskMap.containsKey(task.identity())," Task[%s] has been exist".formatted(task.identity()));
			taskMap.put(task.identity(),task);
			this.taskSpec = task;
		});
	}

    public SnapshotBo getSnapshot() {
        return snapshotBo;
    }

    public void setSnapshotBo(SnapshotBo snapshotBo) {
        this.snapshotBo = snapshotBo;
    }

    public SparkCodeCallback getCodeCallback() {
        return codeCallback;
    }

    public void setCodeCallback(@NonNull SparkCodeCallback codeCallback) {
        this.codeCallback = codeCallback;
    }

    public SparkTaskCallback getTaskCallback() {
        return taskCallback;
    }

    public void setTaskCallback(@NonNull SparkTaskCallback taskCallback) {
        this.taskCallback = taskCallback;
    }

    public void addConditionMode(ConditionMode mode){
		this.conditionMode |= mode.getCode();
	}

	public boolean isConditionMode(ConditionMode mode){
		return mode.getCode() ==( this.conditionMode & mode.getCode());
	}

	public int getConditionMode() {
		return conditionMode;
	}

	public SparkContext<T> copy(){
        SparkContext<T> c = new SparkContext<>();
//        BeanUtils.copyProperties(this,c);
        c.setSnapshotBo(snapshotBo);
        c.setTaskSpec(taskSpec);
        c.setSource( source);
        c.setSparkCodeSpec(sparkCodeSpec);
        c.setType( type);
        c.setSparkCode( sparkCode);
        c.setTaskCode( taskCode);
        c.setProperties( properties);
        c.setExceptionStrategy( exceptionStrategy);
        c.setRetryStrategy( retryStrategy);
        c.setProcessDate( processDate);
        c.setSerialId( serialId);
        c.setRefObj( refObj);
        c.setContext( context);
        c.setCondition( getCondition());
        c.conditionMode = conditionMode;
        c.setTenant( getTenant());
        c.taskMap.putAll(taskMap);
        c.listener = listener;
        c.setResult(result);
        c.setCodeCallback(codeCallback);
        c.setTaskCallback(taskCallback);
        return c;
    }

    @Override
    @JsonIgnore
    public Object getValue(String key) {
        if (null != taskSpec && taskSpec.getProperties().containsKey(key)){
            return taskSpec.getValue(key);
        } else if (null != sparkCodeSpec && sparkCodeSpec.getProperties().containsKey(key)) {
            return sparkCodeSpec.getValue(key);
        }
        return properties.get(key);
    }

    public static SparkContext create(String sparkCode){
        SparkContext sparkContext = new SparkContext();
        sparkContext.setSparkCode(sparkCode);
        return sparkContext;
    }

    public static<T> SparkContext<T> create(String sparkCode,T context){
        SparkContext<T> sparkContext = new SparkContext<>();
        sparkContext.setContext(context);
        sparkContext.setSparkCode(sparkCode);
        return sparkContext;
    }

}
