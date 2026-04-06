package com.house.api.webmagic;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.house.api.common.util.FileHandleUtil;
import com.house.api.common.util.ImageFromNetWork;
import com.house.api.common.util.LocalDateTimeUtils;
import io.vavr.Tuple;
import io.vavr.Tuple2;
import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * @description: csdn测试
 * @author: azhou
 * @create: 2022-05-18 13:23
 **/
public class HomeTest {

    static List<Tuple2<String, Integer>> tuple2List = new ArrayList<>();


    static {
        tuple2List.add(Tuple.of("https://hz.lianjia.com/zufang/fuyang/pg%d/#contentList", 54));
        tuple2List.add(Tuple.of("https://hz.lianjia.com/zufang/jiande/pg%d/#contentList", 55));
        tuple2List.add(Tuple.of("https://hz.lianjia.com/zufang/linan/pg%d/#contentList", 56));
        tuple2List.add(Tuple.of("https://hz.lianjia.com/zufang/hainingshi/pg%d/#contentList", 57));
        tuple2List.add(Tuple.of("https://hz.lianjia.com/zufang/linpingqu/pg%d/#contentList", 58));
        tuple2List.add(Tuple.of("https://hz.lianjia.com/zufang/qiantangqu/pg%d/#contentList", 59));
        tuple2List.add(Tuple.of("https://hz.lianjia.com/zufang/chunan1/pg%d/#contentList", 60));
        tuple2List.add(Tuple.of("https://hz.lianjia.com/zufang/tonglu1/pg%d/#contentList", 61));
        tuple2List.add(Tuple.of("https://hz.lianjia.com/zufang/gongshu/pg%d/#contentList", 62));
        tuple2List.add(Tuple.of("https://hz.lianjia.com/zufang/xiacheng/pg%d/#contentList", 63));
        tuple2List.add(Tuple.of("https://hz.lianjia.com/zufang/xihu/pg%d/#contentList", 64));
        tuple2List.add(Tuple.of("https://hz.lianjia.com/zufang/binjiang/pg%d/#contentList", 65));
        tuple2List.add(Tuple.of("https://hz.lianjia.com/zufang/yuhangc/pg%d/#contentList", 66));
        tuple2List.add(Tuple.of("https://hz.lianjia.com/zufang/yuhang/pg%d/#contentList", 67));
        tuple2List.add(Tuple.of("https://hz.lianjia.com/zufang/shangcheng/pg%d/#contentList", 68));
    }

    static String url1 = "https://hz.lianjia.com";

//    public static void main(String[] args) throws IOException {
//       // getDetailData("https://hz.lianjia.com/zufang/SZ1748997249230176256.html");
//        for (Tuple2<String, Integer> tuple2 : tuple2List) {
//            startGetData(tuple2._1, tuple2._2);
//            System.out.println(tuple2._2 + "数据抓取结束");
//        }
//    }

    public static void startGetData(String url, Integer areaId) throws IOException {
        Document document = Jsoup.connect(String.format(url, 1)).get();
        Integer totalPage = Integer.parseInt(document.getElementsByClass("content__pg").attr("data-totalpage"));
        int page = totalPage >= 20 ? 20 : totalPage;
        List<Home> list = new ArrayList<>();
        for (int i = 0; i < page; i++) {
            list.addAll(getPageData(i, areaId, url));
        }
        FileHandleUtil.toWriteFile(JSON.toJSONString(list), "D:/hz.json" + areaId + ".txt");
    }

    public static int getNum(int start, int end) {
        return (int) (Math.random() * (end - start + 1) + start);
    }

    /**
     * 返回手机号码
     */
    private static String[] telFirst = "134,135,136,137,138,139,150,151,152,157,158,159,130,131,132,155,156,133,153".split(",");

    private static String getTel() {
        int index = getNum(0, telFirst.length - 1);
        String first = telFirst[index];
        String second = String.valueOf(getNum(1, 888) + 10000).substring(1);
        String third = String.valueOf(getNum(1, 9100) + 10000).substring(1);
        return first + second + third;
    }


