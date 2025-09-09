package org.service;

import org.model.Employee;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Scanner;

public class EmpService {

    public static List<Employee> empDataValues(int noOfEmp, Scanner scanner) {
        int count = 0;
        Employee empData=null;
        List empListData=new ArrayList<>();
        while (count < noOfEmp) {
            System.out.println("Details of employee:::");
            System.out.print("Enter the empId :::  ");
            int empId = scanner.nextInt();
            System.out.print("Enter the empName :::  ");
            String empName = scanner.next();
            System.out.print("Enter the empDesignation :::  ");
            String empDesignation = scanner.next();
            System.out.print("Enter the empSalary :::  ");
            double empSalary = scanner.nextDouble();
            System.out.print("Enter the empCompanyName :::   ");
            String empCompName = scanner.next();

            //Construct the employee object
            empData = new Employee(empId, empName, empDesignation, empSalary, empCompName);
            //create the List object
            empListData.add(empData);
            count++;
        }
        return empListData;
    }

    public static void updateEmpdata(Scanner scanner,List<Employee> empData){
        System.out.println("Update the Employee data based on the Id");
        System.out.print("Enter the Employee Id: ");
        int updateId = scanner.nextInt();

        boolean found = false;
        Employee updatedEmployee = null;

        Iterator<Employee> iterator = empData.iterator();
        while (iterator.hasNext()) {
            Employee emp = iterator.next();
            if (emp.getEmpId() == updateId) {
                found = true;
                System.out.println("Update the empDesignation and salary only");
                System.out.print("Enter the updated designation: ");
                String designation = scanner.next();
                System.out.print("Enter the updated salary: ");
                double salary = scanner.nextDouble();
                iterator.remove();
                updatedEmployee = new Employee(emp.getEmpId(), emp.getEmpName(), designation, salary, emp.getCompName());
                break;
            }
        }

        if (found) {
            empData.add(updatedEmployee);
            System.out.println("Details updated successfully.");
        } else {
            System.out.println("Employee ID not found.");
        }
    }

    public static void deleteData(Scanner scanner,List<Employee> empData){
        System.out.println("Remove the Employee entry data based on the Id");
        System.out.print("Enter the Employee Id: ");
        int deleteId = scanner.nextInt();
        boolean foundDelete = false;
        Iterator<Employee> iteratorDelete = empData.iterator();
        while (iteratorDelete.hasNext()) {
            Employee emp = iteratorDelete.next();
            if (emp.getEmpId() == deleteId) {
                foundDelete = true;
                iteratorDelete.remove();
                break;
            }
        }
        if (foundDelete) {
            System.out.println("Details are deleted successfully.");
        } else {
            System.out.println("Employee ID not found.");
        }
    }
}
