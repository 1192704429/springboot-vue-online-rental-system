package com.house.api.dto;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.house.api.entity. Messages;
import lombok.Data;
import lombok.ToString;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;

/**
* @description: 留言管理数据传输层
* @author: wuming
* @create: 2023.03.24 10:19:48
*/
@Data
@ToString
@TableName("messages")
public class MessagesDTO extends Messages {

    /**
    * 用户姓名
    */
    @TableField(exist = false)
    private String nickName;
    /**
    * 联系方式
    */
    @TableField(exist = false)
    private String tel;
    /**
    * 年龄
    */
    @TableField(exist = false)
    private Integer age;
    /**
    * 性别
    */
    @TableField(exist = false)
    private Integer sex;
    /**
    * 照片
    */
    @TableField(exist = false)
    private String headerImg;
    /**
    * 房主姓名
    */
    @TableField(exist = false)
    private String homeownerName;
    /**
    * 联系方式
    */
    @TableField(exist = false)
    private String userTel;
    /**
    * 照片
    */
    @TableField(exist = false)
    private String userHeaderImg;
    /**
    * 房屋名称
    */
    @TableField(exist = false)
    private String homeName;
    /**
    * 大图
    */
    @TableField(exist = false)
    private String imgUrl;
    /**
    * 所处位置
    */
    @TableField(exist = false)
    private String location;

}
