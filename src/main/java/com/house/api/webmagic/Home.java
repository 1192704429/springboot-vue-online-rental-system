package com.house.api.webmagic;

import lombok.Data;

/**
 * @description: todo
 * @author: azhou
 * @create: 2023/3/23 16:34
 **/
@Data
public class Home {


    private Integer areaId;

    private String homeName;

    private String detailUrl;

    private String price;

    private String src;

    private String img;

    /**
     * 位置
     */
    private String location;

    /**
     * 面积
     */
    private String area;

    /**
     * 朝向
     */
    private String abaft;

    /**
     * 户型
     */
    private String houseType;

    private String tags;

    public static void main(String[] args) {
        String str = " <p class=\"content__list--item--des\"> <a target=\"_blank\" href=\"/zufang/luohuqu/\">罗湖区</a>-<a href=\"/zufang/liantang/\" target=\"_blank\">莲塘</a>-<a title=\"雍翠豪园\" href=\"/zufang/c2411049508342/\" target=\"_blank\">雍翠豪园</a> " +
                "<i>/</i> 58.00㎡ <i>/</i>南 <i>/</i> 2室1厅1卫 <span class=\"hide\"> <i>/</i> 低楼层 （9层） </span> </p> ";
        String[] split = str.split("<i>/</i>");
        for (String s : split) {
            System.out.println(s);
        }
    }

}
