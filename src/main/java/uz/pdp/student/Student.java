package uz.pdp.student;


import lombok.*;
@Builder
@ToString
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter

public class Student {
    private Integer id;
    private String fullName;
    private Integer age;
    private Boolean active;
    private String photo;

}
