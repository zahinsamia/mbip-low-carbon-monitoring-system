package com.utm.ip.mbipweb.mbip56.models.recycle;
import com.utm.ip.mbipweb.mbip56.models.recycle.RecycleDAO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class RecycleRepository_JDBC implements RecycleRepository {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    @Override
    public List<RecycleDAO> findAll() {
        return jdbcTemplate.query(
                "SELECT * FROM recycling",
                (rs, rowNum) -> new RecycleDAO(
                        rs.getInt("recycle_id"),
                        rs.getInt("user_id"),
                        rs.getString("month"),
                        rs.getTimestamp("date"),
                        rs.getDouble("recycle_amount")
                )
        );
    }

    @Override
    public RecycleDAO findById(int recycleId) {
        return jdbcTemplate.queryForObject(
                "SELECT * FROM recycling WHERE recycle_id = ?",
                new Object[]{recycleId},
                (rs, rowNum) -> new RecycleDAO(
                        rs.getInt("recycle_id"),
                        rs.getInt("user_id"),
                        rs.getString("month"),
                        rs.getTimestamp("date"),
                        rs.getDouble("recycle_amount")
                )
        );
    }

    @Override
    public void save(RecycleDAO recycle) {
        jdbcTemplate.update(
                "INSERT INTO recycling (user_id, month, date, recycle_amount) VALUES (?, ?, ?, ?)",
                recycle.getUserId(), recycle.getMonth(), recycle.getDate(), recycle.getRecycleAmount()
        );
    }

    @Override
    public void update(RecycleDAO recycle) {
        jdbcTemplate.update(
                "UPDATE recycling SET user_id = ?, month = ?, date = ?, recycle_amount = ? WHERE recycle_id = ?",
                recycle.getUserId(), recycle.getMonth(), recycle.getDate(), recycle.getRecycleAmount(), recycle.getRecycleId()
        );
    }

    @Override
    public void deleteById(int recycleId) {
        jdbcTemplate.update("DELETE FROM recycling WHERE recycle_id = ?", recycleId);
    }
}
