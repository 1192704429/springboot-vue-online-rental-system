package com.house.api.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.house.api.dto.HomeownerDTO;
import java.util.List;
/**
* @description: 房主信息管理业务层接口
* @author: wuming
* @create: 2023.03.24 10:19:48
*/
public interface HomeownerService extends IService<HomeownerDTO> {

    /**
    * 默认分页方法
    * @param homeownerDTO
    * @return
    */
    Page<HomeownerDTO> basePage(HomeownerDTO homeownerDTO);


    /**
    * 根据XML中的sql语句进行查询
    * @param homeownerDTO
    * @return
    */
    List<HomeownerDTO> findList(HomeownerDTO homeownerDTO);

}
