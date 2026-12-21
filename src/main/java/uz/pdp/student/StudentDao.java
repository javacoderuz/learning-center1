package uz.pdp.student;

import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class StudentDao {
    private final JdbcTemplate jdbcTemplate;
    private final RowMapper<Student> rowMapper = new BeanPropertyRowMapper<>(Student.class);


    public StudentDao(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public void delete(Integer id) {
        jdbcTemplate.update(
                "delete from students where id = ?", id
        );
    }

    public void save(Student student) {
        var sql = "insert into students (fullName , age , active , photo ) values (?, ?, ?, ?)";
        jdbcTemplate.update(sql, student.getFullName(), student.getAge(), student.getActive(), student.getPhoto());
    }

    public List<Student> findAll() {
        var sql = "select * from students order by id";
        return jdbcTemplate.query(sql, rowMapper);
    }

    public Student findById(Integer id) {
        var sql = "select * from students where id =?";
        List<Student> students = jdbcTemplate.query(sql, rowMapper, id);
        return students.isEmpty() ? null : students.get(0);
    }

}
