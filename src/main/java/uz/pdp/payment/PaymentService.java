package uz.pdp.payment;

import org.springframework.stereotype.Repository;
import org.springframework.web.multipart.MultipartFile;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

public class PaymentService {
private final List<Payment> payments= new ArrayList<>();
private final AtomicInteger id = new AtomicInteger();

public PaymentService(){
    payments.add(new Payment(id.getAndIncrement(),
            "Abbos", 1200000.0, "CARD",
            LocalDate.of(2026, 12, 1), null));

    payments.add(new Payment(id.getAndIncrement(),
            "Mirabror", 850000.0, "CASH",
            LocalDate.of(2026, 12, 5), null));
}

    public List<Payment> findAll(String type) {
        if (type == null || type.isBlank()) {
            return payments;
        }

        return payments.stream()
                .filter(p -> p.getType().equalsIgnoreCase(type))
                .toList();
    }
public Payment findById(Integer id){
    return payments.stream()
            .filter(payment -> payment.getId().equals(id))
            .findFirst()
            .orElseThrow(() -> new PaymentNotFoundException(id));
}

}



