package com.house.api.service.impl;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.house.api.dao.CollectDao;
import com.house.api.dto.CollectDTO;
import com.house.api.service.CollectService;
import org.springframework.stereotype.Service;

import java.util.List;

/**
* @description: 用户收藏管理业务层实现类
* @author: wuming
* @create: 2023.03.24 10:19:48
*/
@Service("collectService")
public class CollectServiceImpl extends ServiceImpl<CollectDao, CollectDTO> implements CollectService {

    @Override
    public Page<CollectDTO> basePage(CollectDTO collectDTO) {
        if (null != collectDTO.getCurrent() && null != collectDTO.getPageSize())
            collectDTO.setCurrent((collectDTO.getCurrent() - 1) * collectDTO.getPageSize());
        List<CollectDTO> list = this.baseMapper.findList(collectDTO);
        int count = this.baseMapper.findPageCount(collectDTO);
        Page<CollectDTO> page = new Page<>();
        page.setTotal(count);
        page.setRecords(list);
        return page;
    }

    @Override
    public List<CollectDTO> findList(CollectDTO collectDTO) {
        return this.baseMapper.findList(collectDTO);
    }

}
