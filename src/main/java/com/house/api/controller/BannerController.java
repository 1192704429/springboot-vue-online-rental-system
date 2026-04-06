package com.house.api.controller;

import com.house.api.common.BaseController;
import com.house.api.common.ReturnMsg;
import com.house.api.dto.BannerDTO;
import com.house.api.service.BannerService;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import javax.annotation.Resource;
import java.util.Date;

import org.springframework.beans.factory.annotation.Autowired;
import java.util.ArrayList;
import java.util.List;
import com.house.api.common.BaseSelectEntity;
import cn.hutool.core.collection.CollectionUtil;

/**
* @description: 轮播图管理对外接口层
* @author: wuming
* @create: 2023.03.24 10:19:48
*/
@RestController
@RequestMapping("/banner")
public class BannerController extends BaseController<BannerService, BannerDTO> {


    @Override
    @Resource(name = "bannerService")
    protected void setBaseService(BannerService bannerService) {
        this.baseService = bannerService;
    }

    /**
    * 默认分页查询
    * @param bannerDTO
    * @return
    */
    @PostMapping("/page")
    public ReturnMsg page(@RequestBody BannerDTO bannerDTO) {
        return ReturnMsg.ok(baseService.basePage(bannerDTO));
    }

    /**
    * 根据XML中的sql语句进行查询
    * @param bannerDTO
    * @return
    */
    @PostMapping(value = "/findList")
    public ReturnMsg findList(@RequestBody BannerDTO bannerDTO) {
        return ReturnMsg.ok(baseService.findList(bannerDTO));
    }

    @Override
    protected void beforeSave(BannerDTO entity) throws Exception {
        entity.setCreateTime(new Date());
        super.beforeSave(entity);
    }

}

