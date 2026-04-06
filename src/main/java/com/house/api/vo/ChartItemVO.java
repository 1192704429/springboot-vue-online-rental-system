package com.house.api.vo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 图表通用项：名称 + 数值（适用于柱状、饼图、条形图等）
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ChartItemVO {
    private String name;
    private Long value;
}
