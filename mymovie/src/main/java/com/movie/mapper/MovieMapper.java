package com.movie.mapper;

import org.apache.ibatis.annotations.*;
import java.util.List;
import java.util.Map;

@Mapper
public interface MovieMapper {

    @Select("SELECT id, name, type, score, release_time as releaseTime, heat, image_url as imageUrl FROM movie")
    List<Map<String, Object>> getAllMovie();

    @Select("SELECT id, name, type, score, release_time as releaseTime, heat, image_url as imageUrl FROM movie WHERE type = #{type}")
    List<Map<String, Object>> getMovieByType(@Param("type") String type);

    @Select("SELECT id, name, type, score, release_time as releaseTime, heat, image_url as imageUrl FROM movie ORDER BY heat DESC")
    List<Map<String, Object>> getHotMovie();

    @Select("SELECT id, name, type, score, release_time as releaseTime, heat, image_url as imageUrl FROM movie ORDER BY release_time DESC")
    List<Map<String, Object>> getNewMovie();

    @Select("SELECT id, name, type, score, release_time as releaseTime, heat, image_url as imageUrl FROM movie ORDER BY score DESC")
    List<Map<String, Object>> getTopScoreMovie();

    @Select("SELECT id, name, type, score, release_time as releaseTime, heat, image_url as imageUrl FROM movie WHERE id = #{id}")
    Map<String, Object> getMovieById(@Param("id") Long id);

    @Insert("INSERT INTO movie(name, type, score, release_time, heat, image_url) VALUES(#{name}, #{type}, #{score}, #{releaseTime}, #{hot}, #{imageUrl})")
    int addMovie(
            @Param("name") String name,
            @Param("type") String type,
            @Param("score") Double score,
            @Param("releaseTime") String releaseTime,
            @Param("hot") Integer hot,
            @Param("imageUrl") String imageUrl
    );

    @Update("UPDATE movie SET name=#{name}, type=#{type}, score=#{score}, release_time=#{releaseTime}, heat=#{hot}, image_url=#{imageUrl} WHERE id=#{id}")
    int updateMovie(
            @Param("id") Long id,
            @Param("name") String name,
            @Param("type") String type,
            @Param("score") Double score,
            @Param("releaseTime") String releaseTime,
            @Param("hot") Integer hot,
            @Param("imageUrl") String imageUrl
    );

    @Update("UPDATE movie SET image_url=#{imageUrl} WHERE id=#{id}")
    int updateMovieImage(@Param("id") Long id, @Param("imageUrl") String imageUrl);

    @Delete("DELETE FROM movie WHERE id=#{id}")
    int deleteMovie(@Param("id") Long id);

    @Select("SELECT id, name, type, score, release_time as releaseTime, heat, image_url as imageUrl FROM movie WHERE name LIKE CONCAT('%', #{keyword}, '%')")
    List<Map<String, Object>> searchMovie(@Param("keyword") String keyword);

    @Select("SELECT DISTINCT type FROM movie")
    List<String> getMovieTypes();
    
    @Select("SELECT id, name, type, score, release_time as releaseTime, heat, image_url as imageUrl FROM movie LIMIT #{offset}, #{size}")
    List<Map<String, Object>> getMovieByPage(@Param("offset") int offset, @Param("size") int size);
    
    @Select("SELECT COUNT(*) FROM movie")
    int getMovieCount();
}