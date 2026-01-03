package com.utm.ip.mbipweb.mbip56.services.water;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;

import com.utm.ip.mbipweb.mbip56.models.water.Water;
import com.utm.ip.mbipweb.mbip56.models.water.WaterDAO;
import com.utm.ip.mbipweb.mbip56.models.water.WaterRepository;

public class WaterService_Database implements WaterService {
    @Autowired
    WaterRepository repo;

    public List<Water> getAllWaters() {
        List<WaterDAO> daos = repo.getAllWaters();
        List<Water> waters = new ArrayList<>();
        for (WaterDAO dao : daos) {
            waters.add(new Water(dao));
        }
        return waters;
    }

    public Water addWater(final Water water) {
        WaterDAO waterDAO = new WaterDAO();
        // Set properties of waterDAO based on Water model
        repo.addWater(waterDAO);
        return water;
    }

    public Water getWaterById(String id) {
        return null;
    }

    public Water updateWater(final Water water) {
        return water;
    }

    public boolean deleteWater(String id) {
        return false;
    }
}
