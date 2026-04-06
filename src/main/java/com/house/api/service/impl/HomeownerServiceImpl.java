package com.house.api.service.impl;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.house.api.dao.HomeownerDao;
import com.house.api.dto.HomeownerDTO;
import com.house.api.service.HomeownerService;
import org.springframework.stereotype.Service;

import java.util.List;

/**
* @description: 房主信息管理业务层实现类
* @author: wuming
* @create: 2023.03.24 10:19:48
*/
@Service("homeownerService")
public class HomeownerServiceImpl extends ServiceImpl<HomeownerDao, HomeownerDTO> implements HomeownerService {

    @Override
    public Page<HomeownerDTO> basePage(HomeownerDTO homeownerDTO) {
        if (null != homeownerDTO.getCurrent() && null != homeownerDTO.getPageSize())
            homeownerDTO.setCurrent((homeownerDTO.getCurrent() - 1) * homeownerDTO.getPageSize());
        List<HomeownerDTO> list = this.baseMapper.findList(homeownerDTO);
        int count = this.baseMapper.findPageCount(homeownerDTO);
        Page<HomeownerDTO> page = new Page<>();
        page.setTotal(count);
        page.setRecords(list);
        return page;
    }

    @Override
    public List<HomeownerDTO> findList(HomeownerDTO homeownerDTO) {
        return this.baseMapper.findList(homeownerDTO);
    }

}
