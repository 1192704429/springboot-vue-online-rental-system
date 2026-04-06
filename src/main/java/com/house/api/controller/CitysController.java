package com.house.api.controller;

import com.house.api.common.BaseController;
import com.house.api.common.ReturnMsg;
import com.house.api.dto.CitysDTO;
import com.house.api.service.CitysService;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import javax.annotation.Resource;import java.util.Date;

import java.io.IOException;
import org.springframework.beans.factory.annotation.Autowired;
import java.util.ArrayList;
import java.util.List;
import com.house.api.common.BaseSelectEntity;
import cn.hutool.core.collection.CollectionUtil;

/**
* @description: 城市信息管理对外接口层
* @author: wuming
* @create: 2023.03.24 10:19:48
*/
@RestController
@RequestMapping("/citys")
public class CitysController extends BaseController<CitysService, CitysDTO> {


    @Override
    @Resource(name = "citysService")
    protected void setBaseService(CitysService citysService) {
        this.baseService = citysService;
    }

    /**
    * 默认分页查询
    * @param citysDTO
    * @return
    */
    @PostMapping("/page")
    public ReturnMsg page(@RequestBody CitysDTO citysDTO) {
        return ReturnMsg.ok(baseService.basePage(citysDTO));
    }

    /**
    * 根据XML中的sql语句进行查询
    * @param citysDTO
    * @return
    */
    @PostMapping(value = "/findList")
    public ReturnMsg findList(@RequestBody CitysDTO citysDTO) {
        return ReturnMsg.ok(baseService.findList(citysDTO));
    }

    @Override
    protected void beforeSave(CitysDTO entity) throws Exception {
        entity.setCreateTime(new Date());
        super.beforeSave(entity);
    }

}

