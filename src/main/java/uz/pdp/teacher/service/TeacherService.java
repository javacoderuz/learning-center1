package uz.pdp.teacher.service;

import org.springframework.stereotype.Service;
import uz.pdp.teacher.dao.TeacherDao;
import uz.pdp.teacher.entity.Teacher;

import java.util.List;

@Service
public class TeacherService {

    private final TeacherDao teacherDao;

    public TeacherService(TeacherDao teacherDao) {
        this.teacherDao = teacherDao;
    }

    public List<Teacher> findAll() {
        return teacherDao.findAll();
    }
}