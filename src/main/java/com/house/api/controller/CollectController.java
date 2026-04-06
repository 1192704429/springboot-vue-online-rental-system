package com.house.api.controller;

import com.house.api.common.BaseController;
import com.house.api.common.ReturnMsg;
import com.house.api.dto.CollectDTO;
import com.house.api.service.CollectService;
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
* @description: 用户收藏管理对外接口层
* @author: wuming
* @create: 2023.03.24 10:19:48
*/
@RestController
@RequestMapping("/collect")
public class CollectController extends BaseController<CollectService, CollectDTO> {


    @Override
    @Resource(name = "collectService")
    protected void setBaseService(CollectService collectService) {
        this.baseService = collectService;
    }

    /**
    * 默认分页查询
    * @param collectDTO
    * @return
    */
    @PostMapping("/page")
    public ReturnMsg page(@RequestBody CollectDTO collectDTO) {
        return ReturnMsg.ok(baseService.basePage(collectDTO));
    }

    /**
    * 根据XML中的sql语句进行查询
    * @param collectDTO
    * @return
    */
    @PostMapping(value = "/findList")
    public ReturnMsg findList(@RequestBody CollectDTO collectDTO) {
        return ReturnMsg.ok(baseService.findList(collectDTO));
    }

    @Override
    protected void beforeSave(CollectDTO entity) throws Exception {
        entity.setCreateTime(new Date());
        super.beforeSave(entity);
    }

}

