package com.movie.controller;

import com.movie.mapper.UserMapper;
import com.movie.utils.ResponseResult;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@CrossOrigin(origins = "*")
public class UserController {

    @Autowired
    private UserMapper userMapper;

    @PostMapping("/registerUser")
    public ResponseResult registerUser(
            @RequestParam String username,
            @RequestParam String password
    ) {
        userMapper.registerUser(username, password, 0);
        return ResponseResult.success("注册成功");
    }

    @PostMapping("/loginUser")
    public ResponseResult loginUser(
            @RequestParam String username,
            @RequestParam String password
    ) {
        return ResponseResult.success("登录成功", userMapper.loginUser(username, password));
    }

    @PostMapping("/updateUser")
    public ResponseResult updateUser(
            @RequestParam Integer id,
            @RequestParam(required = false) String password,
            @RequestParam(required = false) String phone,
            @RequestParam(required = false) String email
    ) {
        userMapper.updateUserInfo(id, password, phone, email);
        return ResponseResult.success("修改成功");
    }

    @PostMapping("/getUserRole")
    public ResponseResult getUserRole(@RequestParam Integer id) {
        return ResponseResult.success("获取成功", userMapper.getUserRole(id));
    }

    @PostMapping("/getUserById")
    public ResponseResult getUserById(@RequestParam Integer id) {
        return ResponseResult.success("获取成功", userMapper.getUserById(id));
    }

    @PostMapping("/getAllUsers")
    public ResponseResult getAllUsers() {
        return ResponseResult.success("获取成功", userMapper.getAllUsers());
    }

    @PostMapping("/deleteUser")
    public ResponseResult deleteUser(@RequestParam Integer id) {
        userMapper.deleteUser(id);
        return ResponseResult.success("删除成功");
    }
}