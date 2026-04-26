package com.movie.model;

import java.math.BigDecimal;
import java.time.LocalDate;

public class BoxOffice {
    private Long id;
    private Long movieId;
    private String movieName;
    private BigDecimal boxOffice;
    private LocalDate createTime;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Long getMovieId() { return movieId; }
    public void setMovieId(Long movieId) { this.movieId = movieId; }

    public String getMovieName() { return movieName; }
    public void setMovieName(String movieName) { this.movieName = movieName; }

    public BigDecimal getBoxOffice() { return boxOffice; }
    public void setBoxOffice(BigDecimal boxOffice) { this.boxOffice = boxOffice; }

    public LocalDate getCreateTime() { return createTime; }
    public void setCreateTime(LocalDate createTime) { this.createTime = createTime; }
}