package uz.pdp.student;

public class StudentNotFoundException extends RuntimeException {

    public StudentNotFoundException(Integer id) {
        super("student not found by thid id " + id );
    }
}