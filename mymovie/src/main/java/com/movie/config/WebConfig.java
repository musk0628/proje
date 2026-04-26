package com.movie.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import javax.annotation.PostConstruct;
import java.io.File;

@Configuration
public class WebConfig implements WebMvcConfigurer {

    private String projectRoot;
    private String uploadPath;

    @PostConstruct
    public void init() {
        projectRoot = System.getProperty("user.dir");
        uploadPath = projectRoot + File.separator + "src" + File.separator + "main" + File.separator + "webapp" + File.separator + "images" + File.separator;
        File uploadDir = new File(uploadPath);
        if (!uploadDir.exists()) {
            uploadDir.mkdirs();
        }
        System.out.println("========================================");
        System.out.println("WebConfig initialized");
        System.out.println("Project Root: " + projectRoot);
        System.out.println("Images Upload Path: " + uploadPath);
        System.out.println("========================================");
    }

    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        System.out.println("========================================");
        System.out.println("Registering resource handler for /images/**");
        System.out.println("Resource Location: file:" + uploadPath);
        System.out.println("========================================");
        
        registry.addResourceHandler("/images/**")
                .addResourceLocations("file:" + uploadPath, "classpath:/static/images/")
                .setCachePeriod(0);
    }
    
    @Override
    public void addCorsMappings(CorsRegistry registry) {
        registry.addMapping("/**")
                .allowedOrigins("*")
                .allowedMethods("GET", "POST", "PUT", "DELETE")
                .allowedHeaders("*");
    }
}