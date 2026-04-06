package com.house.api.dao;

import com.house.api.vo.ChartItemVO;
import com.house.api.vo.CodeCountRowVO;
import com.house.api.vo.TrendPointVO;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 统计图表聚合查询
 */
public interface StatisticsDao {

    List<ChartItemVO> countHouseByArea();

    List<CodeCountRowVO> countHouseGroupByStatus();

    List<CodeCountRowVO> countHouseGroupBySaleStatus();

    List<TrendPointVO> countSubscribeCreateTrend(@Param("days") int days);

    /** 条形图：按预约次数排序的房源 Top N */
    List<ChartItemVO> countTopHousesBySubscribe(@Param("limit") int limit);
}
