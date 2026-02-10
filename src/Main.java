import Package1.Admin;
import Package1.Student;

import java.util.ArrayList;
import java.util.Scanner;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Admin admin = new Admin("Admin");
        ArrayList<Student> studentList = new ArrayList<Student>();

        while(true){
            admin .showMenu();
            System.out.println("Enter your choice: ");
            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice){
                case 1:
                    System.out.println("Enter Student ID: ");
                    int id = scanner.nextInt();
                    scanner.nextLine();
                    System.out.println("Enter Student: ");
                    String name = scanner.next();
                    System.out.println("Enter Grades: ");
                    int grades = scanner.nextInt();
                    studentList.add(new Student(id, name, grades));
                    System.out.println("Student Added Sucessfully");
                    break;
                case 2:
                    if(studentList.isEmpty()){
                        System.out.println("No Student Found");
                    } else {
                        for(Student st: studentList)
                            st.display();
                    }
                    break;
                case 3:
                    System.out.println("Enter Student ID to Update: ");
                    int searchId = scanner.nextInt();
                    boolean found = false;
                    for(Student st: studentList){
                        if(st.getId() == searchId){
                            System.out.println("Enter New Grade: ");
                            int newGrades = scanner.nextInt();
                            st.setGrades(newGrades);
                            System.out.println("Grades Updated");
                            found = true;
                            break;
                        }
                    }
                    if(!found){
                        System.out.println("Student not found");
                    }
                    break;
                case 4:
                    System.out.println("Exit Successfull");
                    System.exit(0);
                    break;
                default:
                    System.out.println("Invalid Choice");
                    break;
            }
        }
    }
}