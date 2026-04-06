package com.house.api.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.house.api.dto.MessagesDTO;
import java.util.List;
/**
* @description: 留言管理业务层接口
* @author: wuming
* @create: 2023.03.24 10:19:48
*/
public interface MessagesService extends IService<MessagesDTO> {

    /**
    * 默认分页方法
    * @param messagesDTO
    * @return
    */
    Page<MessagesDTO> basePage(MessagesDTO messagesDTO);


    /**
    * 根据XML中的sql语句进行查询
    * @param messagesDTO
    * @return
    */
    List<MessagesDTO> findList(MessagesDTO messagesDTO);

}
