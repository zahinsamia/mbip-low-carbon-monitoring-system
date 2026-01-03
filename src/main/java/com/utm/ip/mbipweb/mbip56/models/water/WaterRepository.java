package com.utm.ip.mbipweb.mbip56.models.water;

import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface WaterRepository {
    List<WaterDAO> getAllWaters();
    WaterDAO addWater(final WaterDAO water);
    WaterDAO getWaterById(int id);
    WaterDAO updateWater(final WaterDAO water);
    boolean deleteWater(int id);
}
