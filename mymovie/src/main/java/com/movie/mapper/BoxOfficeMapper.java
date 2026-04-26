package com.movie.mapper;

import org.apache.ibatis.annotations.*;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

@Mapper
public interface BoxOfficeMapper {

    @Select("SELECT id, movie_id as movieId, movie_name as movieName, total_box as totalBox, create_time as createTime FROM box_office")
    List<Map<String, Object>> getAllBoxOffice();

    @Select("SELECT id, movie_id as movieId, movie_name as movieName, total_box as totalBox, create_time as createTime FROM box_office ORDER BY total_box DESC")
    List<Map<String, Object>> getBoxOfficeRank();

    @Select("SELECT id, movie_id as movieId, movie_name as movieName, total_box as totalBox, create_time as createTime FROM box_office LIMIT #{offset}, #{pageSize}")
    List<Map<String, Object>> getBoxOfficeByPage(int offset, int pageSize);

    @Select("SELECT id, movie_id as movieId, movie_name as movieName, total_box as totalBox, create_time as createTime FROM box_office ORDER BY total_box DESC LIMIT 10")
    List<Map<String, Object>> getTop10BoxOffice();

    @Select("SELECT id, movie_id as movieId, movie_name as movieName, total_box as totalBox, create_time as createTime FROM box_office WHERE id = #{id}")
    Map<String, Object> getBoxOfficeById(@Param("id") Long id);

    @Insert("INSERT INTO box_office(movie_id, movie_name, total_box) VALUES(#{movieId}, #{movieName}, #{boxOffice})")
    int addBoxOffice(
            @Param("movieId") Long movieId,
            @Param("movieName") String movieName,
            @Param("boxOffice") BigDecimal boxOffice
    );

    @Update("UPDATE box_office SET movie_id=#{movieId}, movie_name=#{movieName}, total_box=#{boxOffice} WHERE id=#{id}")
    int updateBoxOffice(
            @Param("id") Long id,
            @Param("movieId") Long movieId,
            @Param("movieName") String movieName,
            @Param("boxOffice") BigDecimal boxOffice
    );

    @Delete("DELETE FROM box_office WHERE id=#{id}")
    int deleteBoxOffice(@Param("id") Long id);

    @Select("SELECT SUM(total_box) as total FROM box_office")
    Map<String, Object> getTotalBoxOffice();
}