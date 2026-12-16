package uz.pdp.payment;

import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice(basePackages = "uz.pdp.payment")
public class PaymentExceptionHandler {

    @ExceptionHandler(PaymentNotFoundException.class)
    public String handleNotFound(PaymentNotFoundException ex, Model model) {
        model.addAttribute("errorMessage", ex.getMessage());
        return "payment/not-found";
    }


}