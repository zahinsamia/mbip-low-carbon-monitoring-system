package com.utm.ip.mbipweb.mbip56.models.water;

public class WaterDAO {
    private int waterID;
    private String userID;
    private String dateRecorded;
    private float waterUsage;

    // Default constructor
    public WaterDAO() {
        this.waterID = 0;
        this.userID = " ";
        this.dateRecorded = " ";
        this.waterUsage = 0.0f;
    }

    // Parameterized constructor
    public WaterDAO(int waterID, String userID, String dateRecorded, float waterUsage) {
        this.waterID = waterID;
        this.userID = userID;
        this.dateRecorded = dateRecorded;
        this.waterUsage = waterUsage;
    }

    // Getter and Setter for waterID
    public int getWaterID() {
        return waterID;
    }

    public void setWaterID(int waterID) {
        this.waterID = waterID;
    }

    // Getter and Setter for userID
    public String getUserID() {
        return userID;
    }

    public void setUserID(String userID) {
        this.userID = userID;
    }

    // Getter and Setter for dateRecorded
    public String getDateRecorded() {
        return dateRecorded;
    }

    public void setDateRecorded(String dateRecorded) {
        this.dateRecorded = dateRecorded;
    }

    // Getter and Setter for waterUsage
    public float getWaterUsage() {
        return waterUsage;
    }

    public void setWaterUsage(float waterUsage) {
        this.waterUsage = waterUsage;
    }
}
