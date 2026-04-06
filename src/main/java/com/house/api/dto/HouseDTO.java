package com.house.api.dto;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.house.api.entity.House;
import lombok.Data;
import lombok.ToString;

import java.util.List;

/**
* @description: 房源信息管理数据传输层
* @author: wuming
* @create: 2023.03.24 10:19:48
*/
@Data
@ToString
@TableName("house")
public class HouseDTO extends House {

    /**
    * 房主姓名
    */
    @TableField(exist = false)
    private String homeownerName;
    /**
    * 联系方式
    */
    @TableField(exist = false)
    private String tel;
    /**
    * 照片
    */
    @TableField(exist = false)
    private String headerImg;
    /**
    * 区域名称
    */
    @TableField(exist = false)
    private String areaName;

    @TableField(exist = false)
    private List<HouseImgDTO> houseImgs;

    @TableField(exist = false)
    private Integer num;

    @TableField(exist = false)
    private Long cityId;

    @TableField(exist = false)
    private Long userId;

    @TableField(exist = false)
    private List<String> tagStrList;

    @TableField(exist = false)
    private List<Long> areaIds;

    @TableField(exist = false)
    private String images;
}
