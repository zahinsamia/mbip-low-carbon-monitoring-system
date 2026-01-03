package com.utm.ip.mbipweb.mbip56.services.water;
import com.utm.ip.mbipweb.mbip56.models.water.Water;
import java.util.List;

public interface WaterService {
    List<Water> getAllWaters();
    Water addWater(final Water water);
    Water getWaterById(String id);
    Water updateWater(final Water water);
    boolean deleteWater(String id);
}

