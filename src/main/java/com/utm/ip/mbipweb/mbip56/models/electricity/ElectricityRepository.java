package com.utm.ip.mbipweb.mbip56.models.electricity;
import org.springframework.stereotype.Repository;
import com.utm.ip.mbipweb.mbip56.models.electricity.ElectricityDAO;
import java.util.List;

public interface ElectricityRepository {
    List<ElectricityDAO> findAll();
    ElectricityDAO findById(int electricityId);
    void save(ElectricityDAO electricity);
    void update(ElectricityDAO electricity);
    void deleteById(int electricityId);
}
