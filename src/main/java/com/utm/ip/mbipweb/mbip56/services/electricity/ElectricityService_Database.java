package com.utm.ip.mbipweb.mbip56.services.electricity;

import com.utm.ip.mbipweb.mbip56.models.electricity.ElectricityDAO;
import com.utm.ip.mbipweb.mbip56.models.electricity.ElectricityRepository;
import org.springframework.beans.factory.annotation.Autowired;
// import org.springframework.stereotype.Service;
import java.util.ArrayList;

import java.util.List;


public class ElectricityService_Database implements ElectricityService {

    @Autowired
    private ElectricityRepository electricityRepository;

    @Override
    public List<ElectricityDAO> getAllElectricityEntries() {
        return electricityRepository.findAll();
    }

    @Override
    public ElectricityDAO getElectricityById(int electricityId) {
        return electricityRepository.findById(electricityId);
    }

    @Override
    public void addElectricityEntry(ElectricityDAO electricity) {
        electricityRepository.save(electricity);
    }

    @Override
    public void updateElectricityEntry(ElectricityDAO electricity) {
        electricityRepository.update(electricity);
    }

    @Override
    public void deleteElectricityEntry(int electricityId) {
        electricityRepository.deleteById(electricityId);
    }
}
