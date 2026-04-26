package com.movie.model;

import java.time.LocalDate;

public class Movie {
    private Long id;
    private String name;
    private String type;
    private Double score;
    private LocalDate releaseTime;
    private Integer hot;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getType() { return type; }
    public void setType(String type) { this.type = type; }

    public Double getScore() { return score; }
    public void setScore(Double score) { this.score = score; }

    public LocalDate getReleaseTime() { return releaseTime; }
    public void setReleaseTime(LocalDate releaseTime) { this.releaseTime = releaseTime; }

    public Integer getHot() { return hot; }
    public void setHot(Integer hot) { this.hot = hot; }
}