package uz.pdp.teacher.service;

import org.springframework.core.io.Resource;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import uz.pdp.teacher.dao.TeacherDao;
import uz.pdp.teacher.entity.Teacher;
import uz.pdp.teacher.exception.TeacherNotFoundException;

import java.io.IOException;
import java.util.List;

@Service
public class TeacherService {

    private final TeacherDao teacherDao;
    private final TeacherFileService fileService;

    public TeacherService(TeacherDao teacherDao, TeacherFileService fileService) {
        this.teacherDao = teacherDao;
        this.fileService = fileService;
    }

    public List<Teacher> findAll() {
        return teacherDao.findAll();
    }

    public Teacher findById(Integer id) {
        Teacher teacher = teacherDao.findById(id);
        if (teacher == null) {
            throw new TeacherNotFoundException(id);
        }
        return teacher;
    }

    public void save(Teacher teacher, MultipartFile file, MultipartFile cvFile) throws IOException {
        fileService.checkPhoto(file);
        fileService.checkCv(cvFile);
        teacher.setPhoto(fileService.save(file));
        teacher.setCv(fileService.save(cvFile));
        teacherDao.save(teacher);
    }

    public void delete(Integer id) {
        findById(id);
        teacherDao.delete(id);
    }

    public Resource loadFile(String name) {
        return fileService.load(name);
    }
}
