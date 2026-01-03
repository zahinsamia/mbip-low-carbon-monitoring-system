package com.utm.ip.mbipweb.mbip56.models.electricity;

import java.sql.Timestamp;

public class Electricity {
    private int electricityID;
    private int userID;
    private String month;

    private Timestamp dateRecorded;
    private double electricityConsumption;

    // Default constructor
    public Electricity() {
    }

    // Parameterized constructor
    public Electricity(int electricityID, int userID, Timestamp dateRecorded, double electricityConsumption) {
        this.electricityID = electricityID;
        this.userID = userID;
        this.dateRecorded = dateRecorded;
        this.electricityConsumption = electricityConsumption;
    }

    // Getters and setters for all fields
    public int getElectricityID() {
        return electricityID;
    }

    public void setElectricityID(int electricityID) {
        this.electricityID = electricityID;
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

    public double getElectricityConsumption() {
        return electricityConsumption;
    }

    public void setElectricityConsumption(double electricityConsumption) {
        this.electricityConsumption = electricityConsumption;
    }

    public void fromDAO(final ElectricityDAO dao) {
        this.electricityID = dao.getElectricityId(); // Corrected method name
        this.userID = dao.getUserId();
        this.dateRecorded = dao.getDate();
        this.electricityConsumption = dao.getElectricityConsumption();
        this.month = dao.getMonth();
    }
    
    public ElectricityDAO toDAO() {
        ElectricityDAO dao = new ElectricityDAO();
        dao.setElectricityId(this.electricityID); // Corrected method name
        dao.setUserId(this.userID);
        dao.setDate(this.dateRecorded);
        dao.setMonth(this.month);
        dao.setElectricityConsumption(this.electricityConsumption);
        return dao;
    }
    // Constructor to create from DAO
    public Electricity(ElectricityDAO dao) {
        this.fromDAO(dao);
    }

    @Override
    public String toString() {
        return "Electricity{" +
                "electricityID=" + electricityID +
                ", userID='" + userID + '\'' +
                ", dateRecorded='" + dateRecorded + '\'' +
                ", electricityConsumption=" + electricityConsumption +
                '}';
    }
}
