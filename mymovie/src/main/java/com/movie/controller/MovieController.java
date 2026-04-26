package com.movie.controller;

import com.movie.mapper.MovieMapper;
import com.movie.utils.ResponseResult;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import javax.servlet.http.HttpServletResponse;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@CrossOrigin(origins = "*")
public class MovieController {

    @Autowired
    private MovieMapper movieMapper;

    @PostMapping("/getAllMovie")
    public ResponseResult getAllMovie() {
        return ResponseResult.success("success", movieMapper.getAllMovie());
    }

    @PostMapping("/getMovieByType")
    public ResponseResult getMovieByType(@RequestParam String type) {
        return ResponseResult.success("success", movieMapper.getMovieByType(type));
    }

    @PostMapping("/getHotMovie")
    public ResponseResult getHotMovie() {
        return ResponseResult.success("success", movieMapper.getHotMovie());
    }

    @PostMapping("/getNewMovie")
    public ResponseResult getNewMovie() {
        return ResponseResult.success("success", movieMapper.getNewMovie());
    }

    @PostMapping("/getTopScoreMovie")
    public ResponseResult getTopScoreMovie() {
        return ResponseResult.success("success", movieMapper.getTopScoreMovie());
    }

    @PostMapping("/getMovieById")
    public ResponseResult getMovieById(@RequestParam Long id) {
        return ResponseResult.success("success", movieMapper.getMovieById(id));
    }

    @PostMapping("/addMovie")
    public ResponseResult addMovie(
            @RequestParam String name,
            @RequestParam String type,
            @RequestParam Double score,
            @RequestParam String releaseTime,
            @RequestParam Integer hot,
            @RequestParam(required = false) String imageUrl
    ) {
        movieMapper.addMovie(name, type, score, releaseTime, hot, imageUrl);
        return ResponseResult.success("添加成功");
    }

    @PostMapping("/updateMovie")
    public ResponseResult updateMovie(
            @RequestParam Long id,
            @RequestParam(required = false) String name,
            @RequestParam(required = false) String type,
            @RequestParam(required = false) Double score,
            @RequestParam(required = false) String releaseTime,
            @RequestParam(required = false) Integer hot,
            @RequestParam(required = false) String imageUrl
    ) {
        movieMapper.updateMovie(id, name, type, score, releaseTime, hot, imageUrl);
        return ResponseResult.success("修改成功");
    }

    @PostMapping("/deleteMovie")
    public ResponseResult deleteMovie(@RequestParam Long id) {
        movieMapper.deleteMovie(id);
        return ResponseResult.success("删除成功");
    }

    @PostMapping("/searchMovie")
    public ResponseResult searchMovie(@RequestParam String keyword) {
        return ResponseResult.success("success", movieMapper.searchMovie(keyword));
    }

    @PostMapping("/getMovieTypes")
    public ResponseResult getMovieTypes() {
        return ResponseResult.success("success", movieMapper.getMovieTypes());
    }
    
    @PostMapping("/getMovieByPage")
    public ResponseResult getMovieByPage(@RequestParam int page, @RequestParam int size) {
        int offset = (page - 1) * size;
        List<Map<String, Object>> movies = movieMapper.getMovieByPage(offset, size);
        int total = movieMapper.getMovieCount();
        Map<String, Object> result = new HashMap<>();
        result.put("data", movies);
        result.put("total", total);
        result.put("page", page);
        result.put("size", size);
        result.put("totalPages", (int) Math.ceil((double) total / size));
        return ResponseResult.success("success", result);
    }

