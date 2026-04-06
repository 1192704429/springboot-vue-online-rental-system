package com.house.api.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.house.api.dto.SubscribesDTO;
import java.util.List;
/**
* @description: 预约管理业务层接口
* @author: wuming
* @create: 2023.03.24 10:19:48
*/
public interface SubscribesService extends IService<SubscribesDTO> {

    /**
    * 默认分页方法
    * @param subscribesDTO
    * @return
    */
    Page<SubscribesDTO> basePage(SubscribesDTO subscribesDTO);


    /**
    * 根据XML中的sql语句进行查询
    * @param subscribesDTO
    * @return
    */
    List<SubscribesDTO> findList(SubscribesDTO subscribesDTO);

}
