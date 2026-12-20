package uz.pdp.teacher;

import jakarta.validation.Valid;
import org.springframework.core.io.Resource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.MediaTypeFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import uz.pdp.teacher.entity.Teacher;
import uz.pdp.teacher.service.TeacherService;

import java.io.IOException;

@Controller
@RequestMapping("/teachers")
public class TeacherController {

    private final TeacherService teacherService;

    public TeacherController(TeacherService teacherService) {
        this.teacherService = teacherService;
    }

    @GetMapping
    public String list(Model model) {
        model.addAttribute("teachers", teacherService.findAll());
        return "teacher/list";
    }

    @GetMapping("/{id}")
    public ModelAndView view(@PathVariable("id") Integer id) {
        return new ModelAndView("teacher/view", "teacher", teacherService.findById(id));
    }

    @GetMapping("/add")
    public String addPage(@ModelAttribute("teacher") Teacher teacher) {
        return "teacher/add";
    }

    @PostMapping("/add")
    public String add(@Valid @ModelAttribute("teacher") Teacher teacher,
                      BindingResult bindingResult,
                      @RequestParam("file") MultipartFile file,
                      @RequestParam(value = "cvFile", required = false) MultipartFile cvFile,
                      RedirectAttributes redirectAttributes) throws IOException {
        if (bindingResult.hasErrors()) {
            return "teacher/add";
        }
        teacherService.save(teacher, file, cvFile);
        redirectAttributes.addFlashAttribute("message", "teacher.saved");
        return "redirect:/teachers";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable("id") Integer id) {
        teacherService.delete(id);
        return "redirect:/teachers";
    }

    @GetMapping("/image/{name:.+}")
    public ResponseEntity<Resource> image(@PathVariable("name") String name) {
        Resource resource = teacherService.loadFile(name);
        if (!resource.exists()) {
            return ResponseEntity.notFound().build();
        }
        MediaType type = MediaTypeFactory.getMediaType(resource).orElse(MediaType.APPLICATION_OCTET_STREAM);
        return ResponseEntity.ok()
                .contentType(type)
                .body(resource);
    }

    @GetMapping("/cv/{name:.+}")
    public ResponseEntity<Resource> cv(@PathVariable("name") String name) {
        Resource resource = teacherService.loadFile(name);
        if (!resource.exists()) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok()
                .contentType(MediaType.APPLICATION_PDF)
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"" + name + "\"")
                .body(resource);
    }
}
