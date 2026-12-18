package uz.pdp.group;

import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

public class GroupDAO {
    private final JdbcTemplate jdbcTemplate;

    public GroupDAO(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;

    }
    public List<Group> findAll() {
        var sql = "select * from groups";
        BeanPropertyRowMapper<Group> mapper = BeanPropertyRowMapper.newInstance(Group.class);

        return jdbcTemplate.query(sql, mapper);

    }
}
