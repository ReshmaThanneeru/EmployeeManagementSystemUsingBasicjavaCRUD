package student.model;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@ToString
@EqualsAndHashCode
public class Student1 {
    private int studId;
    private String studName;
    private String collName;
    private String departmentName;
    private double percentage;

}
