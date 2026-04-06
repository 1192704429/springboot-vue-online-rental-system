package com.house.api.dto;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.house.api.entity. HouseImg;
import lombok.Data;
import lombok.ToString;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;

/**
* @description: 房源图片管理数据传输层
* @author: wuming
* @create: 2023.03.24 10:19:48
*/
@Data
@ToString
@TableName("house_img")
public class HouseImgDTO extends HouseImg {

    /**
    * 房屋名称
    */
    @TableField(exist = false)
    private String homeName;

}
