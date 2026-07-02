package com.example.springboot.controller;

import cn.hutool.core.io.FileUtil;
import com.example.springboot.common.Result;
import com.example.springboot.exception.CustomException;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.io.OutputStream;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * @Author：高宇
 * @Description：
 * @Data Created in 2026-05-1512:04
 * @Modified By:
 */
@RestController
@RequestMapping("/file")
public class FileController {
    // 获得该项目根路径，用于存储上传的文件
    private static final String filePath = System.getProperty("user.dir").replace("\\springboot", "") + "/file/img/";

    /**
     * 文件上传接口
     * @param file 上传的文件
     * @return 上传结果，包含文件访问URL
     */
    @PostMapping("/upload")
    public Result upload(MultipartFile file) {
        // 获取原始文件名
        String originalFilename = file.getOriginalFilename();

        // 检查文件存储目录是否存在，不存在则创建
        if (!FileUtil.isDirectory(filePath)) {
            FileUtil.mkdir(filePath);
        }

        // 给文件名加唯一标识，避免重名
        String filename = System.currentTimeMillis() + "_" + originalFilename;
        String realPath = filePath + filename;

        try {
            // 将文件写入指定路径
            FileUtil.writeBytes(file.getBytes(), realPath);
        } catch (IOException e) {
            e.printStackTrace();
            throw new CustomException("500", "文件上传失败");
        }

        // 构建图片预览URL
        String url = "http://localhost:9090/file/preview/" + filename;
        return Result.success(url);
    }

    /**
     * 图片预览接口（直接显示图片，不下载）
     * @param filename 文件名
     * @param response HTTP响应对象
     */
    @GetMapping("/preview/{filename}")
    public void preview(@PathVariable String filename, HttpServletResponse response) {
        try {
            // 设置响应内容类型为图片
            String extension = filename.substring(filename.lastIndexOf(".") + 1).toLowerCase();
            String contentType = switch (extension) {
                case "jpg", "jpeg" -> "image/jpeg";
                case "png" -> "image/png";
                case "gif" -> "image/gif";
                case "webp" -> "image/webp";
                default -> "image/jpeg";
            };
            response.setContentType(contentType);

            // 获取输出流
            OutputStream outputStream = response.getOutputStream();
            // 构建文件真实路径
            String realPath = filePath + filename;
            // 读取文件字节
            byte[] bytes = FileUtil.readBytes(realPath);
            // 写入输出流
            outputStream.write(bytes);
            outputStream.flush();
            outputStream.close();
        } catch (IOException e) {
            e.printStackTrace();
            throw new CustomException("500", "图片预览失败");
        }
    }

    /**
     * 文件下载接口
     * @param filename 文件名
     * @param response HTTP响应对象
     */
    @GetMapping("/download/{filename}")
    public void download(@PathVariable String filename, HttpServletResponse response) {
        try {
            // 设置响应头，指定文件下载方式和文件名
            response.addHeader("Content-Disposition", "attachment;filename=" + URLEncoder.encode(filename, StandardCharsets.UTF_8));
            // 设置响应内容类型为二进制流
            response.setContentType("application/octet-stream");

            // 获取输出流
            OutputStream outputStream = response.getOutputStream();
            // 构建文件真实路径
            String realPath = filePath + filename;
            // 读取文件字节
            byte[] bytes = FileUtil.readBytes(realPath);
            // 写入输出流
            outputStream.write(bytes);
            outputStream.flush();
            outputStream.close();
        } catch (IOException e) {
            e.printStackTrace();
            throw new CustomException("500", "文件下载失败");
        }
    }

    /**
     * WangEditor编辑器文件上传接口
     * @param file 上传的文件
     * @return 编辑器要求格式的响应
     */
    @PostMapping("/wang/upload")
    public Map<String, Object> wangEditorUpLoad(MultipartFile file) {
        // 获取原始文件名
        String originalFilename = file.getOriginalFilename();

        // 检查文件存储目录是否存在，不存在则创建
        if (!FileUtil.isDirectory(filePath)) {
            FileUtil.mkdir(filePath);
        }

        // 给文件名加唯一标识，避免重名
        String filename = System.currentTimeMillis() + "_" + originalFilename;
        String realPath = filePath + filename;

        try {
            // 将文件写入指定路径
            FileUtil.writeBytes(file.getBytes(), realPath);
        } catch (IOException e) {
            e.printStackTrace();
            throw new CustomException("500", "文件上传失败");
        }

        // 构建图片预览URL
        String url = "http://localhost:9090/file/preview/" + filename;

        // 构建编辑器要求格式的响应
        Map<String, Object> resMap = new HashMap<>();
        List<Map<String, Object>> list = new ArrayList<>();
        Map<String, Object> urlMap = new HashMap<>();
        urlMap.put("url", url);  // url 应该是完整的图片访问地址
        list.add(urlMap);
        resMap.put("errno", 0);   // 0 表示成功，其他值表示失败
        resMap.put("data", list); // data 必须是数组格式
        return resMap;
    }
}
