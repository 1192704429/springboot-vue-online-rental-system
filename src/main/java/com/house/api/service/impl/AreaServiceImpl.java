package com.house.api.service.impl;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.house.api.dao.AreaDao;
import com.house.api.dto.AreaDTO;
import com.house.api.service.AreaService;
import org.springframework.stereotype.Service;

import java.util.List;

/**
* @description: 区域信息管理业务层实现类
* @author: wuming
* @create: 2023.03.24 10:19:48
*/
@Service("areaService")
public class AreaServiceImpl extends ServiceImpl<AreaDao, AreaDTO> implements AreaService {

    @Override
    public Page<AreaDTO> basePage(AreaDTO areaDTO) {
        if (null != areaDTO.getCurrent() && null != areaDTO.getPageSize())
            areaDTO.setCurrent((areaDTO.getCurrent() - 1) * areaDTO.getPageSize());
        List<AreaDTO> list = this.baseMapper.findList(areaDTO);
        int count = this.baseMapper.findPageCount(areaDTO);
        Page<AreaDTO> page = new Page<>();
        page.setTotal(count);
        page.setRecords(list);
        return page;
    }

    @Override
    public List<AreaDTO> findList(AreaDTO areaDTO) {
        return this.baseMapper.findList(areaDTO);
    }

}
