package com.house.api.entity;

import com.house.api.common.BaseEntity;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;
/**
* @description: 区域信息管理实体类
* @author: wuming
* @create: 2023.03.24 10:19:48
*/
@Data
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class Area extends BaseEntity {

    /**
    * 区域编号
    */
    private Long id;
    /**
    * 区域名称
    */
    private String areaName;
    /**
    * 创建时间
    */
    @JsonFormat(pattern="yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date createTime;
    /**
    * 数据获取链接
    */
    private String dataUrl;
    /**
    * 数据状态
    */
    private Integer status;
    /**
    * 所属城市编号
    */
    private Long cityId;


}
