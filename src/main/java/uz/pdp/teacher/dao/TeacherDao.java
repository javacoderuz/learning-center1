package uz.pdp.teacher.dao;

import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;
import uz.pdp.teacher.entity.Teacher;

import java.util.List;

@Repository
public class TeacherDao {

    private final JdbcTemplate jdbcTemplate;
    private final RowMapper<Teacher> rowMapper = new BeanPropertyRowMapper<>(Teacher.class);

    public TeacherDao(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public List<Teacher> findAll() {
        var sql = "select * from teachers order by id desc";
        return jdbcTemplate.query(sql, rowMapper);
    }

    public Teacher findById(Integer id) {
        var sql = "select * from teachers where id = ?";
        List<Teacher> teachers = jdbcTemplate.query(sql, rowMapper, id);
        return teachers.isEmpty() ? null : teachers.get(0);
    }

    public void save(Teacher t) {
        var sql = "insert into teachers (fullname, subject, experience, photo, cv) values (?,?,?,?,?)";
        jdbcTemplate.update(sql, t.getFullName(), t.getSubject(), t.getExperience(), t.getPhoto(), t.getCv());
    }

    public void delete(Integer id) {
        jdbcTemplate.update("delete from teachers where id = ?", id);
    }
}