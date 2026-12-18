package uz.pdp.student;

import java.util.ArrayList;
import java.util.List;

public class StudentService {
    static List<Student> studentList = new ArrayList<>();
    static Student student = new Student();
    static List<Student> activeStudents = new ArrayList<>();
    static List<Student> notActiveStudents = new ArrayList<>();
    private final StudentDao studentDao;

    public StudentService(StudentDao studentDao) {
        this.studentDao = studentDao;
    }

    public List<Student> findAll() {
        return studentDao.findAll();
    }

    private String add(Student student) {
        studentList.add(student);
        return "Student qo'shildi";

    }

    private String delete(int enteredId) {
        Student student = new Student();
        if (student.getId() == enteredId) {
            studentList.remove(student);
        } else {
            System.out.println("Bunday id mavjud emas");
        }

        return "O'chirildi";

    }

    private Boolean activeStudents(Student activeStudent) {
        if (activeStudent.getActive() == null || activeStudent.getActive().toString().equals("false")) {


        }
        return false;
    }

    public Student findById(Integer id) {
       Student student = studentDao.findById(id);
       if(student == null){
           System.out.println("not found");
       }
       return student;
    }

    public String save(Student student) {
        if (student.getId() == null &&
                student.getActive() == null &&
                student.getAge() == null &&
                student.getFullName() == null &&
                student.getPhoto() == null){
            System.out.println("oxirgcha toldiring");
        } else {
            studentList.add(student);
        }

   return "yoq" ;
    }




    public List<Student> findActiveStudents(){
        for (Student student1 : studentList) {
            if (Boolean.TRUE.equals(student.getActive())) {
                activeStudents.add(student);
            }
        }
        return activeStudents;
    }

    public List<Student> findNotActiveStudents() {
        notActiveStudents.clear();

        for (Student student1 : studentList) {
            if (Boolean.FALSE.equals(student.getActive())) {
                notActiveStudents.add(student);
            }
        }

        return notActiveStudents;
    }
}
