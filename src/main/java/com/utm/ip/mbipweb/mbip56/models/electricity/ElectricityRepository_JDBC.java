package com.utm.ip.mbipweb.mbip56.models.electricity;
import com.utm.ip.mbipweb.mbip56.models.electricity.ElectricityDAO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;







@Repository
public class ElectricityRepository_JDBC implements ElectricityRepository {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    @Override
    public List<ElectricityDAO> findAll() {
        return jdbcTemplate.query(
                "SELECT * FROM electricity_consumption",
                (rs, rowNum) -> new ElectricityDAO(
                        rs.getInt("electricity_id"),
                        rs.getInt("user_id"),
                        rs.getTimestamp("date"),
                        rs.getDouble("electricity_consumption"),
                        rs.getString("month")
                )
        );
    }

    @Override
    public ElectricityDAO findById(int electricityId) {
        return jdbcTemplate.queryForObject(
                "SELECT * FROM electricity_consumption WHERE electricity_id = ?",
                new Object[]{electricityId},
                (rs, rowNum) -> new ElectricityDAO(
                        rs.getInt("electricity_id"),
                        rs.getInt("user_id"),
                        rs.getTimestamp("date"),
                        rs.getDouble("electricity_consumption"),
                        rs.getString("month")

                )
        );
    }

    @Override
    public void save(ElectricityDAO electricity) {
        jdbcTemplate.update(
                "INSERT INTO electricity_consumption (user_id, date, electricity_consumption, month) VALUES (?, ?, ?, ?)",
                electricity.getUserId(), electricity.getDate(), electricity.getElectricityConsumption(), electricity.getMonth()
        );
    }

    @Override
    public void update(ElectricityDAO electricity) {
        jdbcTemplate.update(
                "UPDATE electricity_consumption SET user_id = ?, date = ?, electricity_consumption = ?, month=? WHERE electricity_id = ?",
                electricity.getUserId(), electricity.getDate(), electricity.getElectricityConsumption(), electricity.getMonth(), electricity.getElectricityId()
        );
    }

    @Override
    public void deleteById(int electricityId) {
        jdbcTemplate.update("DELETE FROM electricity_consumption WHERE electricity_id = ?", electricityId);
    }
}
