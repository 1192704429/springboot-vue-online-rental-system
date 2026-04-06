package com.house.api.entity;

import com.house.api.common.BaseEntity;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;
/**
* @description: 房源图片管理实体类
* @author: wuming
* @create: 2023.03.24 10:19:48
*/
@Data
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class HouseImg extends BaseEntity {

    /**
    * 图片编号
    */
    private Long id;
    /**
    * 图片
    */
    private String imgUrl;
    /**
    * 房屋编号
    */
    private Long houseId;


}
