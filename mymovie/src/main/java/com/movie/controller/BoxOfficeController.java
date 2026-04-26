package com.movie.controller;

import com.movie.mapper.BoxOfficeMapper;
import com.movie.utils.ResponseResult;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.Map;

@RestController
@CrossOrigin(origins = "*")
public class BoxOfficeController {

    @Autowired
    private BoxOfficeMapper boxOfficeMapper;

    //这段代码定义了一个POST接口 `/getAllBoxOffice`，用于获取所有票房数据。
    // 通过 `boxOfficeMapper.getAllBoxOffice()` 查询数据库，并返回统一的响应结果格式
    // `ResponseResult`。
    @PostMapping("/getAllBoxOffice")
    public ResponseResult getAllBoxOffice() {
        return ResponseResult.success("success", boxOfficeMapper.getAllBoxOffice());
    }

    @PostMapping("/getBoxOfficeRank")
    public ResponseResult getBoxOfficeRank() {
        return ResponseResult.success("success", boxOfficeMapper.getBoxOfficeRank());
    }

    //分页
    @PostMapping("/getAllBoxOfficeByPage")
    public ResponseResult getAllBoxOfficeByPage(@RequestParam(defaultValue = "1") int currentPage) {
        int pageSize = 10;
        int offset = (currentPage - 1) * pageSize;
        return ResponseResult.success("success", boxOfficeMapper.getBoxOfficeByPage(offset, pageSize));
    }


    @PostMapping("/getTop10BoxOffice")
    public ResponseResult getTop10BoxOffice() {
        return ResponseResult.success("success", boxOfficeMapper.getTop10BoxOffice());
    }

    @PostMapping("/getBoxOfficeById")
    public ResponseResult getBoxOfficeById(@RequestParam Long id) {
        return ResponseResult.success("success", boxOfficeMapper.getBoxOfficeById(id));
    }

    @PostMapping("/addBoxOffice")
    public ResponseResult addBoxOffice(
            @RequestParam Long movieId,
            @RequestParam String movieName,
            @RequestParam BigDecimal boxOffice
    ) {
        boxOfficeMapper.addBoxOffice(movieId, movieName, boxOffice);
        return ResponseResult.success("添加成功");
    }

    @PostMapping("/updateBoxOffice")
    public ResponseResult updateBoxOffice(
            @RequestParam Long id,
            @RequestParam(required = false) Long movieId,
            @RequestParam(required = false) String movieName,
            @RequestParam(required = false) BigDecimal boxOffice
    ) {
        boxOfficeMapper.updateBoxOffice(id, movieId, movieName, boxOffice);
        return ResponseResult.success("修改成功");
    }

    @PostMapping("/deleteBoxOffice")
    public ResponseResult deleteBoxOffice(@RequestParam Long id) {
        boxOfficeMapper.deleteBoxOffice(id);
        return ResponseResult.success("删除成功");
    }

    @PostMapping("/getTotalBoxOffice")
    public ResponseResult getTotalBoxOffice() {
        return ResponseResult.success("success", boxOfficeMapper.getTotalBoxOffice());
    }
}