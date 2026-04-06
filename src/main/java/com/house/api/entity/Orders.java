package com.house.api.entity;

import com.house.api.common.BaseEntity;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;
/**
* @description: 订单管理实体类
* @author: wuming
* @create: 2023.03.24 10:19:48
*/
@Data
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class Orders extends BaseEntity {

    /**
    * 订单编号
    */
    private Long id;
    /**
    * 用户编号
    */
    private Long userId;
    /**
    * 房源编号
    */
    private Long houseId;
    /**
    * 房主编号
    */
    private Long homeownerId;
    /**
    * 创建时间
    */
    @JsonFormat(pattern="yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date createTime;
    /**
    * 租赁开始时间
    */
    @JsonFormat(pattern="yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date startTime;
    /**
    * 租赁结束时间
    */
    @JsonFormat(pattern="yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date endTime;
    /**
    * 合同文件地址
    */
    private String contractUrl;
    /**
    * 合同图片
    */
    private String contractImg;
    /**
    * 合同标题
    */
    private String contractTitle;
    /**
    * 租金
    */
    private String money;
    /**
    * 是否支付
    */
    private Integer isPay;
    /**
    * 订单状态
    */
    private Integer status;
    /**
    * 不通过原因
    */
    private String cause;
    /**
    * 备注
    */
    private String remark;
    /**
    * 评价内容
    */
    private String evaluate;
    /**
    * 评价时间
    */
    @JsonFormat(pattern="yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date evaluateTime;
    /**
    * 房屋星级
    */
    private Integer houseStar;
    /**
    * 服务星级
    */
    private Integer serviceStar;


}
