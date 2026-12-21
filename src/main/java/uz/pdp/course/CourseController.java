package uz.pdp.course;

import jakarta.validation.Valid;
import org.springframework.core.io.FileSystemResource;
import org.springframework.core.io.Resource;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;


@Controller
@RequestMapping("/courses")
public class CourseController {
    private static final String[] COLORS =
            {"#c0392b", "#2e6da4", "#1f8f9c", "#4e8a2e", "#8e44ad", "#d68910"};

    private final CourseService courseService;

    public CourseController(CourseService courseService) {
        this.courseService = courseService;
    }

    @GetMapping
    public String list(@RequestParam(name = "search", required = false) String search,
                       @RequestParam(name = "maxPrice", required = false) Double maxPrice,
                       Model model) {
        model.addAttribute("view", "list");
        model.addAttribute("courses", courseService.findAll(search, maxPrice));
        model.addAttribute("search", search);
        model.addAttribute("maxPrice", maxPrice);
        return "course/list";
    }

    @GetMapping("/{id}")
    public String detail(@PathVariable("id") Integer id, Model model) {
        model.addAttribute("view", "detail");
        model.addAttribute("course", courseService.findById(id));
        return "course/list";
    }

    @GetMapping("/add")
    public String addForm(Model model) {
        model.addAttribute("view", "add");
        model.addAttribute("course", new Course());
        model.addAttribute("levels", List.of("BEGINNER", "INTERMEDIATE", "ADVANCED"));
        return "course/list";
    }

    @PostMapping("/add")
    public String add(@Valid @ModelAttribute("course") Course course, BindingResult error,
                      @RequestParam(name = "file", required = false) MultipartFile file,
                      Model model) throws IOException {
        if (error.hasErrors()) {
            model.addAttribute("view", "add");
            model.addAttribute("levels", List.of("BEGINNER", "INTERMEDIATE", "ADVANCED"));
            return "course/list";
        }
        courseService.save(course, file);
        return "redirect:/courses";
    }

    @PostMapping("/{id}/delete")
    public String delete(@PathVariable("id") Integer id) {
        courseService.delete(id);
        return "redirect:/courses";
    }

    @GetMapping(value = "/cover/{id}", produces = "image/svg+xml")
    @ResponseBody
    public String cover(@PathVariable("id") Integer id) {
        Course c = courseService.findById(id);
        String color = COLORS[(id - 1) % COLORS.length];
        String name = c.getName()
                .replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;");
        return """
            <svg xmlns="http://www.w3.org/2000/svg" viewBox="0 0 176 104" width="88" height="52">
              <rect width="176" height="104" fill="%s"/>
              <polygon points="0,104 50,50 90,84 130,40 176,90 176,104" fill="#fff" fill-opacity=".25"/>
              <text x="8" y="16" font-size="10" font-family="Arial" font-weight="bold" fill="#fff">%s</text>
            </svg>
            """.formatted(color, name);
    }

    @GetMapping("/image/{fileName:.+}")
    @ResponseBody
    public ResponseEntity<Resource> image(@PathVariable("fileName") String fileName) throws IOException {
        Path path = courseService.getImagePath(fileName);
        if (!Files.exists(path)) {
            return ResponseEntity.notFound().build();
        }
        String type = Files.probeContentType(path);
        return ResponseEntity.ok()
                .contentType(MediaType.parseMediaType(type != null ? type : "image/png"))
                .body(new FileSystemResource(path));
    }

}
