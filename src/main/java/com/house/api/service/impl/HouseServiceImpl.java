package com.house.api.service.impl;

import cn.hutool.core.collection.CollectionUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.house.api.cache.LocalCache;
import com.house.api.common.util.ImageFromNetWork;
import com.house.api.dao.HouseDao;
import com.house.api.dto.AreaDTO;
import com.house.api.dto.HouseDTO;
import com.house.api.dto.HouseImgDTO;
import com.house.api.service.AreaService;
import com.house.api.service.HouseImgService;
import com.house.api.service.HouseService;
import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import java.util.stream.Collectors;

/**
 * @description: 房源信息管理业务层实现类
 * @author: wuming
 * @create: 2023.03.24 10:19:48
 */
@Service("houseService")
public class HouseServiceImpl extends ServiceImpl<HouseDao, HouseDTO> implements HouseService {

    @Autowired
    private HouseImgService houseImgService;

    @Value("${file.upload-dir:C:/uploads/}")
    private String fileUploadDir;

    @Value("${file.access-url}")
    private String fileAccessUrl;

    @Value("${spring.application.name}")
    private String appName;

    @Autowired
    private AreaService areaService;


    @Override
    public Page<HouseDTO> basePage(HouseDTO houseDTO) {
        if (null != houseDTO.getCurrent() && null != houseDTO.getPageSize())
            houseDTO.setCurrent((houseDTO.getCurrent() - 1) * houseDTO.getPageSize());
        List<HouseDTO> list = this.baseMapper.findList(houseDTO);
        int count = this.baseMapper.findPageCount(houseDTO);
        Page<HouseDTO> page = new Page<>();
        page.setTotal(count);
        page.setRecords(list);
        return page;
    }

    @Override
    public List<HouseDTO> findList(HouseDTO houseDTO) {
        return this.baseMapper.findList(houseDTO);
    }

    @Override
    public void handleDetail(List<HouseDTO> list) {
        for (HouseDTO houseDTO : list) {
            try {
                HouseDTO detailData = getDetailData(houseDTO.getDetailUrl(), houseDTO.getId());
                this.updateById(detailData);
                LambdaUpdateWrapper<HouseImgDTO> updateWrapper = new LambdaUpdateWrapper<>();
                updateWrapper.eq(HouseImgDTO::getHouseId, houseDTO.getId());
                houseImgService.remove(updateWrapper);
                houseImgService.saveBatch(detailData.getHouseImgs());
            } catch (Exception e) {
                continue;
            }
        }
    }


    private LambdaQueryWrapper<HouseDTO> buildSimpleParam() {
        LambdaQueryWrapper<HouseDTO> queryWrapper = new LambdaQueryWrapper<>();
        // 基础查询条件
        queryWrapper.eq(HouseDTO::getStatus, 0).in(HouseDTO::getSaleStatus, 0, 1).orderByDesc(HouseDTO::getCreateTime);
        return queryWrapper;
    }

    /**
     * 基于协同过滤算法的用户推荐
     *
     * @param houseDTO
     * @return
     */
    @Override
    public List<HouseDTO> findUserRecommend(HouseDTO houseDTO, String key) {
        // 需要查询的数量
        Integer num = (houseDTO.getNum() == null) ? 6 : houseDTO.getNum();
        LambdaQueryWrapper<HouseDTO> queryWrapper = buildSimpleParam();
        // 城市信息
        if (houseDTO.getCityId() != null) {
            AreaDTO areaDTO = new AreaDTO();
            areaDTO.setCityId(houseDTO.getCityId());
            List<AreaDTO> areaDTOS = areaService.findList(areaDTO);
            queryWrapper.in(HouseDTO::getAreaId, areaDTOS.stream().map(AreaDTO::getId).collect(Collectors.toList()));
        }
        Set<String> setCache = LocalCache.getUserTagSetCache(key);
        // 标签存储
        if (CollectionUtil.isNotEmpty(setCache)) {
            int i = 0;
            for (String tag : setCache) {
                if (i == 0) {
                    queryWrapper.like(HouseDTO::getTags, tag);
                } else if (i <= 2) {
                    queryWrapper.or().like(HouseDTO::getTags, tag);
                }
                i++;
            }
        }
        queryWrapper.last("limit " + num);
        List<HouseDTO> houseDTOS = this.list(queryWrapper);
        if (houseDTOS.size() < num) {
            int nextNum = num - houseDTOS.size();
            LambdaQueryWrapper<HouseDTO> simpleParam = buildSimpleParam();
            simpleParam.last("limit " + nextNum);
            houseDTOS.addAll(this.list(simpleParam));
        }
        return houseDTOS;
    }

    public HouseDTO getDetailData(String url, Long id) throws Exception {
        HouseDTO houseDTO = new HouseDTO();
        Document document = Jsoup.connect(url).get();
        Elements elementsByClass = document.getElementsByClass("content__aside__list");
        String info = elementsByClass.text();
        String text = elementsByClass.select("li").first().text();
        String govTitle = document.getElementsByClass("gov_title").text();
        String numberStr = govTitle.split("：")[1];
        boolean isZu = text.split("：")[1].equals("整租");
        String docuStr = document.toString();
        boolean hasHomeInfo = docuStr.contains("content__article__info");
        boolean hasSheShi = docuStr.contains("content__article__info2");
        if (hasHomeInfo) {
            String str = document.getElementsByClass("content__article__info").text();
            info += ",\n" + str;
        }
        if (hasSheShi) {
            String str = document.getElementsByClass("content__article__info2").text();
            info += ",\n" + str;
        }
        Elements imgElement = document.getElementsByClass("piclist");
        Elements imgs = imgElement.select("img");
        List<HouseImgDTO> imgList = new ArrayList<>();
        for (Element img : imgs) {
            String imgName = UUID.randomUUID().toString() + ".jpg";
            String src = img.attr("src");
            HouseImgDTO houseImgDTO = new HouseImgDTO();
            houseImgDTO.setHouseId(id);
            houseImgDTO.setImgUrl(buildPublicFileUrl(imgName));
            imgList.add(houseImgDTO);
            Path localFile = Paths.get(fileUploadDir, appName, imgName).normalize();
            ImageFromNetWork.writeImageToDisk(src, localFile.toAbsolutePath().toString());
        }
        houseDTO.setNumberStr(numberStr);
        houseDTO.setIsAll(isZu ? 0 : 1);
        houseDTO.setHouseImgs(imgList);
        houseDTO.setDetail(info);
        houseDTO.setImgUrl(imgList.get(0).getImgUrl());
        houseDTO.setId(id);
        return houseDTO;
    }

    private String buildPublicFileUrl(String fileName) {
        String base = fileAccessUrl.endsWith("/") ? fileAccessUrl : fileAccessUrl + "/";
        return base + appName + "/" + fileName;
    }

}
