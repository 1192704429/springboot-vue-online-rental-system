package com.house.api.controller;

import com.house.api.common.BaseController;
import com.house.api.common.ReturnMsg;
import com.house.api.dto.HouseImgDTO;
import com.house.api.service.HouseImgService;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import com.house.api.common.BaseSelectEntity;
import java.util.ArrayList;
import com.house.api.service.HouseService;
import com.house.api.dto.HouseDTO;
import javax.annotation.Resource;
import java.io.IOException;
import org.springframework.beans.factory.annotation.Autowired;
import java.util.ArrayList;
import java.util.List;
import com.house.api.common.BaseSelectEntity;
import cn.hutool.core.collection.CollectionUtil;

/**
* @description: 房源图片管理对外接口层
* @author: wuming
* @create: 2023.03.24 10:19:48
*/
@RestController
@RequestMapping("/houseImg")
public class HouseImgController extends BaseController<HouseImgService, HouseImgDTO> {

    @Autowired
    private HouseService houseService;

    @Override
    @Resource(name = "houseImgService")
    protected void setBaseService(HouseImgService houseImgService) {
        this.baseService = houseImgService;
    }

    /**
    * 默认分页查询
    * @param houseImgDTO
    * @return
    */
    @PostMapping("/page")
    public ReturnMsg page(@RequestBody HouseImgDTO houseImgDTO) {
        return ReturnMsg.ok(baseService.basePage(houseImgDTO));
    }

    /**
    * 根据XML中的sql语句进行查询
    * @param houseImgDTO
    * @return
    */
    @PostMapping(value = "/findList")
    public ReturnMsg findList(@RequestBody HouseImgDTO houseImgDTO) {
        return ReturnMsg.ok(baseService.findList(houseImgDTO));
    }


    @GetMapping("/all/house")
    public ReturnMsg allHouse() {
        List<BaseSelectEntity> list = new ArrayList<>();
        List<HouseDTO> dtos = houseService.list();
            for (HouseDTO dto : dtos) {
            BaseSelectEntity baseSelectEntity = new BaseSelectEntity();
            baseSelectEntity.setKey(dto.getId());
            baseSelectEntity.setValue(dto.getHomeName());
            list.add(baseSelectEntity);
        }
        return ReturnMsg.ok(list);
    }

}

