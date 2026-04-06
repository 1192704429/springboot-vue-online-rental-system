package com.house.api.service.impl;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.house.api.dao.CitysDao;
import com.house.api.dto.CitysDTO;
import com.house.api.service.CitysService;
import org.springframework.stereotype.Service;

import java.util.List;

/**
* @description: 城市信息管理业务层实现类
* @author: wuming
* @create: 2023.03.24 10:19:48
*/
@Service("citysService")
public class CitysServiceImpl extends ServiceImpl<CitysDao, CitysDTO> implements CitysService {

    @Override
    public Page<CitysDTO> basePage(CitysDTO citysDTO) {
        if (null != citysDTO.getCurrent() && null != citysDTO.getPageSize())
            citysDTO.setCurrent((citysDTO.getCurrent() - 1) * citysDTO.getPageSize());
        List<CitysDTO> list = this.baseMapper.findList(citysDTO);
        int count = this.baseMapper.findPageCount(citysDTO);
        Page<CitysDTO> page = new Page<>();
        page.setTotal(count);
        page.setRecords(list);
        return page;
    }

    @Override
    public List<CitysDTO> findList(CitysDTO citysDTO) {
        return this.baseMapper.findList(citysDTO);
    }

}
