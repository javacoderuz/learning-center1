package uz.pdp.group.exception;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice(basePackages = "uz.pdp.group")
public class GroupExceptionHandler {

    @ExceptionHandler(GroupNotFoundException.class)
    public String notFound(GroupNotFoundException e, HttpServletRequest request, Model model) {
        model.addAttribute("message", e.getMessage());
        model.addAttribute("path", request.getRequestURI());
        return "group/not-found";
    }

    @ExceptionHandler(GroupIsFullException.class)
    public String full(GroupIsFullException e, HttpServletRequest request, Model model) {
        model.addAttribute("message", e.getMessage());
        model.addAttribute("path", request.getRequestURI());
        return "group/full";
    }
}