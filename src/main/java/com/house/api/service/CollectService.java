package com.house.api.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.house.api.dto.CollectDTO;
import java.util.List;
/**
* @description: 用户收藏管理业务层接口
* @author: wuming
* @create: 2023.03.24 10:19:48
*/
public interface CollectService extends IService<CollectDTO> {

    /**
    * 默认分页方法
    * @param collectDTO
    * @return
    */
    Page<CollectDTO> basePage(CollectDTO collectDTO);


    /**
    * 根据XML中的sql语句进行查询
    * @param collectDTO
    * @return
    */
    List<CollectDTO> findList(CollectDTO collectDTO);

}
