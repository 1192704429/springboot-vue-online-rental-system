package com.house.api.service.impl;

import com.house.api.dao.StatisticsDao;
import com.house.api.service.StatisticsService;
import com.house.api.vo.BarChartBundleVO;
import com.house.api.vo.ChartItemVO;
import com.house.api.vo.CodeCountRowVO;
import com.house.api.vo.HouseOverviewChartVO;
import com.house.api.vo.LineChartBundleVO;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.List;

@Service
public class StatisticsServiceImpl implements StatisticsService {

    @Resource
    private StatisticsDao statisticsDao;

    @Override
    public BarChartBundleVO houseCountByArea() {
        BarChartBundleVO vo = new BarChartBundleVO();
        vo.setChartType("bar");
        vo.setTitle("各区域房源数量");
        vo.setItems(statisticsDao.countHouseByArea());
        return vo;
    }

    @Override
    public HouseOverviewChartVO houseAuditAndSalePie() {
        HouseOverviewChartVO vo = new HouseOverviewChartVO();
        vo.setChartType("pie");
        vo.setTitle("房源审核与租售状态分布");
        vo.setAuditStatus(toChartItems(statisticsDao.countHouseGroupByStatus(), this::houseAuditLabel));
        vo.setSaleStatus(toChartItems(statisticsDao.countHouseGroupBySaleStatus(), this::houseSaleLabel));
        return vo;
    }

    @Override
    public LineChartBundleVO subscribeCreateTrend(int days) {
        if (days < 1) {
            days = 30;
        }
        if (days > 365) {
            days = 365;
        }
        LineChartBundleVO vo = new LineChartBundleVO();
        vo.setTitle("预约创建量按日趋势");
        vo.setDays(days);
        vo.setPoints(statisticsDao.countSubscribeCreateTrend(days));
        return vo;
    }

    @Override
    public BarChartBundleVO topHousesBySubscribeCount(int limit) {
        if (limit < 1) {
            limit = 10;
        }
        if (limit > 50) {
            limit = 50;
        }
        BarChartBundleVO vo = new BarChartBundleVO();
        vo.setChartType("horizontalBar");
        vo.setTitle("预约热度 Top 房源");
        List<ChartItemVO> raw = statisticsDao.countTopHousesBySubscribe(limit);
        List<ChartItemVO> items = new ArrayList<>();
        if (raw != null) {
            for (ChartItemVO row : raw) {
                String name = row.getName();
                ChartItemVO item = row;
                if (name != null && name.length() > 24) {
                    item = new ChartItemVO(name.substring(0, 24) + "…", row.getValue());
                }
                items.add(item);
            }
        }
        vo.setItems(items);
        return vo;
    }

    private List<ChartItemVO> toChartItems(List<CodeCountRowVO> rows, LabelFn labelFn) {
        List<ChartItemVO> list = new ArrayList<>();
        if (rows == null) {
            return list;
        }
        for (CodeCountRowVO row : rows) {
            long value = row.getCnt() != null ? row.getCnt() : 0L;
            list.add(new ChartItemVO(labelFn.label(row.getCode()), value));
        }
        return list;
    }

    private String houseAuditLabel(Object code) {
        if (code == null) {
            return "审核(未知)";
        }
        int c = ((Number) code).intValue();
        switch (c) {
            case 0:
                return "已上架";
            case 1:
                return "待审核";
            case 2:
                return "已驳回";
            default:
                return "审核状态(" + c + ")";
        }
    }

    private String houseSaleLabel(Object code) {
        if (code == null) {
            return "租售(未知)";
        }
        int c = ((Number) code).intValue();
        switch (c) {
            case 0:
                return "在租";
            case 1:
                return "已预订/交易中";
            case 2:
                return "已租出";
            default:
                return "租售状态(" + c + ")";
        }
    }

    @FunctionalInterface
    private interface LabelFn {
        String label(Object code);
    }
}
