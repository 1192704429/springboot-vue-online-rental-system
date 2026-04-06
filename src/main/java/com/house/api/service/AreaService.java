package com.house.api.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.house.api.dto.AreaDTO;
import java.util.List;
/**
* @description: 区域信息管理业务层接口
* @author: wuming
* @create: 2023.03.24 10:19:48
*/
public interface AreaService extends IService<AreaDTO> {

    /**
    * 默认分页方法
    * @param areaDTO
    * @return
    */
    Page<AreaDTO> basePage(AreaDTO areaDTO);


    /**
    * 根据XML中的sql语句进行查询
    * @param areaDTO
    * @return
    */
    List<AreaDTO> findList(AreaDTO areaDTO);

}
