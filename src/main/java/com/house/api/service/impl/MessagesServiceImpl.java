package com.house.api.service.impl;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.house.api.dao.MessagesDao;
import com.house.api.dto.MessagesDTO;
import com.house.api.service.MessagesService;
import org.springframework.stereotype.Service;

import java.util.List;

/**
* @description: 留言管理业务层实现类
* @author: wuming
* @create: 2023.03.24 10:19:48
*/
@Service("messagesService")
public class MessagesServiceImpl extends ServiceImpl<MessagesDao, MessagesDTO> implements MessagesService {

    @Override
    public Page<MessagesDTO> basePage(MessagesDTO messagesDTO) {
        if (null != messagesDTO.getCurrent() && null != messagesDTO.getPageSize())
            messagesDTO.setCurrent((messagesDTO.getCurrent() - 1) * messagesDTO.getPageSize());
        List<MessagesDTO> list = this.baseMapper.findList(messagesDTO);
        int count = this.baseMapper.findPageCount(messagesDTO);
        Page<MessagesDTO> page = new Page<>();
        page.setTotal(count);
        page.setRecords(list);
        return page;
    }

    @Override
    public List<MessagesDTO> findList(MessagesDTO messagesDTO) {
        return this.baseMapper.findList(messagesDTO);
    }

}
