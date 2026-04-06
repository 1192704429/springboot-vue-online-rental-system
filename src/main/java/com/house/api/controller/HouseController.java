package com.house.api.controller;

import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.house.api.cache.LocalCache;
import com.house.api.common.BaseController;
import com.house.api.common.BaseSelectEntity;
import com.house.api.common.ReturnMsg;
import com.house.api.common.util.IpUtil;
import com.house.api.dto.AreaDTO;
import com.house.api.dto.HouseDTO;
import com.house.api.dto.HouseImgDTO;
import com.house.api.service.AreaService;
import com.house.api.service.HouseImgService;
import com.house.api.service.HouseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import java.util.*;
import java.util.stream.Collectors;

/**
 * @description: 房源信息管理对外接口层
 * @author: wuming
 * @create: 2023.03.24 10:19:48
 */
@RestController
@RequestMapping("/house")
public class HouseController extends BaseController<HouseService, HouseDTO> {

    @Autowired
    private AreaService areaService;

    @Autowired
    private HouseImgService houseImgService;

    @Override
    @Resource(name = "houseService")
    protected void setBaseService(HouseService houseService) {
        this.baseService = houseService;
    }

    /**
     * 默认分页查询
     *
     * @param houseDTO
     * @return
     */
    @PostMapping("/page")
    public ReturnMsg page(@RequestBody HouseDTO houseDTO) {
        return ReturnMsg.ok(baseService.basePage(houseDTO));
    }


    @Override
    protected ReturnMsg afterGetById(HouseDTO entity) throws Exception {
        AreaDTO byId = areaService.getById(entity.getAreaId());
        List<Long> list = new ArrayList<>();
        list.add(byId.getCityId());
        list.add(byId.getId());
        entity.setAreaIds(list);
        HouseImgDTO houseImgDTO = new HouseImgDTO();
        houseImgDTO.setHouseId(entity.getId());
        List<HouseImgDTO> imgServiceList = houseImgService.findList(houseImgDTO);
        if (CollectionUtil.isNotEmpty(imgServiceList)) {
            entity.setImages(imgServiceList.stream().map(item -> item.getImgUrl()).collect(Collectors.joining(",")));
        }

        return super.afterGetById(entity);
    }

    /**
     * 根据XML中的sql语句进行查询
     *
     * @param houseDTO
     * @return
     */
    @PostMapping(value = "/findList")
    public ReturnMsg findList(@RequestBody HouseDTO houseDTO) {
        return ReturnMsg.ok(baseService.findList(houseDTO));
    }

    @Override
    protected void beforeSave(HouseDTO entity) throws Exception {
        entity.setCreateTime(new Date());
        String entityTags = entity.getTags();
        if (StrUtil.isNotEmpty(entityTags)) {
            try {
                if (entityTags.contains(",")) {
                    String[] strings = entityTags.split(",");
                    LocalCache.addTagSetCache(Arrays.asList(strings));
                } else {
                    LocalCache.addTagSetCache(entityTags);
                }
            } catch (Exception e) {
                throw new Exception("标签格式有误！");
            }
        }
        super.beforeSave(entity);
    }

    @Override
    protected ReturnMsg afterSaveOrUpdate(HouseDTO entity, boolean flag, String msg) {

        String images = entity.getImages();
        if (StrUtil.isNotEmpty(images)) {
            List<HouseImgDTO> houseImgs = new ArrayList<>();
            if (images.contains(",")) {
                String[] split = images.split(",");
                for (String s : split) {
                    HouseImgDTO houseImgDTO = new HouseImgDTO();
                    houseImgDTO.setHouseId(entity.getId());
                    houseImgDTO.setImgUrl(s);
                    houseImgs.add(houseImgDTO);
                }
            } else {
                HouseImgDTO houseImgDTO = new HouseImgDTO();
                houseImgDTO.setHouseId(entity.getId());
                houseImgDTO.setImgUrl(images);
                houseImgs.add(houseImgDTO);
            }
            LambdaQueryWrapper<HouseImgDTO> queryWrapper = new LambdaQueryWrapper<>();
            queryWrapper.eq(HouseImgDTO::getHouseId,entity.getId());
            houseImgService.remove(queryWrapper);
            houseImgService.saveBatch(houseImgs);
        }
        return super.afterSaveOrUpdate(entity, flag, msg);
    }

