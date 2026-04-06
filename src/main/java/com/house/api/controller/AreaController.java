package com.house.api.controller;

import com.house.api.common.BaseController;
import com.house.api.common.BaseSelectEntity;
import com.house.api.common.ReturnMsg;
import com.house.api.dto.AreaDTO;
import com.house.api.dto.CitysDTO;
import com.house.api.entity.SelectVO;
import com.house.api.service.AreaService;
import com.house.api.service.CitysService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * @description: 区域信息管理对外接口层
 * @author: wuming
 * @create: 2023.03.24 10:56:51
 */
@RestController
@RequestMapping("/area")
public class AreaController extends BaseController<AreaService, AreaDTO> {

    @Autowired
    private CitysService citysService;

    @Override
    @Resource(name = "areaService")
    protected void setBaseService(AreaService areaService) {
        this.baseService = areaService;
    }

    /**
     * 默认分页查询
     *
     * @param areaDTO
     * @return
     */
    @PostMapping("/page")
    public ReturnMsg page(@RequestBody AreaDTO areaDTO) {
        return ReturnMsg.ok(baseService.basePage(areaDTO));
    }

    /**
     * 根据XML中的sql语句进行查询
     *
     * @param areaDTO
     * @return
     */
    @PostMapping(value = "/findList")
    public ReturnMsg findList(@RequestBody AreaDTO areaDTO) {
        return ReturnMsg.ok(baseService.findList(areaDTO));
    }

    @Override
    protected void beforeSave(AreaDTO entity) throws Exception {
        entity.setCreateTime(new Date());
        super.beforeSave(entity);
    }


    @GetMapping("/all/select")
    public ReturnMsg allSelect() {
        List<CitysDTO> citysDTOS = citysService.list();
        List<AreaDTO> areaDTOS = this.baseService.list();
        Map<Long, List<AreaDTO>> listMap = areaDTOS.stream().collect(Collectors.groupingBy(AreaDTO::getCityId));

        List<SelectVO> selectVOS = citysDTOS.stream().map(item -> {
            SelectVO selectVO = new SelectVO();
            selectVO.setValue(item.getId());
            selectVO.setLabel(item.getCityName());
            selectVO.setChildren(listMap.get(item.getId()).stream().map(area -> {
                SelectVO selectVO1 = new SelectVO();
                selectVO1.setValue(area.getId());
                selectVO1.setLabel(area.getAreaName());
                return selectVO1;
            }).collect(Collectors.toList()));
            return selectVO;
        }).collect(Collectors.toList());

        return ReturnMsg.ok(selectVOS);
    }

    @GetMapping("/all/citys")
    public ReturnMsg allCitys() {
        List<BaseSelectEntity> list = new ArrayList<>();
        List<CitysDTO> dtos = citysService.list();
        for (CitysDTO dto : dtos) {
            BaseSelectEntity baseSelectEntity = new BaseSelectEntity();
            baseSelectEntity.setKey(dto.getId());
            baseSelectEntity.setValue(dto.getCityName());
            list.add(baseSelectEntity);
        }
        return ReturnMsg.ok(list);
    }

}

