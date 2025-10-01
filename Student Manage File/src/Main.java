//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import java.util.*;
import model.Student;
import service.StudentService;
import service.QueryService;
import service.PaginationService;
import repository.DataStore;
public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        StudentService studentService = new StudentService();
        QueryService queryService = new QueryService();
        PaginationService paginationService = new PaginationService();

        int choice;
        do {
            System.out.println("\n===== Student Management System =====");
            System.out.println("1. Add Student");
            System.out.println("2. View All Students");
            System.out.println("3. Find Students by Pincode");
            System.out.println("4. Find Students by City");
            System.out.println("5. Find Students by Class");
            System.out.println("6. Get Passed Students");
            System.out.println("7. Get Failed Students");
            System.out.println("8. Delete Student");
            System.out.println("9. Paginate Students");
            System.out.println("0. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1 -> {
                    System.out.print("Enter ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter Class ID: ");
                    int classId = sc.nextInt();
                    System.out.print("Enter Marks: ");
                    int marks = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter Gender (M/F): ");
                    String gender = sc.nextLine();
                    System.out.print("Enter Age: ");
                    int age = sc.nextInt();

                    studentService.addStudent(new Student(id, name, classId, marks, gender, age));
                }
                case 2 -> {
                    System.out.println("--- All Students ---");
                    DataStore.students.forEach(System.out::println);
                }
                case 3 -> {
                    System.out.print("Enter Pincode: ");
                    sc.nextLine();
                    int pin = sc.nextInt();

                    queryService.findStudentsByPincode(String.valueOf(pin)).forEach(System.out::println);
                }
                case 4 -> {
                    System.out.print("Enter City: ");
                    sc.nextLine();
                    String city = sc.nextLine();
                    queryService.findStudentsByCity(city).forEach(System.out::println);
                }
                case 5 -> {
                    System.out.print("Enter Class Name: ");
                    sc.nextLine();
                    String className = sc.nextLine();
                    queryService.findStudentsByClass(className).forEach(System.out::println);
                }
                case 6 -> {
                    System.out.println("--- Passed Students ---");
                    queryService.getPassedStudents().forEach(System.out::println);
                }
                case 7 -> {
                    System.out.println("--- Failed Students ---");
                    queryService.getFailedStudents().forEach(System.out::println);
                }
                case 8 -> {
                    System.out.print("Enter Student ID to Delete: ");
                    int id = sc.nextInt();
                    studentService.deleteStudent(id);
                }
                case 9 -> {
                    System.out.print("Enter Page Size: ");
                    int size = sc.nextInt();
                    System.out.print("Enter Page Number: ");
                    int page = sc.nextInt();
                    System.out.print("Order by (name/marks): ");
                    sc.nextLine();
                    String order = sc.nextLine();
                    paginationService.getStudents(page, size, order).forEach(System.out::println);
                }
                case 0 -> System.out.println("Exiting...");
                default -> System.out.println("Invalid Choice!");
            }
        } while (choice != 0);

       sc.close();
        }
    }
