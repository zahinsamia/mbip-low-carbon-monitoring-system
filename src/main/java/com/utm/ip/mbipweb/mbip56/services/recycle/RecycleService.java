package com.utm.ip.mbipweb.mbip56.services.recycle;

import com.utm.ip.mbipweb.mbip56.models.recycle.RecycleDAO;
import java.util.List;

public interface RecycleService {
    List<RecycleDAO> getAllRecyclingEntries();
    RecycleDAO getRecyclingById(int recyclingId);
    void addRecyclingEntry(RecycleDAO recycling);
    void updateRecyclingEntry(RecycleDAO recycling);
    void deleteRecyclingEntry(int recyclingId);
}