    /**
     * 用户推荐数据
     *
     * @param houseDTO
     * @return
     */
    @PostMapping(value = "/recommend")
    public ReturnMsg findUserRecommend(@RequestBody HouseDTO houseDTO, HttpServletRequest request) {
        String ipAddr = IpUtil.getIpAddr(request);
        String key = houseDTO.getUserId() != null ? houseDTO.getUserId().toString() : ipAddr;
        return ReturnMsg.ok(baseService.findUserRecommend(houseDTO, key));
    }

    @GetMapping(value = "/select/options/{cityId}")
    public ReturnMsg getSelectOptions(@PathVariable Long cityId) {
        AreaDTO areaDTO = new AreaDTO();
        areaDTO.setCityId(cityId);
        List<AreaDTO> areaDTOS = areaService.findList(areaDTO);
        Map<String, Object> optionsMap = new HashMap<>();
        optionsMap.put("areaList", areaDTOS);
        optionsMap.put("tagList", LocalCache.getTagSetCache());
        return ReturnMsg.ok(optionsMap);
    }

    @PostMapping(value = "/user/page")
    public ReturnMsg getUserPage(@RequestBody HouseDTO houseDTO, HttpServletRequest request) {
        IPage<HouseDTO> page = new Page<>();
        page.setCurrent(houseDTO.getCurrent());
        page.setSize(houseDTO.getPageSize());
        LambdaQueryWrapper<HouseDTO> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(HouseDTO::getStatus, 0)
                .in(HouseDTO::getSaleStatus, 0, 1);
        if (StrUtil.isNotEmpty(houseDTO.getHomeName())) {
            queryWrapper.like(HouseDTO::getHomeName, houseDTO.getHomeName());
        }
        if (houseDTO.getAreaId() != null) {
            queryWrapper.eq(HouseDTO::getAreaId, houseDTO.getAreaId());
        }
        if (houseDTO.getIsAll() != null) {
            queryWrapper.eq(HouseDTO::getIsAll, houseDTO.getIsAll());
        }
        if (houseDTO.getCityId() != null && houseDTO.getAreaId() == null) {
            AreaDTO areaDTO = new AreaDTO();
            areaDTO.setCityId(houseDTO.getCityId());
            List<AreaDTO> areaDTOS = areaService.findList(areaDTO);
            queryWrapper.in(HouseDTO::getAreaId, areaDTOS.stream().map(AreaDTO::getId).collect(Collectors.toList()));
        }
        List<String> tagStrList = houseDTO.getTagStrList();
        String ipAddr = IpUtil.getIpAddr(request);
        if (CollectionUtil.isNotEmpty(tagStrList)) {
            int i = 0;
            for (String tag : tagStrList) {
                if (i == 0) {
                    queryWrapper.like(HouseDTO::getTags, tag);
                } else {
                    queryWrapper.or().like(HouseDTO::getTags, tag);
                }
                i++;
            }
            String key = houseDTO.getUserId() != null ? houseDTO.getUserId().toString() : ipAddr;
            LocalCache.setUserTagSetCache(key, tagStrList);
        }
        return ReturnMsg.ok(baseService.page(page, queryWrapper));
    }


    @PostMapping("/handle/detail/{id}")
    public ReturnMsg handleDetail(@PathVariable("id") Long id) {
        HouseDTO baseServiceById = this.baseService.getById(id);
        List<HouseDTO> list = new ArrayList<>();
        list.add(baseServiceById);
        this.baseService.handleDetail(list);
        return ReturnMsg.ok();
    }


    @GetMapping("/handle")
    public ReturnMsg handle() {
        LambdaQueryWrapper<HouseDTO> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.select(HouseDTO::getId, HouseDTO::getDetailUrl).isNull(HouseDTO::getIsAll).ge(HouseDTO::getId, 10240);
        List<HouseDTO> houseDTOS = this.baseService.list(queryWrapper);
        System.out.println(111);
        new Thread(() -> {
            this.baseService.handleDetail(houseDTOS);
        }).start();
        return ReturnMsg.ok();
    }


    @GetMapping("/all/area")
    public ReturnMsg allArea() {
        List<BaseSelectEntity> list = new ArrayList<>();
        List<AreaDTO> dtos = areaService.list();
        for (AreaDTO dto : dtos) {
            BaseSelectEntity baseSelectEntity = new BaseSelectEntity();
            baseSelectEntity.setKey(dto.getId());
            baseSelectEntity.setValue(dto.getAreaName());
            list.add(baseSelectEntity);
        }
        return ReturnMsg.ok(list);
    }

}

