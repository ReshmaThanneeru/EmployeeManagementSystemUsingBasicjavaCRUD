package org.model;

import lombok.*;
@Data
@ToString
@EqualsAndHashCode
@AllArgsConstructor
@NoArgsConstructor
public class Employee {
    private int empId;
    private String empName;
    private String empDesignation;
    private double empSalary;
    private String compName;
}
