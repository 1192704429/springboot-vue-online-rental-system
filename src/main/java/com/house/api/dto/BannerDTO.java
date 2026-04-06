package com.house.api.dto;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.house.api.entity. Banner;
import lombok.Data;
import lombok.ToString;

/**
* @description: 轮播图管理数据传输层
* @author: wuming
* @create: 2023.03.24 10:19:48
*/
@Data
@ToString
@TableName("banner")
public class BannerDTO extends Banner {


}
