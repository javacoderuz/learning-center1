package uz.pdp.course;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class Course {
    private Integer id;
    @NotBlank(message = "Bo'sh bo'lishi mumkun emas")
    private String name;
    @NotBlank(message = "Bo'sh bo'lishi mumkun emas")
    private String level;
    @NotNull(message = "Bo'sh bo'lishi mumkin emas")
    @Positive(message = "Narx 0 dan katta bo'lishi kerak")
    private Double price;
    @NotNull(message = "Bo'sh bo'lishi mumkin emas")
    @Positive(message = "Davomiylik 0 dan katta bo'lishi kerak")
    private Integer durationMonths;
    private String image;
}
