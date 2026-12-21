package uz.pdp.student;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {
    private final StudentDao studentDao;

    public StudentService(StudentDao studentDao) {
        this.studentDao = studentDao;
    }

    public List<Student> findAll() {
        return studentDao.findAll();
    }

    public Student findById(Integer id) {
        Student student = studentDao.findById(id);
        if (student == null) {
            throw new StudentNotFoundException("Student not found by id '" + id + "'");
        }
        return student;
    }

    public void save(Student student) {
        studentDao.save(student);
    }

    public void delete(Integer id) {
        findById(id);
        studentDao.delete(id);
    }

    public List<Student> findActiveStudents() {
        return findAll().stream()
                .filter(s -> Boolean.TRUE.equals(s.getActive()))
                .toList();
    }

    public List<Student> findNotActiveStudents() {
        return findAll().stream()
                .filter(s -> !Boolean.TRUE.equals(s.getActive()))
                .toList();
    }
}
