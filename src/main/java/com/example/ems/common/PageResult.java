package com.example.ems.common;

import com.example.ems.entity.Employee;

import java.util.List;

public class PageResult<T> {
    private Long total;
    private Integer page;
    private Integer pageSize;
    private Long totalPages;
    private List<T> records;

    public PageResult() {
    }
    public PageResult(Long total, Integer page, Integer pageSize, Long totalPages, List<T> records) {
        this.total = total;
        this.page = page;
        this.pageSize = pageSize;
        this.totalPages = totalPages;
        this.records = records;
    }

    public Long getTotal() {
        return total;
    }
    public void setTotal(Long total) {
        this.total = total;
    }
    public Integer getPage() {
        return page;
    }
    public void setPage(Integer page) {
        this.page = page;
    }
    public Integer getPageSize() {
        return pageSize;
    }
    public void setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
    }
    public Long getTotalPages() {
        return totalPages;
    }
    public void setTotalPages(Long totalPages) {
        this.totalPages = totalPages;
    }
    public List<T> getRecords() {
        return records;
    }
    public void setRecords(List<T> records) {
        this.records = records;
    }
}
