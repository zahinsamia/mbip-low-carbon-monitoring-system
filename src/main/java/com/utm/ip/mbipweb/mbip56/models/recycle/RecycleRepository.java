package com.utm.ip.mbipweb.mbip56.models.recycle;
import org.springframework.stereotype.Repository;
import com.utm.ip.mbipweb.mbip56.models.recycle.RecycleDAO;
import java.util.List;

public interface RecycleRepository {
    List<RecycleDAO> findAll();
    RecycleDAO findById(int recycleId);
    void save(RecycleDAO recycle);
    void update(RecycleDAO recycle);
    void deleteById(int recycleId);
}
