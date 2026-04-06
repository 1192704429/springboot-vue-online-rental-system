package com.house.api.vo;

import lombok.Data;

import java.util.List;

/**
 * 组合图：房源审核状态（饼/环） + 租售状态（饼/环）
 */
@Data
public class HouseOverviewChartVO {
    /** 建议图表：pie / doughnut */
    private String chartType = "pie";
    private String title;
    private List<ChartItemVO> auditStatus;
    private List<ChartItemVO> saleStatus;
}
