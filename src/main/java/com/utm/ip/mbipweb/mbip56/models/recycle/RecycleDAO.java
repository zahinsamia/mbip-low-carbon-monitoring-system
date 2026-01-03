package com.utm.ip.mbipweb.mbip56.models.recycle;

import java.sql.Timestamp;

public class RecycleDAO {
    private int recycleId;
    private int userId;
    private String month;
    private Timestamp date;
    private double recycleAmount;

    public RecycleDAO() {
    }

    public RecycleDAO(int recycleId, int userId, String month, Timestamp date, double recycleAmount) {
        this.recycleId = recycleId;
        this.userId = userId;
        this.month = month;
        this.date = date;
        this.recycleAmount = recycleAmount;
    }

    // Getters and setters
    public int getRecycleId() {
        return recycleId;
    }

    public void setRecycleId(int recycleId) {
        this.recycleId = recycleId;
    }

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public String getMonth() {
        return month;
    }

    public void setMonth(String month) {
        this.month = month;
    }

    public Timestamp getDate() {
        return date;
    }

    public void setDate(Timestamp date) {
        this.date = date;
    }

    public double getRecycleAmount() {
        return recycleAmount;
    }

    public void setRecycleAmount(double recycleAmount) {
        this.recycleAmount = recycleAmount;
    }
}
