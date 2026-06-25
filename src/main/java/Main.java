import Database.DBManager;
import Student.ManageStudent;
import Student.Student;

import java.util.Scanner;

public class Main {
    static void main() {
        boolean isRunning = true;
        Scanner sc = new Scanner(System.in);
        DBManager.initDB();
        while (isRunning){
            System.out.println("1. Add student");
            System.out.println("2. Mark attendance");
            System.out.println("3. Count how many students are present");
            System.out.println("4. Display all students with attendance status");
            System.out.println("5. Exit");
            System.out.print("Choice: ");
            int userChoice = Integer.parseInt(sc.nextLine());
            switch (userChoice){
                case 1:
                    System.out.println("Please enter the student details: ");
                    System.out.print("Name: ");
                    String name = sc.nextLine();
                    System.out.print("Age: ");
                    int age = Integer.parseInt(sc.nextLine());
                    System.out.print("Grade: ");
                    String grade = sc.nextLine();
                    Student newStudent = new Student(name, age, grade);
                    ManageStudent.createStudent(newStudent);
                    break;
                case 2:
                    String present;
                    ManageStudent.getAllStudents();
                    for(String std: ManageStudent.students){
                        System.out.printf("Is %s present? yes/no: ", std);
                         present = sc.nextLine();
                        ManageStudent.markPresent(std, present.equals("yes"));
                    }
                    ManageStudent.students.clear();
                    break;
                case 3:
                    System.out.printf("There are currently %d students present\n", ManageStudent.countPresentStudents());
                    break;
                case 4:
                    ManageStudent.displayAllStudentsWithAttendanceStatus();
                    break;
                case 5:
                    isRunning = false;
                    System.out.println("Bye");
                    break;
                default:
                    System.out.println("Please enter a valid option");
            }
        }
    }
}
