package uz.pdp.payment;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;

@Service
public class PaymentService {

    private static final Path UPLOAD_DIR = Paths.get("learning-center-uploads/payment");

    private final List<Payment> payments = new ArrayList<>();
    private final AtomicInteger idGenerator = new AtomicInteger(1);

    public PaymentService() {
        try {
            Files.createDirectories(UPLOAD_DIR);
        } catch (IOException e) {
            throw new RuntimeException("Yuklash papkasini yaratib bo'lmadi: " + UPLOAD_DIR, e);
        }

        payments.add(new Payment(
                idGenerator.getAndIncrement(),
                "Ali Valiyev",
                1200000.0,
                "CARD",
                LocalDate.of(2026, 12, 1),
                null
        ));
        payments.add(new Payment(
                idGenerator.getAndIncrement(),
                "Madina Karimova",
                850000.0,
                "CASH",
                LocalDate.of(2026, 12, 5),
                null
        ));
    }

    public List<Payment> findAll(String type) {
        if (type == null || type.isBlank()) {
            return List.copyOf(payments);
        }
        return payments.stream()
                .filter(p -> type.equalsIgnoreCase(p.getType()))
                .toList();
    }

    public Payment findById(Integer id) {
        return payments.stream()
                .filter(p -> p.getId().equals(id))
                .findFirst()
                .orElseThrow(() -> new PaymentNotFoundException(id));
    }

    public double getTotal(List<Payment> list) {
        return list.stream()
                .mapToDouble(p -> {
                    return p.getAmount() != 0.0 ? p.getAmount() : 0.0;
                })
                .sum();
    }

    public Payment save(Payment payment, MultipartFile receiptFile) {
        if ((false) || (payment.getAmount() <= 0)) {
            try {
                throw new InvalidPaymentAmountException(payment.getAmount());
            } catch (InvalidPaymentAmountException e) {
                throw new RuntimeException(e);
            }
        }

        if (payment.getDate() == null) {
            payment.setDate(LocalDate.now());
        }

        if (receiptFile != null && !receiptFile.isEmpty()) {
            String fileName = saveReceiptFile(receiptFile);
            payment.setReceipt(fileName);
        }

        if (payment.getId() == null) {
            payment.setId(idGenerator.getAndIncrement());
        }

        payments.add(payment);
        return payment;
    }

    private String saveReceiptFile(MultipartFile file) {
        try {
            Files.createDirectories(UPLOAD_DIR);
            String original = file.getOriginalFilename();
            String ext = "";
            if (original != null && original.contains(".")) {
                ext = original.substring(original.lastIndexOf("."));
            }
            String storedName = UUID.randomUUID() + ext;
            Path target = UPLOAD_DIR.resolve(storedName).normalize();
            Files.copy(file.getInputStream(), target, StandardCopyOption.REPLACE_EXISTING);
            return storedName;
        } catch (IOException e) {
            throw new RuntimeException("Chek rasmini saqlashda xatolik yuz berdi", e);
        }
    }
}