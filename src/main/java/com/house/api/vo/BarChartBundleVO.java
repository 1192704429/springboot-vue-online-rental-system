package com.house.api.vo;

import lombok.Data;

import java.util.List;

/**
 * 柱状/条形图统一包装
 */
@Data
public class BarChartBundleVO {
    /** 如 bar、horizontalBar */
    private String chartType;
    private String title;
    private List<ChartItemVO> items;
}
