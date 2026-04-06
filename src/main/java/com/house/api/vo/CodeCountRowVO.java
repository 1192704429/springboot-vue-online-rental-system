package com.house.api.vo;

import lombok.Data;

/**
 * 分组统计行：枚举码 + 数量
 */
@Data
public class CodeCountRowVO {
    private Integer code;
    private Long cnt;
}
