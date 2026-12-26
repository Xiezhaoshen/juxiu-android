package com.benben.room.utils;

import java.io.Serializable;
import java.util.List;

public class PaginationHelper implements Serializable {
    public static final int ITEMS_PER_PAGE = 8;
    public static final int ITEMS_PER_ROW = 4;
    private List<String> dataList;
    private int currentPage = 0;

    public PaginationHelper(List<String> data) {
        this.dataList = data;
    }

    public int getTotalPages() {
        return (int) Math.ceil((double) dataList.size() / ITEMS_PER_PAGE);
    }

    // 获取当前页数据
    public List<String> getCurrentPageData() {
        int start = currentPage * ITEMS_PER_PAGE;
        int end = Math.min(start + ITEMS_PER_PAGE, dataList.size());
        return dataList.subList(start, end);
    }
    public List<String> getCurrentPageData(int position) {
        int start = position * ITEMS_PER_PAGE;
        int end = Math.min(start + ITEMS_PER_PAGE, dataList.size());
        return dataList.subList(start, end);
    }
    public void nextPage() {
        if (currentPage < getTotalPages() - 1) currentPage++;
    }

    public void prevPage() {
        if (currentPage > 0) currentPage--;
    }

    public int getCurrentPage() {
        return currentPage;
    }
}
