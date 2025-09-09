package org.controller;

import org.model.Employee;
import org.service.EmpService;

import java.util.List;
import java.util.Scanner;

public class EmpMaincontroller {
    public static void main(String[] args) {
        Scanner scanner=new Scanner(System.in);
        System.out.println("Enter the Emp details::");
        System.out.println("------------------------");
        System.out.println("Enter the how many employee do you want?");
        int noOfEmp= scanner.nextInt();
        List< Employee> empData=null;
        while(noOfEmp>=1){
            System.out.println("Enter which operation do you need ::");
            System.out.println("1.Create \t2.Read  \t3.Update  \t4.Delete  \t5.Exit");
            int option=scanner.nextInt();
            switch(option){
                case 1:
                    System.out.println("Creating the Employee data");
                    empData= EmpService.empDataValues(noOfEmp,scanner);
                    System.out.println("Employee created succesfully");
                    break;
                case 2:
                    System.out.println("Read the whole data");
                    System.out.println(empData);
                    break;
                case 3:
                    System.out.println("Update the dataaa bassed on empid");
                    EmpService.updateEmpdata(scanner,empData);
                    break;
                case 4:
                    System.out.println("Delete the data based on empid");
                    EmpService.deleteData(scanner,empData);
                    break;
                case 5:
                    System.exit(0);
                default:
                    System.out.println("Choose the correct option and try again");

            }
        }
    }

}
