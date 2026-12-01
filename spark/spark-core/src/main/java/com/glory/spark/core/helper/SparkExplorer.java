/*
 * Copyright (c) 2026. Lorem ipsum dolor sit amet, consectetur adipiscing elit.
 * Morbi non lorem porttitor neque feugiat blandit. Ut vitae ipsum eget quam lacinia accumsan.
 * Etiam sed turpis ac ipsum condimentum fringilla. Maecenas magna.
 * Proin dapibus sapien vel ante. Aliquam erat volutpat. Pellentesque sagittis ligula eget metus.
 * Vestibulum commodo. Ut rhoncus gravida arcu.
 */

package com.glory.spark.core.helper;

import com.glory.foundation.basic.domain.BooleanEnum;
import com.glory.spark.domain.core.bo.SparkCodeBo;
import com.glory.spark.domain.core.bo.SparkTypeBo;
import com.glory.spark.domain.core.bo.TaskCodeBo;
import org.jspecify.annotations.NonNull;
import org.springframework.stereotype.Component;
import org.springframework.util.Assert;
import org.springframework.util.CollectionUtils;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

/**
 * @author YY
 * @date 2026/11/15
 * @description: TODO
 */
@Component
public class SparkExplorer {
    private final Map<Long, SparkCodeBo> sparkCodes = new HashMap<>();
    private final Map<Long, SparkTypeBo> sparkTypes = new HashMap<>();
    private final Map<Long, TaskCodeBo> taskCodes = new HashMap<>();

    public void registerSparkCode(@NonNull SparkCodeBo sparkCode) {
        Assert.notNull(sparkCode.getListId(), "sparkCode listId cannot be null");
        Assert.notNull(sparkCode.getCode(), "sparkCode code cannot be null");
        Assert.notNull(sparkCode.getTypeId(), "sparkCode typeId cannot be null");
        sparkCodes.put(sparkCode.getListId(), sparkCode);
        Optional.ofNullable(sparkCode.getTasks()).ifPresent(task->{
            task.forEach(t->t.setCodeId(sparkCode.getListId()));
            this.registerTaskCodes(task);
        });
        Optional.ofNullable(sparkCode.getSparkType()).ifPresent(this::registerSparkType);
    }

    public void registerSparkCodes(@NonNull List<SparkCodeBo> sparkCodes) {
        sparkCodes.forEach(this::registerSparkCode);
    }

    public void registerSparkType(@NonNull SparkTypeBo sparkType) {
        Assert.notNull(sparkType.getListId(), "sparkType listId cannot be null");
        sparkTypes.put(sparkType.getListId(), sparkType);
    }

    public void registerTaskCode(@NonNull TaskCodeBo taskCode) {
        Assert.notNull(taskCode.getListId(), "taskCode listId cannot be null");
        Assert.notNull(taskCode.getCodeId(), "taskCode codeId cannot be null");
        taskCodes.put(taskCode.getListId(), taskCode);
    }

    public void registerTaskCodes(@NonNull List<TaskCodeBo> taskCodes) {
        taskCodes.forEach(this::registerTaskCode);
    }

    public List<SparkCodeBo> findSparkCodeByType(@NonNull String type) {
        SparkTypeBo sparkType = findSparkType(type);
        List<SparkCodeBo> codeBos = sparkCodes.values().stream()
                .filter(s -> s.getTypeId().equals(sparkType.getListId()))
                .toList();
        codeBos.forEach(sparkCodeBo -> {
            if (CollectionUtils.isEmpty(sparkCodeBo.getTasks())){
                sparkCodeBo.setTasks(taskCodes.values().stream().filter(t->t.getCodeId().equals(sparkCodeBo.getListId())).toList());
            }
        });
        return codeBos;
    }
    public List<SparkCodeBo> findSparkCodes(@NonNull String sparkCode) {
        List<SparkCodeBo> codeBos = sparkCodes.values().stream()
                .filter(s -> s.getCode().equals(sparkCode)
                        && s.getStatus()== BooleanEnum.True)
                .toList();
            codeBos.forEach(sparkCodeBo -> {
                if (CollectionUtils.isEmpty(sparkCodeBo.getTasks())){
                    sparkCodeBo.setTasks(taskCodes.values().stream().filter(t->t.getCodeId().equals(sparkCodeBo.getListId())).toList());
                }
                if (sparkCodeBo.getSparkType() == null){
                    sparkCodeBo.setSparkType(sparkTypes.get(sparkCodeBo.getTypeId()));
                }
            });
        return codeBos;
    }

    public SparkTypeBo findSparkType(@NonNull String sparkType) {
        return sparkTypes.values().stream()
                .filter(t->t.getType().equals(sparkType)
                        && t.getStatus()== BooleanEnum.True)
                .findFirst().orElse(null);
    }

    public List<TaskCodeBo> findTaskCodes(@NonNull String taskCode) {
        List<TaskCodeBo> tasks = taskCodes.values().stream()
                .filter(t -> t.getCode().equals(taskCode)
                        &&t.getStatus()== BooleanEnum.True)
                .toList();
        tasks.forEach(taskCodeBo -> {
            if (taskCodeBo.getSparkCode() == null){
                taskCodeBo.setSparkCode(sparkCodes.get(taskCodeBo.getCodeId()));
            }
            if (taskCodeBo.getSparkCode() !=null && taskCodeBo.getSparkCode().getSparkType() == null){
                taskCodeBo.getSparkCode().setSparkType(sparkTypes.get(taskCodeBo.getSparkCode().getTypeId()));
            }
        });
        return tasks;
    }
}
