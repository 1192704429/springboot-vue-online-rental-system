package com.house.api.common.util;

import cn.hutool.core.collection.CollectionUtil;
import lombok.extern.slf4j.Slf4j;
import org.springframework.util.StringUtils;

import java.io.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.stream.Collectors;

/**
 * @description: 文件操作帮助类
 * @author: azhou
 * @create: 2022-07-02 10:31
 **/
@Slf4j
public class FileHandleUtil {
    /**
     * 获取文件夹中的所有文件名称
     *
     * @param path
     * @param list
     * @param handleDire 是否需要递归处理文件夹下面的文件夹
     * @return
     */
    public static List<String> getAllFileName(String path, List<String> list, Boolean handleDire, Boolean isPath) {
        File file = new File(path);
        // 这些路径名表示此抽象路径名所表示目录中的文件。
        File[] files = file.listFiles(new FileFilter() {
            @Override
            public boolean accept(File pathname) {
                return true;
            }
        });
        for (int i = 0; i < files.length; i++) {
            // 判断是否是目录，是的话继续递归
            if (files[i].isDirectory()) {
                if (handleDire) {
                    getAllFileName(files[i].getAbsolutePath(), list, handleDire, isPath);
                } else {
                    continue;
                }
            } else {
                // 否则添加到list
                // 获取全部文件名
                if (isPath) {
                    list.add(files[i].getAbsolutePath());
                } else {
                    list.add(files[i].getName());
                }
            }
        }
        return list;
    }


    /**
     * 读取文本文件内容
     *
     * @param fileName 文件路径
     * @return
     */
    public static String readTextFile(String fileName) {
        StringBuilder stringBuilder = new StringBuilder();
        Scanner sc = null;
        FileReader fileReader = null;
        try {
            fileReader = new FileReader(fileName);
            sc = new Scanner(fileReader);
            // 按行读取字符串
            while (sc.hasNextLine()) {
                String line = sc.nextLine();
                stringBuilder.append(line);
            }
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        } finally {
            try {
                fileReader.close();
                sc.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
        return stringBuilder.toString();
    }


    /**
     * 删除文件夹
     *
     * @param folderPath 文件夹完整绝对路径
     */
    public static void delFolder(String folderPath) {
        try {
            //删除完里面所有内容
            delAllFile(folderPath);
            String filePath = folderPath;
            filePath = filePath.toString();
            File myFilePath = new File(filePath);
            // 删除空文件夹
            myFilePath.delete();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /**
     * 删除指定文件夹下所有文件
     *
     * @param path 文件夹完整绝对路径
     * @return
     */
    public static boolean delAllFile(String path) {
        boolean flag = false;
        File file = new File(path);
        if (!file.exists()) {
            return flag;
        }
        if (!file.isDirectory()) {
            return flag;
        }
        String[] tempList = file.list();
        File temp = null;
        for (int i = 0; i < tempList.length; i++) {
            if (path.endsWith(File.separator)) {
                temp = new File(path + tempList[i]);
            } else {
                temp = new File(path + File.separator + tempList[i]);
            }
            if (temp.isFile()) {
                temp.delete();
            }
            if (temp.isDirectory()) {
                // 先删除文件夹里面的文件
                delAllFile(path + "/" + tempList[i]);
                // 再删除空文件夹
                delFolder(path + "/" + tempList[i]);
                flag = true;
            }
        }
        return flag;
    }

    /**
     * 移动文件到指定位置
     *
     * @param fileFullNameCurrent 要移动的文件全路径 D:\test\b.txt
     * @param fileFullNameTarget  移动到目标位置的文件全路径 D:\test\c\d\b.txt
     * @return 是否移动成功， true：成功；否则失败
     */
    public static Boolean moveFileToTarget(String fileFullNameCurrent, String fileFullNameTarget) {
        boolean ismove = false;
        File oldName = new File(fileFullNameCurrent);
        if (!oldName.exists()) {
            log.debug("{}", "要移动的文件不存在！");
            return ismove;
        }
        if (oldName.isDirectory()) {
            log.debug("{}", "要移动的文件是目录，不移动！");
            return false;
        }
        File newName = new File(fileFullNameTarget);
        if (newName.isDirectory()) {
            log.debug("{}", "移动到目标位置的文件是目录，不能移动！");
            return false;
        }
        String pfile = newName.getParent();
        File pdir = new File(pfile);
        if (!pdir.exists()) {
            pdir.mkdirs();
            log.debug("{}", "要移动到目标位置文件的父目录不存在，创建：" + pfile);
        }
        ismove = oldName.renameTo(newName);
        return ismove;
    }

    /**
     * 移动文件到指定文件夹
     *
     * @param fileFullNameCurrent 要移动的文件全路径 D:\test
     * @param fileFullNameTarget  移动到目标位置的文件全路径 D:\test\c\d
     * @param fileSuffix          文件的后缀 md
     * @param allDia              是否需要查找父文件夹中所有的子文件夹
     */
    public static void moveFileToTarget(String fileFullNameCurrent, String fileFullNameTarget, String fileSuffix, Boolean allDia) {
        List<String> allFileName = getAllFileName(fileFullNameCurrent, new ArrayList<>(), allDia, true);
        if (CollectionUtil.isEmpty(allFileName)) {
            log.error("父文件夹中没有文件,文件路径:{}", fileFullNameCurrent);
        }
        List<String> pathList = allFileName.stream().filter(item -> item.substring(item.lastIndexOf(".") + 1).equals(fileSuffix)).collect(Collectors.toList());
        if (CollectionUtil.isEmpty(pathList)) {
            log.error("没有匹配的文件,文件路径:{}", fileFullNameCurrent);
        }
        pathList.forEach(item -> {
            String name = item.substring(item.lastIndexOf("\\") + 1);
            moveFileToTarget(item, fileFullNameTarget + "/" + name);
        });
    }

    /**
     * 字符串转文件("测试文件内容", new File(""));
     *
     * @param text
     * @param fileName 文件名D:/test.txt
     */
    public static void toWriteFile(String text, String fileName) {
        BufferedReader br = null;
        BufferedWriter bw = null;
        try {
            File file = new File(fileName);
            if (!file.exists()) createFile(fileName);
            br = new BufferedReader(new StringReader(text));
            bw = new BufferedWriter(new FileWriter(file));
            // 字符缓冲区
            char[] buf = new char[1024 * 64];
            int len;
            while ((len = br.read(buf)) != -1) {
                bw.write(buf, 0, len);
            }
            bw.flush();
            br.close();
            bw.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /**
     * 创建多层目录
     *
     * @param path
     * @throws IOException
     */
    public static void createFile(String path) {
        if (!StringUtils.isEmpty(path)) {
            File file = new File(path);
            if (!file.getParentFile().exists()) {
                file.getParentFile().mkdirs();
            }
            try {
                file.createNewFile();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }

}
