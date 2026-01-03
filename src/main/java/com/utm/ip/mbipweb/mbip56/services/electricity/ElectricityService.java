package com.utm.ip.mbipweb.mbip56.services.electricity;

import com.utm.ip.mbipweb.mbip56.models.electricity.ElectricityDAO;
import java.util.List;

public interface ElectricityService {
    List<ElectricityDAO> getAllElectricityEntries();
    ElectricityDAO getElectricityById(int electricityId);
    void addElectricityEntry(ElectricityDAO electricity);
    void updateElectricityEntry(ElectricityDAO electricity);
    void deleteElectricityEntry(int electricityId);
}
