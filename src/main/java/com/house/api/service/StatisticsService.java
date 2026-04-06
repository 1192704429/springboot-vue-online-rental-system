package com.house.api.service;

import com.house.api.vo.BarChartBundleVO;
import com.house.api.vo.HouseOverviewChartVO;
import com.house.api.vo.LineChartBundleVO;

/**
 * 统计图表
 */
public interface StatisticsService {

    BarChartBundleVO houseCountByArea();

    HouseOverviewChartVO houseAuditAndSalePie();

    LineChartBundleVO subscribeCreateTrend(int days);

    BarChartBundleVO topHousesBySubscribeCount(int limit);
}
