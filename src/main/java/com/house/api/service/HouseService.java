package com.house.api.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.house.api.dto.HouseDTO;
import java.util.List;
/**
* @description: 房源信息管理业务层接口
* @author: wuming
* @create: 2023.03.24 10:19:48
*/
public interface HouseService extends IService<HouseDTO> {

    /**
    * 默认分页方法
    * @param houseDTO
    * @return
    */
    Page<HouseDTO> basePage(HouseDTO houseDTO);


    /**
    * 根据XML中的sql语句进行查询
    * @param houseDTO
    * @return
    */
    List<HouseDTO> findList(HouseDTO houseDTO);

    void handleDetail(List<HouseDTO> list);

    List<HouseDTO> findUserRecommend(HouseDTO houseDTO,String key);
}