    static String sql =
            "INSERT INTO `home`.`house` (`homeowner_id`,`home_name`,`detail_url`," +
                    "`price`,`img_url`,`location`,`area`,`abaft`,`house_type`,`tags`,`create_time`," +
                    "`subscribe`,`area_id`,`status`,`phone`,`update_time`,`sale_status` )" +
                    " VALUES(%d,'%s','%s','%s','%s','%s','%s','%s','%s','%s','%s',%d,%d,0,'%s','%s',0);";

    static String fangzhuSql = "INSERT INTO `home`.`homeowner`(`id`, `username`, `password`, `homeowner_name`, `tel`, `age`, `sex`, `create_time`, `header_img`) " +
            "VALUES (%d, '%s', '%s', '%s', '%s', %d, 0, '%s', '%s');\n";

    public static void main(String[] args) {
        String fileName = "D:\\hz.json%d.txt";
        int num = 68;
        String str = "";
        String sqlStr = "";
        for (int i = 54; i <= num; i++) {
            String textFile = FileHandleUtil.readTextFile(String.format(fileName, i));
            List<Home> list = JSONArray.parseArray(textFile, Home.class);
            String tel = getTel();
            Integer homerId = i % 53;
            homerId = homerId > 9 ? homerId - 9 : homerId;
            for (Home home : list) {
                str += String.format(sql, homerId, home.getHomeName(), home.getDetailUrl(), home.getPrice(), home.getImg(), home.getLocation()
                        , home.getArea(), home.getAbaft(), home.getHouseType(), home.getTags(),
                        LocalDateTimeUtils.formatNow(), i % 2, i, tel, LocalDateTimeUtils.formatNow());
            }
//            sqlStr += String.format(fangzhuSql, i, "zhangsan" + i, "zhangsan" + i, "张三" + i, tel, 18, LocalDateTimeUtils.formatNow(), "");
        }
        FileHandleUtil.toWriteFile(str, "D:\\hzsql.sql");
        System.out.println(sqlStr);

    }


    public static void getDetailData(String url) throws IOException {
        Document document = Jsoup.connect(url).get();
        Elements elementsByClass = document.getElementsByClass("content__aside__list");
        String info = elementsByClass.text();
        String text = elementsByClass.select("li").first().text();
        String govTitle = document.getElementsByClass("gov_title").text();
        String numberStr = govTitle.split("：")[1];
        String contentSubtitle = document.getElementsByClass("content__subtitle").text();
        String timeStr = contentSubtitle.split("：")[1];
        System.out.println(timeStr.split(" ")[0]);
        System.out.println(numberStr);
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
        List<String> imgList = new ArrayList<>();
        for (Element img : imgs) {
            imgList.add(img.attr("src"));
        }
        ImageFromNetWork.writeImageToDisk(imgList.get(0), "F:\\environment\\floder-tomcat-8.5\\apache-tomcat-8.5.84\\webapps\\house\\a.jpg");
        System.out.println(info);
        System.out.println(isZu);
        System.out.println(JSON.toJSONString(imgList));
    }


    public static List<Home> getPageData(Integer current, Integer areaID, String url2) throws IOException {
        String url = String.format(url2, current);
        Document document = Jsoup.connect(url).get();
        Elements homeList = document.getElementsByClass("content__list--item");
        List<Home> list = new ArrayList<>();
        for (Element homeItem : homeList) {
            if (!homeItem.toString().contains("content__list--item--ad")) {
                Elements byClass = homeItem.getElementsByClass("content__list--item--aside");
                String detailUrl = url1 + byClass.attr("href");
                String title = byClass.attr("title");
                Elements img = byClass.select("img");
                String src = img.attr("src");
                String price = homeItem.getElementsByClass("content__list--item-price").select("em").text();
                String info = homeItem.getElementsByClass("content__list--item--des").text();
                String tags = homeItem.getElementsByClass("content__list--item--bottom").select("i").stream().map(item -> item.text()).collect(Collectors.joining(","));
                Home home = new Home();
                home.setHomeName(title);
                home.setDetailUrl(detailUrl);
                home.setPrice(price);
                home.setTags(tags);
                home.setAreaId(areaID);
                String[] infos = info.split("/");
                if (infos.length < 4) continue;
                home.setLocation(infos[0].trim());
                home.setArea(infos[1].trim());
                home.setAbaft(infos[2].trim());
                home.setHouseType(infos[3].trim());
                home.setImg(src);
                list.add(home);

            }
        }
        return list;
    }

}
