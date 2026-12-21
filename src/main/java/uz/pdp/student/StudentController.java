package uz.pdp.student;


import org.springframework.core.io.FileSystemResource;
import org.springframework.core.io.Resource;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.ModelAndView;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Controller
@RequestMapping("/students")
public class StudentController {
    private final StudentService service;

    public StudentController(StudentService service) {
        this.service = service;
    }



    @GetMapping
    public String list(@RequestParam(value = "active", required = false) Boolean active,
                       Model model) {

        List<Student> students = service.findAll();

        if (active != null) {
            students = students.stream()
                    .filter(s -> s.getActive().equals(active))
                    .toList();
        }

        model.addAttribute("students", students);
        return "student/list";
    }




    @GetMapping("/{id}")
    public ModelAndView view(@PathVariable Integer id) {

        Student student = service.findById(id);

        ModelAndView view = new ModelAndView("student/view");
        view.addObject("student", student);

        return view;
    }



    @GetMapping("/add")
    public String add(Model model) {
        model.addAttribute("student", new Student());
        return "student/add";
    }


    @PostMapping("/add")
    public String save(@ModelAttribute Student student,
                       @RequestParam("file") MultipartFile file) throws IOException {

        if (!file.isEmpty()) {
            String extension = "";

            String originalName = file.getOriginalFilename();

            if (originalName != null && originalName.contains(".")) {
                extension = originalName.substring(originalName.lastIndexOf("."));
            }

            String fileName = UUID.randomUUID() + extension;

            String path = System.getProperty("user.home")
                    + "/learning-center-uploads/student";

            File folder = new File(path);
            folder.mkdirs();

            file.transferTo(new File(folder, fileName));

            student.setPhoto(fileName);
        }

        service.save(student);

        return "redirect:/students";



    }


    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Integer id) {
        service.delete(id);
        return "redirect:/students";
    }


    @GetMapping("/image/{name:.+}")
    public ResponseEntity<Resource> image(@PathVariable String name) {

        String path = System.getProperty("user.home")
                + "/learning-center-uploads/student/" + name;

        Resource resource = new FileSystemResource(path);

        if (!resource.exists()) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(resource);
    }
}


