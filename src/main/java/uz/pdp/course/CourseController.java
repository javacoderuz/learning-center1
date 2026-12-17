package uz.pdp.course;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller
@RequestMapping("/courses")
public class CourseController {
    @GetMapping
    public String list(
            @RequestParam(name = "search", required = false) String search
            ) {
        Model model;


        if (search != null && !search.isBlank()) {


        }
        return "course/list";
    }

    @GetMapping("/{id}/delete")
    public String delete(@PathVariable Integer id) {

        return "redirect:/courses";
    }

}
