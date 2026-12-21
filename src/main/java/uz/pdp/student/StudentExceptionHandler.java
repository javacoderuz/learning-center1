package uz.pdp.student;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@ControllerAdvice(basePackages = "uz.pdp.student")
public class StudentExceptionHandler {

    @ExceptionHandler(StudentNotFoundException.class)
    public String handle(StudentNotFoundException e,
                         HttpServletRequest request,
                         Model model) {

        model.addAttribute("message", e.getMessage());
        model.addAttribute("path", request.getRequestURI());

        return "student/not-found";
    }
}

