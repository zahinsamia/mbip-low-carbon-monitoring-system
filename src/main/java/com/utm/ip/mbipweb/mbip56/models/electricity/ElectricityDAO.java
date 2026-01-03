package com.utm.ip.mbipweb.mbip56.models.electricity;

import java.sql.Timestamp;

public class ElectricityDAO {
    private int electricityId;
    private int userId;
    private String month;
    private Timestamp date;
    private double electricityConsumption;

    public ElectricityDAO() {
    }

    public ElectricityDAO(int electricityId, int userId, Timestamp date, double electricityConsumption, String month) {
        this.electricityId = electricityId;
        this.userId = userId;
        this.date = date;
        this.month = month;
        this.electricityConsumption = electricityConsumption;
    }

    // Getters and Setters
    public int getElectricityId() {
        return electricityId;
    }

    public void setElectricityId(int electricityId) {
        this.electricityId = electricityId;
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

    public double getElectricityConsumption() {
        return electricityConsumption;
    }

    public void setElectricityConsumption(double electricityConsumption) {
        this.electricityConsumption = electricityConsumption;
    }
}
