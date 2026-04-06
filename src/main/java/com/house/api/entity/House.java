package com.house.api.entity;

import com.house.api.common.BaseEntity;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;
/**
* @description: 房源信息管理实体类
* @author: wuming
* @create: 2023.03.24 10:19:48
*/
@Data
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class House extends BaseEntity {

    /**
    * 房屋序号
    */
    private Long id;
    /**
    * 房主编号
    */
    private Long homeownerId;
    /**
    * 房屋名称
    */
    private String homeName;
    /**
    * 详情URL
    */
    private String detailUrl;
    /**
    * 价格
    */
    private String price;
    /**
    * 大图
    */
    private String imgUrl;
    /**
    * 所处位置
    */
    private String location;
    /**
    * 面积
    */
    private String area;
    /**
    * 朝向
    */
    private String abaft;
    /**
    * 户型
    */
    private String houseType;
    /**
    * 标签
    */
    private String tags;
    /**
    * 创建时间
    */
    @JsonFormat(pattern="yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date createTime;
    /**
    * 验真编号
    */
    private String numberStr;
    /**
    * 详细信息
    */
    private String detail;
    /**
    * 是否整租
    */
    private Integer isAll;
    /**
    * 预约看房
    */
    private Integer subscribe;
    /**
    * 区域编号
    */
    private Long areaId;
    /**
    * 审核状态
    */
    private Integer status;
    /**
    * 拒绝原因
    */
    private String cause;
    /**
    * 联系方式
    */
    private String phone;
    /**
    * 审核日期
    */
    @JsonFormat(pattern="yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date updateTime;
    /**
    * 租售状态
    */
    private Integer saleStatus;


}
