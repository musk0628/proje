package com.movie.mapper;

import org.apache.ibatis.annotations.*;

import java.util.List;
import java.util.Map;

@Mapper
public interface UserMapper {

    @Insert("INSERT INTO user(username,password,role) VALUES(#{username}, #{password}, #{role})")
    int registerUser(
            @Param("username") String username,
            @Param("password") String password,
            @Param("role") int role
    );

    @Select("SELECT id, username, password, phone, email, role, create_time as createTime FROM user WHERE username=#{username} AND password=#{password}")
    Map<String, Object> loginUser(
            @Param("username") String username,
            @Param("password") String password
    );

    @Update("UPDATE user SET password=#{password} WHERE id=#{id}")
    int updateUser(
            @Param("id") Integer id,
            @Param("password") String password
    );

    @Update("UPDATE user SET password=#{password}, phone=#{phone}, email=#{email} WHERE id=#{id}")
    int updateUserInfo(
            @Param("id") Integer id,
            @Param("password") String password,
            @Param("phone") String phone,
            @Param("email") String email
    );

    @Select("SELECT role FROM user WHERE id=#{id}")
    Integer getUserRole(@Param("id") Integer id);

    @Select("SELECT id, username, password, phone, email, role, create_time as createTime FROM user WHERE id=#{id}")
    Map<String, Object> getUserById(@Param("id") Integer id);

    @Select("SELECT id, username, password, phone, email, role, create_time as createTime FROM user")
    List<Map<String, Object>> getAllUsers();

    @Delete("DELETE FROM user WHERE id=#{id}")
    int deleteUser(@Param("id") Integer id);
}