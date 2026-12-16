package uz.pdp.payment;

import lombok.*;
import org.springframework.cglib.core.Local;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;

@AllArgsConstructor
@Getter
@Setter
@ToString

public class Payment {
    private Integer id;
    private String studentName;
    private double amount;
    private String type;
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate date;
    private String receipt;

    public Payment(){
    }

}
