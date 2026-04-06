package com.house.api.controller;

import com.house.api.common.ReturnMsg;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.UUID;

/**
 * 通用文件上传：保存到本地目录，通过本服务 /{spring.application.name}/** 静态映射访问，无需单独图片服务器。
 */
@RestController
@RequestMapping("/upload")
@Slf4j
public class UploadController {

    @Value("${file.upload-dir:C:/uploads/}")
    private String uploadDir;

    @Value("${spring.application.name}")
    private String appName;

    @Value("${file.access-url}")
    private String fileAccessUrl;

    /**
     * 上传并返回完整访问 URL（推荐）
     */
    @PostMapping("/file/url")
    public ReturnMsg uploadFileReturnUrl(@RequestParam("file") MultipartFile file) {
        return doUpload(file, true);
    }

    /**
     * 上传并只返回相对路径：{appName}/文件名
     */
    @PostMapping("/file/name")
    public ReturnMsg uploadFileReturnFileName(@RequestParam("file") MultipartFile file) {
        return doUpload(file, false);
    }

    /**
     * 兼容旧前端：等同于 /file/url
     */
    @PostMapping("/file")
    public ReturnMsg uploadImg(@RequestParam("file") MultipartFile file) {
        return doUpload(file, true);
    }

    private ReturnMsg doUpload(MultipartFile file, boolean returnFullUrl) {
        if (file == null || file.isEmpty()) {
            return ReturnMsg.error("文件为空，请选择文件上传");
        }
        String originalFilename = file.getOriginalFilename();
        if (originalFilename == null || originalFilename.isEmpty()) {
            return ReturnMsg.error("文件名无效");
        }
        int dot = originalFilename.lastIndexOf('.');
        String fileExtension = dot >= 0 ? originalFilename.substring(dot) : "";
        String oldName = dot >= 0 ? originalFilename.substring(0, dot) : originalFilename;
        if (oldName.length() > 80) {
            oldName = oldName.substring(0, 80);
        }
        oldName = oldName.replaceAll("[\\\\/:*?\"<>|]", "_");

        String newFilename = UUID.randomUUID() + "-" + oldName + fileExtension;
        Path uploadPath = Paths.get(uploadDir, appName).normalize();

        try {
            Files.createDirectories(uploadPath);
            Path filePath = uploadPath.resolve(newFilename);
            try (InputStream in = file.getInputStream()) {
                Files.copy(in, filePath, StandardCopyOption.REPLACE_EXISTING);
            }
        } catch (IOException e) {
            log.error("文件上传失败", e);
            return ReturnMsg.error("文件上传失败: " + e.getMessage());
        }

        String relative = appName + "/" + newFilename;
        if (!returnFullUrl) {
            return ReturnMsg.ok(relative);
        }
        String base = fileAccessUrl.endsWith("/") ? fileAccessUrl : fileAccessUrl + "/";
        return ReturnMsg.ok(base + relative);
    }
}
