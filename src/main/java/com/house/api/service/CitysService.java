package com.house.api.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.house.api.dto.CitysDTO;
import java.util.List;
/**
* @description: 城市信息管理业务层接口
* @author: wuming
* @create: 2023.03.24 10:19:48
*/
public interface CitysService extends IService<CitysDTO> {

    /**
    * 默认分页方法
    * @param citysDTO
    * @return
    */
    Page<CitysDTO> basePage(CitysDTO citysDTO);


    /**
    * 根据XML中的sql语句进行查询
    * @param citysDTO
    * @return
    */
    List<CitysDTO> findList(CitysDTO citysDTO);

}