    @GetMapping("/getMovieImage/{movieId}")
    public void getMovieImage(@PathVariable Long movieId, HttpServletResponse response) {
        try {
            String projectRoot = System.getProperty("user.dir");
            String uploadDir = projectRoot + File.separator + "src" + File.separator + "main" + File.separator + "webapp" + File.separator + "images" + File.separator + "movies";
            
            File movieDir = new File(uploadDir);
            if (!movieDir.exists()) {
                response.setStatus(404);
                return;
            }
            
            File[] files = movieDir.listFiles((dir, name) -> name.startsWith("movie_" + movieId + "."));
            if (files == null || files.length == 0) {
                response.setStatus(404);
                return;
            }
            
            File imageFile = files[0];
            String extension = imageFile.getName().substring(imageFile.getName().lastIndexOf(".")).toLowerCase();
            
            String contentType = "image/jpeg";
            if (extension.equals(".png")) contentType = "image/png";
            else if (extension.equals(".gif")) contentType = "image/gif";
            else if (extension.equals(".webp")) contentType = "image/webp";
            
            response.setContentType(contentType);
            response.setHeader("Cache-Control", "max-age=3600");
            
            try (FileInputStream fis = new FileInputStream(imageFile);
                 OutputStream os = response.getOutputStream()) {
                byte[] buffer = new byte[1024];
                int bytesRead;
                while ((bytesRead = fis.read(buffer)) != -1) {
                    os.write(buffer, 0, bytesRead);
                }
            }
            
            System.out.println("========== Image served: /getMovieImage/" + movieId + " -> " + imageFile.getPath());
        } catch (Exception e) {
            e.printStackTrace();
            response.setStatus(500);
        }
    }

    @PostMapping("/uploadMovieImage")
    public ResponseResult uploadMovieImage(@RequestParam Long movieId, @RequestParam("file") MultipartFile file) {
        if (movieId == null || movieId <= 0) {
            return ResponseResult.fail("电影ID无效");
        }

        if (file == null || file.isEmpty()) {
            return ResponseResult.fail("请选择要上传的图片");
        }

        try {
            String originalFilename = file.getOriginalFilename();
            if (originalFilename == null || !originalFilename.contains(".")) {
                return ResponseResult.fail("无效的文件名");
            }

            String extension = originalFilename.substring(originalFilename.lastIndexOf("."));
            if (!extension.matches("\\.(jpg|jpeg|png|gif|webp)$")) {
                return ResponseResult.fail("仅支持 jpg、jpeg、png、gif、webp 格式的图片");
            }

            String projectRoot = System.getProperty("user.dir");
            String uploadDir = projectRoot + File.separator + "src" + File.separator + "main" + File.separator + "webapp" + File.separator + "images" + File.separator + "movies";
            File uploadDirFile = new File(uploadDir);
            if (!uploadDirFile.exists()) {
                boolean created = uploadDirFile.mkdirs();
                if (!created) {
                    return ResponseResult.fail("无法创建上传目录: " + uploadDir);
                }
            }
            
            String targetUploadDir = projectRoot + File.separator + "target" + File.separator + "classes" + File.separator + "static" + File.separator + "images" + File.separator + "movies";
            File targetUploadDirFile = new File(targetUploadDir);
            if (!targetUploadDirFile.exists()) {
                targetUploadDirFile.mkdirs();
            }

            String newFilename = "movie_" + movieId + extension;
            String srcFilePath = uploadDir + File.separator + newFilename;
            String targetFilePath = targetUploadDir + File.separator + newFilename;

            File srcDest = new File(srcFilePath);
            File targetDest = new File(targetFilePath);
            
            byte[] fileBytes = file.getBytes();
            
            try (java.io.FileOutputStream fos = new java.io.FileOutputStream(srcDest)) {
                fos.write(fileBytes);
            }
            
            try (java.io.FileOutputStream fos = new java.io.FileOutputStream(targetDest)) {
                fos.write(fileBytes);
            }

            String imageUrl = "/images/movies/" + newFilename;
            int result = movieMapper.updateMovieImage(movieId, imageUrl);
            
            System.out.println("========== Image uploaded: " + imageUrl);
            System.out.println("========== Source path: " + srcFilePath);
            System.out.println("========== Target path: " + targetFilePath);
            
            if (result > 0) {
                return ResponseResult.success("上传成功", imageUrl);
            } else {
                srcDest.delete();
                targetDest.delete();
                return ResponseResult.fail("更新电影信息失败");
            }
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseResult.fail("上传失败：" + e.getMessage());
        }
    }
}