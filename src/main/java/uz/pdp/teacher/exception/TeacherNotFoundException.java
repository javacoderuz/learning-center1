package uz.pdp.teacher.exception;

public class TeacherNotFoundException extends RuntimeException {
    public TeacherNotFoundException(Integer id) {
        super("Teacher not found by given id = " + id);
    }
}