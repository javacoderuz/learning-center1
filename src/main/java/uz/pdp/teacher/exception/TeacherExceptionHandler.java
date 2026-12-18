package uz.pdp.teacher.exception;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.servlet.ModelAndView;

@ControllerAdvice(basePackages = "uz.pdp.teacher")
public class TeacherExceptionHandler {

    @ExceptionHandler(TeacherNotFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public ModelAndView notFound(TeacherNotFoundException e, HttpServletRequest request) {
        ModelAndView mav = new ModelAndView("teacher/not-found");
        mav.addObject("message", e.getMessage());
        mav.addObject("path", request.getRequestURI());
        return mav;
    }

    @ExceptionHandler({InvalidFileTypeException.class, FileTooLargeException.class})
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ModelAndView fileError(RuntimeException e) {
        return new ModelAndView("teacher/file-error", "message", e.getMessage());
    }
}
