/*
 * Copyright (c) 2026. Lorem ipsum dolor sit amet, consectetur adipiscing elit.
 * Morbi non lorem porttitor neque feugiat blandit. Ut vitae ipsum eget quam lacinia accumsan.
 * Etiam sed turpis ac ipsum condimentum fringilla. Maecenas magna.
 * Proin dapibus sapien vel ante. Aliquam erat volutpat. Pellentesque sagittis ligula eget metus.
 * Vestibulum commodo. Ut rhoncus gravida arcu.
 */

package com.glory.magic.snapshot.rest;

import com.glory.foundation.basic.domain.GloryResponse;
import com.glory.magic.domain.snapshot.MagicSnapshotBo;
import com.glory.magic.snapshot.domain.bo.MagicSnapshotRequest;
import com.glory.magic.snapshot.domain.bo.MagicSnapshotResponse;
import com.glory.magic.snapshot.service.CompensateProcessService;
import com.glory.magic.snapshot.service.MagicSnapshotService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

/**
 * @author YY
 * @date 2026/11/23
 * @description: TODO
 */
@RestController
@RequestMapping("/snapshot")
public class MagicSnapshotRestful {
    private MagicSnapshotService service;
    private CompensateProcessService processService;
    @GetMapping("/find/{listId}")
    public MagicSnapshotBo find(@PathVariable("listId") Long listId){
        return service.find(listId);
    }

    @GetMapping("/findByPlanCode/{planCode}")
    public GloryResponse<MagicSnapshotBo> findByPlanCode(@PathVariable("planCode") String planCode){
        return MagicSnapshotResponse.Success(service.findByPlanCode(planCode));
    }
    @GetMapping("/findByPlanId/{planId}")
    public GloryResponse<MagicSnapshotBo> findByPlanId(@PathVariable("planId") Long planId){
        return MagicSnapshotResponse.Success(service.findByPlanId(planId));
    }
    @PostMapping("/save")
    public MagicSnapshotBo save(@RequestBody MagicSnapshotBo magicSnapshotBo){
        return service.save(magicSnapshotBo);
    }
    @PostMapping("/query")
    public MagicSnapshotResponse<MagicSnapshotBo> query(@RequestBody MagicSnapshotRequest request){
        return service.query(request);
    }

    @PostMapping("/compensate/{listId}")
    public MagicSnapshotBo process(@PathVariable("listId") Long listId){
        return processService.process( listId);
    }

    @Autowired
    public void setService(MagicSnapshotService service) {
        this.service = service;
    }

    @Autowired
    public void setProcessService(CompensateProcessService processService) {
        this.processService = processService;
    }
}
