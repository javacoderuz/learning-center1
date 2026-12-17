package uz.pdp.course;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class Course {
    private Integer id;
    private String name;
    private String level;
    private Double price;
    private Integer durationMonths;
    private String image;

    public Course(String name) {
        this.name = name;
    }
}
