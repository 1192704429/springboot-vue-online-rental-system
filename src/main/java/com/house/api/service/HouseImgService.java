package com.house.api.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.house.api.dto.HouseImgDTO;
import java.util.List;
/**
* @description: 房源图片管理业务层接口
* @author: wuming
* @create: 2023.03.24 10:19:48
*/
public interface HouseImgService extends IService<HouseImgDTO> {

    /**
    * 默认分页方法
    * @param houseImgDTO
    * @return
    */
    Page<HouseImgDTO> basePage(HouseImgDTO houseImgDTO);


    /**
    * 根据XML中的sql语句进行查询
    * @param houseImgDTO
    * @return
    */
    List<HouseImgDTO> findList(HouseImgDTO houseImgDTO);

}
