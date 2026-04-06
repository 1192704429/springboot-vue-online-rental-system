package com.house.api.common.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import java.nio.file.Path;
import java.nio.file.Paths;

/**
 * 将本地上传目录映射为 HTTP：/{spring.application.name}/**
 * （与 UploadController、file.access-url 一致；Controller 映射优先于本静态资源）
 */
@Configuration
public class UploadStaticResourceConfig implements WebMvcConfigurer {

    @Value("${file.upload-dir:C:/uploads/}")
    private String uploadDir;

    @Value("${spring.application.name}")
    private String appName;

    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        Path dir = Paths.get(uploadDir, appName).toAbsolutePath().normalize();
        String location = dir.toUri().toString();
        if (!location.endsWith("/")) {
            location += "/";
        }
        registry.addResourceHandler("/" + appName + "/**")
                .addResourceLocations(location);
    }
}
