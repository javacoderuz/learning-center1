package uz.pdp.teacher.dao;

import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;
import uz.pdp.teacher.entity.Teacher;

import java.util.List;

@Repository
public class TeacherDao {

    private final JdbcTemplate jdbcTemplate;

    public TeacherDao(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public List<Teacher> findAll() {
        return jdbcTemplate.query(
                "select * from teachers",
                new BeanPropertyRowMapper<>(Teacher.class)
        );
    }
}