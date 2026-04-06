package com.house.api.controller;

import com.house.api.common.BaseController;
import com.house.api.common.ReturnMsg;
import com.house.api.dto.MessagesDTO;
import com.house.api.service.MessagesService;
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
* @description: 留言管理对外接口层
* @author: wuming
* @create: 2023.03.24 10:19:48
*/
@RestController
@RequestMapping("/messages")
public class MessagesController extends BaseController<MessagesService, MessagesDTO> {


    @Override
    @Resource(name = "messagesService")
    protected void setBaseService(MessagesService messagesService) {
        this.baseService = messagesService;
    }

    /**
    * 默认分页查询
    * @param messagesDTO
    * @return
    */
    @PostMapping("/page")
    public ReturnMsg page(@RequestBody MessagesDTO messagesDTO) {
        return ReturnMsg.ok(baseService.basePage(messagesDTO));
    }

    /**
    * 根据XML中的sql语句进行查询
    * @param messagesDTO
    * @return
    */
    @PostMapping(value = "/findList")
    public ReturnMsg findList(@RequestBody MessagesDTO messagesDTO) {
        return ReturnMsg.ok(baseService.findList(messagesDTO));
    }

    @Override
    protected void beforeSave(MessagesDTO entity) throws Exception {
        entity.setCreateTime(new Date());
        super.beforeSave(entity);
    }

}

