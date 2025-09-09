package student.service;

import student.model.Student1;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Scanner;

public class StudentService {
    public static List<Student1> studDataValues(int noOfStud, Scanner sc) {
        int count = 0;
        Student1 studentdata = null;
        List<Student1> student1List = new ArrayList<>();
        while (count < noOfStud) {
            System.out.println("Enter the student id:");
            int stId = sc.nextInt();
            System.out.println("Enter the Student name:");
            String stName = sc.next();
            System.out.println("Enter the College name:");
            String collName = sc.next();
            System.out.println("Enter the Department name:");
            String deptName = sc.next();
            System.out.println("Enter the percentage marks:");
            double percent = sc.nextDouble();
            studentdata = new Student1(stId, stName, collName, deptName, percent);
            student1List.add(studentdata);
            count++;

        }
        return student1List;
    }
    public static void studDataUpadate(Scanner sc,List<Student1> studentdata) {
        System.out.println("Update the student data based on id");
        System.out.println("Enter the emp id :");
        int updateId = sc.nextInt();
        boolean found = false;
        Student1 updateStudent = null;
        Iterator<Student1> iterator = studentdata.iterator();
        while (iterator.hasNext()) {
            Student1 stud = iterator.next();
            if (stud.getStudId() == updateId) {
                found = true;
                System.out.println("Update the percentage only");
                System.out.println("Enter the updated percentage");
                double percent = sc.nextDouble();
                iterator.remove();
                updateStudent = new Student1(stud.getStudId(), stud.getStudName(), stud.getCollName(), stud.getDepartmentName(), percent);
                break;

            }
        }

        if (found) {
            studentdata.add(updateStudent);
            System.out.println("Details updated successfully");
        } else {
            System.out.println("Student id not found");
        }
    }

        public static void studDataDelete(Scanner sc,List<Student1> studentdata){
            System.out.println("Delete the student data based on id");
            System.out.println("Enter the emp id :");
            int deleteId=sc.nextInt();
            boolean founddelete=false;
            Iterator<Student1> iteratorDelete=studentdata.iterator();
            while (iteratorDelete.hasNext()){
                Student1 stud=iteratorDelete.next();
                if(stud.getStudId()==deleteId){
                    founddelete=true;
                    iteratorDelete.remove();
                    break;
                }
            }

            if(founddelete){
                                System.out.println("Details deleted successfully");
            }else {
                System.out.println("Student id not found");
            }



        }
}

