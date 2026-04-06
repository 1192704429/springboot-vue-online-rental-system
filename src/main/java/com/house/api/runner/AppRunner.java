package com.house.api.runner;

import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.house.api.cache.LocalCache;
import com.house.api.dto.HouseDTO;
import com.house.api.service.HouseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;

/**
 * @description: AppRunner
 * @author: azhou
 * @Create: 2023-03-26 14:54
 */
@Component
public class AppRunner implements ApplicationRunner {

    @Autowired
    private HouseService houseService;

    @Override
    public void run(ApplicationArguments args) throws Exception {
        QueryWrapper<HouseDTO> queryWrapper = new QueryWrapper<>();
        queryWrapper.select("tags");
        List<HouseDTO> houseDTOS = houseService.list(queryWrapper);
        HashSet<String> set = new HashSet();
        houseDTOS.stream().filter(item -> StrUtil.isNotEmpty(item.getTags())).forEach(item -> {
            if (item.getTags().contains(",")) {
                String[] tagList = item.getTags().split(",");
                set.addAll(Arrays.asList(tagList));
            } else {
                set.add(item.getTags());
            }
        });
        LocalCache.setTagSetCache(set);
    }
}
