package student.controller;

import student.model.Student1;
import student.service.StudentService;
import java.util.Iterator;
import java.util.List;
import java.util.Scanner;

public class StudentMainController {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the Student details:");
        System.out.println("How many student details you want enter:");
        int noOfStud=sc.nextInt();
        List< Student1> studData=null;
        while(noOfStud>=1){
            System.out.println("Select the below operation you want");
            System.out.println("1.Create \t 2.Read  \t3.Update \t 4.Delete \t 5.Exit");
            int option=sc.nextInt();
            switch(option){
                case 1:
                    System.out.println("Creating the student data");
                    studData=StudentService.studDataValues(noOfStud,sc);
                    System.out.println("Student data Created SuccessFully");
                    break;
                case 2:
                    System.out.println("Reading the whole student data");
                    Iterator<Student1> iterator=studData.iterator();
                    while(iterator.hasNext()){
                        System.out.println(iterator.next());
                        //System.out.println(studData);
                    }
                    break;
                case 3:
                    System.out.println("Updating the student data based on id");
                    StudentService.studDataUpadate(sc,studData);
                    break;
                case 4:
                    System.out.println("Deleting the student data based on id");
                    StudentService.studDataDelete(sc,studData);
                    break;
                case 5:
                    System.exit(0);
                default:
                    System.out.println("Invalid option !please try again");

            }

        }

    }
}
