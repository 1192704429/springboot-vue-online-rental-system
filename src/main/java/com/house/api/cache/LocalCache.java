package com.house.api.cache;

import cn.hutool.core.collection.CollectionUtil;

import java.util.*;

/**
 * @description: LocalCache
 * @author: azhou
 * @Create: 2023-03-26 15:02
 */
public class LocalCache {

    public static Set<String> tagSetCache;

    public static Map<String, Set<String>> userTagMap = new HashMap();


    public static void setTagSetCache(Set<String> tagSetCache1) {
        tagSetCache = tagSetCache1;
    }

    public static void addTagSetCache(List<String> tagSetCache1) {
        tagSetCache.addAll(tagSetCache1);
    }

    public static void addTagSetCache(String tagSetCache1) {
        tagSetCache.add(tagSetCache1);
    }


    public static Set<String> getTagSetCache() {
        return tagSetCache;
    }

    public static void setUserTagSetCache(String key, List<String> tagList) {
        Set<String> set = userTagMap.get(key);
        if (CollectionUtil.isEmpty(set)) {
            set = new HashSet<>();
        }else {
            set.clear();
        }
        set.addAll(tagList);
        userTagMap.put(key, set);
    }

    public static Set<String> getUserTagSetCache(String key) {
        return userTagMap.get(key);
    }
}
