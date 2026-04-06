package com.house.api.controller;

import com.house.api.common.BaseController;
import com.house.api.common.ReturnMsg;
import com.house.api.dto.HomeownerDTO;
import com.house.api.service.HomeownerService;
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
* @description: 房主信息管理对外接口层
* @author: wuming
* @create: 2023.03.24 10:19:48
*/
@RestController
@RequestMapping("/homeowner")
public class HomeownerController extends BaseController<HomeownerService, HomeownerDTO> {


    @Override
    @Resource(name = "homeownerService")
    protected void setBaseService(HomeownerService homeownerService) {
        this.baseService = homeownerService;
    }

    /**
    * 默认分页查询
    * @param homeownerDTO
    * @return
    */
    @PostMapping("/page")
    public ReturnMsg page(@RequestBody HomeownerDTO homeownerDTO) {
        return ReturnMsg.ok(baseService.basePage(homeownerDTO));
    }

    /**
    * 根据XML中的sql语句进行查询
    * @param homeownerDTO
    * @return
    */
    @PostMapping(value = "/findList")
    public ReturnMsg findList(@RequestBody HomeownerDTO homeownerDTO) {
        return ReturnMsg.ok(baseService.findList(homeownerDTO));
    }

    @Override
    protected void beforeSave(HomeownerDTO entity) throws Exception {
        entity.setCreateTime(new Date());
        super.beforeSave(entity);
    }

}

