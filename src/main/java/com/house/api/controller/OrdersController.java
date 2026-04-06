package com.house.api.controller;

import com.house.api.common.BaseController;
import com.house.api.common.ReturnMsg;
import com.house.api.dto.HouseDTO;
import com.house.api.dto.OrdersDTO;
import com.house.api.service.HouseService;
import com.house.api.service.OrdersService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import java.util.Date;

/**
 * @description: 订单管理对外接口层
 * @author: wuming
 * @create: 2023.03.24 10:19:48
 */
@RestController
@RequestMapping("/orders")
public class OrdersController extends BaseController<OrdersService, OrdersDTO> {

    @Autowired
    private HouseService houseService;

    @Override
    @Resource(name = "ordersService")
    protected void setBaseService(OrdersService ordersService) {
        this.baseService = ordersService;
    }

    /**
     * 默认分页查询
     *
     * @param ordersDTO
     * @return
     */
    @PostMapping("/page")
    public ReturnMsg page(@RequestBody OrdersDTO ordersDTO) {
        return ReturnMsg.ok(baseService.basePage(ordersDTO));
    }

    /**
     * 根据XML中的sql语句进行查询
     *
     * @param ordersDTO
     * @return
     */
    @PostMapping(value = "/findList")
    public ReturnMsg findList(@RequestBody OrdersDTO ordersDTO) {
        return ReturnMsg.ok(baseService.findList(ordersDTO));
    }

    @Override
    protected void beforeSave(OrdersDTO entity) throws Exception {
        entity.setCreateTime(new Date());
        super.beforeSave(entity);
    }

    @PostMapping(value = "/evaluate")
    public ReturnMsg evaluate(@RequestBody OrdersDTO ordersDTO) {
        ordersDTO.setEvaluateTime(new Date());
        return ReturnMsg.ok(baseService.updateById(ordersDTO));
    }


    @Override
    protected void afterSave(OrdersDTO entity) throws Exception {
        Long entityHouseId = entity.getHouseId();
        HouseDTO houseDTO = new HouseDTO();
        houseDTO.setId(entityHouseId);
        houseDTO.setSaleStatus(1);
        houseService.updateById(houseDTO);
        super.afterSave(entity);
    }
}

