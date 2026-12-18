package uz.pdp.payment;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@Controller
@RequestMapping("/payments")
public class PaymentController {

    private final PaymentService paymentService;

    public PaymentController(PaymentService paymentService) {
        this.paymentService = paymentService;
    }

    @GetMapping
    public String list(@RequestParam(value = "type", required = false) String type, Model model) {
        List<Payment> list = paymentService.findAll(type);
        double total = paymentService.getTotal(list);

        model.addAttribute("payments", list);
        model.addAttribute("total", total);
        model.addAttribute("selectedType", type == null ? "" : type.toUpperCase());
        return "payment/list";
    }

    @GetMapping("/{id}")
    public String view(@PathVariable Integer id, Model model) {
        model.addAttribute("payment", paymentService.findById(id));
        return "payment/view";
    }

    @GetMapping("/add")
    public String addForm(Model model) {
        model.addAttribute("payment", new Payment());
        return "payment/add";
    }

    @PostMapping("/add")
    public String add(
            @ModelAttribute Payment payment,
            @RequestParam(value = "receiptFile", required = false) MultipartFile receiptFile
    ) {
        paymentService.save(payment, receiptFile);
        return "redirect:/payments";
    }
}