package com.utm.ip.mbipweb.mbip56.models.recycle;

import java.sql.Timestamp;

import com.utm.ip.mbipweb.mbip56.models.electricity.ElectricityDAO;

public class Recycle {
    private int recycleID;
    private int userID;
    private String month;
    private Timestamp dateRecorded;
    private double recycleAmount;

    // Default constructor
    public Recycle() {
    }

    // Parameterized constructor
    public Recycle(int recycleID, int userID, String month, Timestamp dateRecorded, double recycleAmount) {
        this.recycleID = recycleID;
        this.userID = userID;
        this.month = month;
        this.dateRecorded = dateRecorded;
        this.recycleAmount = recycleAmount;
    }

    // Getters and setters for all fields
    public int getRecycleID() {
        return recycleID;
    }

    public void setRecycleID(int recycleID) {
        this.recycleID = recycleID;
    }

    public int getUserID() {
        return userID;
    }

    public void setUserID(int userID) {
        this.userID = userID;
    }

    public String getMonth() {
        return month;
    }

    public void setMonth(String month) {
        this.month = month;
    }

    public Timestamp getDateRecorded() {
        return dateRecorded;
    }

    public void setDateRecorded(Timestamp dateRecorded) {
        this.dateRecorded = dateRecorded;
    }

    public double getRecycleAmount() {
        return recycleAmount;
    }

    public void setRecycleAmount(double recycleAmount) {
        this.recycleAmount = recycleAmount;
    }

    // Add conversion methods from DAO if necessary
    // ...

    
    public void fromDAO(final RecycleDAO dao) {
        this.recycleID = dao.getRecycleId(); // Corrected method name
        this.userID = dao.getUserId();
        this.dateRecorded = dao.getDate();
        this.recycleAmount = dao.getRecycleAmount();
        this.month = dao.getMonth();
    }
    
    public RecycleDAO toDAO() {
        RecycleDAO dao = new RecycleDAO();
        dao.setRecycleId(this.recycleID); // Corrected method name
        dao.setUserId(this.userID);
        dao.setDate(this.dateRecorded);
        dao.setMonth(this.month);
        dao.setRecycleAmount(this.recycleAmount);
        return dao;
    }
    // Constructor to create from DAO
    public Recycle(RecycleDAO dao) {
        this.fromDAO(dao);
    }

    @Override
    public String toString() {
        return "Recycle{" +
                "recycleID=" + recycleID +
                ", userID=" + userID +
                ", month='" + month + '\'' +
                ", dateRecorded=" + dateRecorded +
                ", recycleAmount=" + recycleAmount +
                '}';
    }
}
