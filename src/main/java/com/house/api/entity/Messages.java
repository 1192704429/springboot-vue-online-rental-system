package com.house.api.entity;

import com.house.api.common.BaseEntity;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;
/**
* @description: 留言管理实体类
* @author: wuming
* @create: 2023.03.24 10:19:48
*/
@Data
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class Messages extends BaseEntity {

    /**
    * 留言编号
    */
    private Long id;
    /**
    * 房主编号
    */
    private Long homeownerId;
    /**
    * 房源编号
    */
    private Long houseId;
    /**
    * 用户编号
    */
    private Long userId;
    /**
    * 创建时间
    */
    @JsonFormat(pattern="yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date createTime;
    /**
    * 回复
    */
    private String answer;
    /**
    * 留言内容
    */
    private String content;


}
