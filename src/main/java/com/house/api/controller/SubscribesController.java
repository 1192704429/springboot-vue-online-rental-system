package com.house.api.controller;

import com.house.api.common.BaseController;
import com.house.api.common.ReturnMsg;
import com.house.api.dto.SubscribesDTO;
import com.house.api.service.SubscribesService;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import javax.annotation.Resource;
import java.io.IOException;import java.util.Date;

import org.springframework.beans.factory.annotation.Autowired;
import java.util.ArrayList;
import java.util.List;
import com.house.api.common.BaseSelectEntity;
import cn.hutool.core.collection.CollectionUtil;

/**
* @description: 预约管理对外接口层
* @author: wuming
* @create: 2023.03.24 10:19:48
*/
@RestController
@RequestMapping("/subscribes")
public class SubscribesController extends BaseController<SubscribesService, SubscribesDTO> {


    @Override
    @Resource(name = "subscribesService")
    protected void setBaseService(SubscribesService subscribesService) {
        this.baseService = subscribesService;
    }

    /**
    * 默认分页查询
    * @param subscribesDTO
    * @return
    */
    @PostMapping("/page")
    public ReturnMsg page(@RequestBody SubscribesDTO subscribesDTO) {
        return ReturnMsg.ok(baseService.basePage(subscribesDTO));
    }

    /**
    * 根据XML中的sql语句进行查询
    * @param subscribesDTO
    * @return
    */
    @PostMapping(value = "/findList")
    public ReturnMsg findList(@RequestBody SubscribesDTO subscribesDTO) {
        return ReturnMsg.ok(baseService.findList(subscribesDTO));
    }

    @Override
    protected void beforeSave(SubscribesDTO entity) throws Exception {
        entity.setCreateTime(new Date());
        super.beforeSave(entity);
    }

}

