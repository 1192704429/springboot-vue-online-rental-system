package com.house.api.vo;

import lombok.Data;

import java.util.List;

/**
 * 折线/面积图包装
 */
@Data
public class LineChartBundleVO {
    private String chartType = "line";
    private String title;
    private Integer days;
    private List<TrendPointVO> points;
}
