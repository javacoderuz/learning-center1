package uz.pdp.teacher.entity;

import lombok.*;

@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Teacher {
    private Integer id;
    private String fullName;
    private String subject;
    private Integer experience;
    private String photo;
    private String cv;
}
