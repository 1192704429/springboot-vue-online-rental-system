package com.house.api.dto;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.house.api.entity. Notice;
import lombok.Data;
import lombok.ToString;

/**
* @description: 公告信息管理数据传输层
* @author: wuming
* @create: 2023.03.24 10:19:48
*/
@Data
@ToString
@TableName("notice")
public class NoticeDTO extends Notice {


}
