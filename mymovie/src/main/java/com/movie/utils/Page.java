package com.movie.utils;

import java.util.List;

public class Page<T> {
    private int pageNo;
    private int pageTotal;
    private int totalCount;
    private List<T> result;

    public Page(int pageNo, int pageTotal) {
        this.pageNo = pageNo;
        this.pageTotal = pageTotal;
    }

    public void setResult(List<T> result, int totalCount) {
        this.result = result;
        this.totalCount = totalCount;
    }

    public int getPageNo() { return pageNo; }
    public void setPageNo(int pageNo) { this.pageNo = pageNo; }

    public int getPageTotal() { return pageTotal; }
    public void setPageTotal(int pageTotal) { this.pageTotal = pageTotal; }

    public int getTotalCount() { return totalCount; }
    public void setTotalCount(int totalCount) { this.totalCount = totalCount; }

    public List<T> getResult() { return result; }
    public void setResult(List<T> result) { this.result = result; }
}