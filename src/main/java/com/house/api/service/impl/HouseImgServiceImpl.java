package com.house.api.service.impl;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.house.api.dao.HouseImgDao;
import com.house.api.dto.HouseImgDTO;
import com.house.api.service.HouseImgService;
import org.springframework.stereotype.Service;

import java.util.List;

/**
* @description: 房源图片管理业务层实现类
* @author: wuming
* @create: 2023.03.24 10:19:48
*/
@Service("houseImgService")
public class HouseImgServiceImpl extends ServiceImpl<HouseImgDao, HouseImgDTO> implements HouseImgService {

    @Override
    public Page<HouseImgDTO> basePage(HouseImgDTO houseImgDTO) {
        if (null != houseImgDTO.getCurrent() && null != houseImgDTO.getPageSize())
            houseImgDTO.setCurrent((houseImgDTO.getCurrent() - 1) * houseImgDTO.getPageSize());
        List<HouseImgDTO> list = this.baseMapper.findList(houseImgDTO);
        int count = this.baseMapper.findPageCount(houseImgDTO);
        Page<HouseImgDTO> page = new Page<>();
        page.setTotal(count);
        page.setRecords(list);
        return page;
    }

    @Override
    public List<HouseImgDTO> findList(HouseImgDTO houseImgDTO) {
        return this.baseMapper.findList(houseImgDTO);
    }

}
