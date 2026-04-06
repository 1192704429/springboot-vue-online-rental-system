package com.house.api.vo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 折线/面积图：时间维度 + 数量
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class TrendPointVO {
    private String date;
    private Long count;
}
