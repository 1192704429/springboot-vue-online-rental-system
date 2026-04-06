package com.house.api.controller;

import com.house.api.common.ReturnMsg;
import com.house.api.service.StatisticsService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;

/**
 * 统计图表接口（房源、预约等维度）
 */
@RestController
@RequestMapping("/statistics/chart")
public class StatisticsController {

    @Resource
    private StatisticsService statisticsService;

    /**
     * 柱状图数据：各区域房源数量
     */
    @GetMapping("/house-area-bar")
    public ReturnMsg houseAreaBar() {
        return ReturnMsg.ok(statisticsService.houseCountByArea());
    }

    /**
     * 饼图数据：房源审核状态 + 租售状态（两组 series，前端可做双饼或 Tab 切换）
     */
    @GetMapping("/house-overview-pie")
    public ReturnMsg houseOverviewPie() {
        return ReturnMsg.ok(statisticsService.houseAuditAndSalePie());
    }

    /**
     * 折线图数据：近 N 天「预约创建」按日统计
     *
     * @param days 统计天数，默认 30，最大 365
     */
    @GetMapping("/subscribe-trend-line")
    public ReturnMsg subscribeTrendLine(@RequestParam(value = "days", required = false, defaultValue = "30") int days) {
        return ReturnMsg.ok(statisticsService.subscribeCreateTrend(days));
    }

    /**
     * 条形图数据：预约次数最多的 Top N 房源（横向条形图）
     *
     * @param limit 条数，默认 10，最大 50
     */
    @GetMapping("/house-subscribe-top-bar")
    public ReturnMsg houseSubscribeTopBar(
            @RequestParam(value = "limit", required = false, defaultValue = "10") int limit) {
        return ReturnMsg.ok(statisticsService.topHousesBySubscribeCount(limit));
    }
}
