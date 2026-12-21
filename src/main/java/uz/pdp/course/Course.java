package uz.pdp.course;

import jakarta.validation.constraints.NotBlank;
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
    @NotBlank(message = "Bo'sh bo'lishi mumkun emas")
    private Double price;
    @NotBlank(message = "Bo'sh bo'lishi mumkun emas")
    private Integer durationMonths;
    private String image;
}
