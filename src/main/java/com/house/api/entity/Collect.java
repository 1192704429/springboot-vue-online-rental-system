package com.house.api.entity;

import com.house.api.common.BaseEntity;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;
/**
* @description: 用户收藏管理实体类
* @author: wuming
* @create: 2023.03.24 10:19:48
*/
@Data
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class Collect extends BaseEntity {

    /**
    * 收藏编号
    */
    private Long id;
    /**
    * 房屋编号
    */
    private Long houseId;
    /**
    * 用户编号
    */
    private Long userId;
    /**
    * 房主编号
    */
    private Long homeownerId;
    /**
    * 创建时间
    */
    @JsonFormat(pattern="yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date createTime;


}
