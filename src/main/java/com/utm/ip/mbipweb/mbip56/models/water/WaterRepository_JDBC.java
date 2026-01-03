package com.utm.ip.mbipweb.mbip56.models.water;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
@Primary
public class WaterRepository_JDBC implements WaterRepository {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    @Override
    public List<WaterDAO> getAllWaters() {
        String sql = "SELECT * FROM Water";
        return jdbcTemplate.query(sql, new BeanPropertyRowMapper<>(WaterDAO.class));
    }

    @Override
    public WaterDAO addWater(final WaterDAO water) {
        String sql = "INSERT INTO Water (UserID, DateRecorded, WaterUsage) VALUES (?, ?, ?)";
        try {
            jdbcTemplate.update(sql, water.getUserID(), water.getDateRecorded(), water.getWaterUsage());
            return water;
        } catch (Exception e) {
            // Log the exception and handle it properly
            return null;
        }
    }

    @Override
    public WaterDAO getWaterById(int id) {
        String sql = "SELECT * FROM Water WHERE WaterID = ?";
        try {
            return jdbcTemplate.queryForObject(sql, new BeanPropertyRowMapper<>(WaterDAO.class), id);
        } catch (Exception e) {
            // Log the exception and handle it properly
            return null;
        }
    }

    @Override
    public WaterDAO updateWater(final WaterDAO water) {
        String sql = "UPDATE Water SET UserID = ?, DateRecorded = ?, WaterUsage = ? WHERE WaterID = ?";
        try {
            jdbcTemplate.update(sql, water.getUserID(), water.getDateRecorded(), water.getWaterUsage(), water.getWaterID());
            return water;
        } catch (Exception e) {
            // Log the exception and handle it properly
            return null;
        }
    }

    @Override
    public boolean deleteWater(int id) {
        String sql = "DELETE FROM Water WHERE WaterID = ?";
        try {
            return jdbcTemplate.update(sql, id) > 0;
        } catch (Exception e) {
            // Log the exception and handle it properly
            return false;
        }
    }
}
