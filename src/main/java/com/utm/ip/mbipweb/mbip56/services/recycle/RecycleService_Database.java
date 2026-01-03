package com.utm.ip.mbipweb.mbip56.services.recycle;

import com.utm.ip.mbipweb.mbip56.models.recycle.RecycleDAO;
import com.utm.ip.mbipweb.mbip56.models.recycle.RecycleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import java.util.List;

public class RecycleService_Database implements RecycleService {

    @Autowired
    private RecycleRepository recyclingRepository;

    @Override
    public List<RecycleDAO> getAllRecyclingEntries() {
        return recyclingRepository.findAll();
    }

    @Override
    public RecycleDAO getRecyclingById(int recyclingId) {
        return recyclingRepository.findById(recyclingId);
    }

    @Override
    public void addRecyclingEntry(RecycleDAO recycling) {
        recyclingRepository.save(recycling);
    }

    @Override
    public void updateRecyclingEntry(RecycleDAO recycling) {
        recyclingRepository.update(recycling);
    }

    @Override
    public void deleteRecyclingEntry(int recyclingId) {
        recyclingRepository.deleteById(recyclingId);
    }
}
