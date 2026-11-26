
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.Scanner;

public class Main {

    static ArrayList<Student> students = new ArrayList<>();
    static ArrayList<String> studentNames = new ArrayList<>();
    static ArrayList<Integer> studentMarks = new ArrayList<>();

    static LinkedList<String> attendance = new LinkedList<>();

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        int choice;

        do {
            System.out.println("\n====================================");
            System.out.println("       STUDENT MANAGEMENT SYSTEM");
            System.out.println("====================================");

            System.out.println("1. Add Student");
            System.out.println("2. Display All Students");
            System.out.println("3. Search Student");
            System.out.println("4. Update Student Marks");
            System.out.println("5. Remove Student");
            System.out.println("6. Add Student Attendance");
            System.out.println("7. Display Attendance");
            System.out.println("8. Remove Attendance");
            System.out.println("9. Display Student Statistics");
            System.out.println("10. Sort Student Names");
            System.out.println("11. Exit");

            System.out.print("\nEnter Your Choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    addStudent();
                    break;

                case 2:
                    displayStudents();
                    break;

                case 3:
                    searchStudent();
                    break;

                case 4:
                    updateMarks();
                    break;

                case 5:
                    removeStudent();
                    break;

                case 6:
                    addAttendance();
                    break;

                case 7:
                    displayAttendance();
                    break;

                case 8:
                    removeAttendance();
                    break;

                case 9:
                    displayStatistics();
                    break;

                case 10:
                    sortNames();
                    break;

                case 11:
                    System.out.println("Thank You!");
                    break;

                default:
                    System.out.println("Invalid Choice!");
            }

        } while (choice != 11);

        sc.close();
    }

    static void addStudent() {

        System.out.print("Enter Student ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Student Name: ");
        String name = sc.nextLine();

        if (studentNames.contains(name)) {
            System.out.println("Student Already Exists!");
            return;
        }

        System.out.print("Enter Student Marks: ");
        int marks = sc.nextInt();

        if (marks < 0 || marks > 100) {
            System.out.println("Marks must be between 0 and 100!");
            return;
        }

        students.add(new Student(id, name, marks));
        studentNames.add(name);
        studentMarks.add(marks);

        System.out.println("Student Added Successfully!");
    }

    static void displayStudents() {

        if (studentNames.isEmpty()) {
            System.out.println("No Student Records Found!");
            return;
        }

        System.out.println("\n--------- STUDENT RECORDS ---------");

        System.out.printf("%-12s %-20s %-10s%n",
                "Student ID", "Student Name", "Marks");

        for (int i = 0; i < studentNames.size(); i++) {

            System.out.printf("%-12d %-20s %-10d%n",
                    students.get(i).getStudentId(),
                    studentNames.get(i),
                    studentMarks.get(i));
        }

        System.out.println("Total Students: " + studentNames.size());
    }

    static void searchStudent() {

        System.out.print("Enter Student Name: ");
        String name = sc.nextLine();

        int index = studentNames.indexOf(name);

        if (studentNames.contains(name)) {

            System.out.println("\nStudent Found!");
            System.out.println("Name: " + studentNames.get(index));
            System.out.println("Marks: " + studentMarks.get(index));

        } else {
            System.out.println("Student Not Found!");
        }
    }

    static void updateMarks() {

        System.out.print("Enter Student Name: ");
        String name = sc.nextLine();

        int index = studentNames.indexOf(name);

        if (index != -1) {

            System.out.print("Enter New Marks: ");
            int marks = sc.nextInt();
            sc.nextLine();

            if (marks < 0 || marks > 100) {
                System.out.println("Invalid Marks!");
                return;
            }

            studentMarks.set(index, marks);
            students.get(index).setMarks(marks);

            System.out.println("Student Marks Updated Successfully!");

        } else {
            System.out.println("Student Not Found!");
        }
    }

    static void removeStudent() {

        System.out.print("Enter Student Name: ");
        String name = sc.nextLine();

        int index = studentNames.indexOf(name);

        if (index != -1) {

            studentNames.remove(index);
            studentMarks.remove(index);
            students.remove(index);

            attendance.remove(name);

            System.out.println("Student Removed Successfully!");

        } else {
            System.out.println("Student Not Found!");
        }
    }

    static void addAttendance() {

        System.out.print("Enter Student Name: ");
        String name = sc.nextLine();

        if (!studentNames.contains(name)) {
            System.out.println("Student Does Not Exist!");
            return;
        }

        if (attendance.contains(name)) {
            System.out.println("Attendance Already Added!");
            return;
        }

        System.out.println("1. Add at Beginning");
        System.out.println("2. Add at End");

        System.out.print("Enter Choice: ");
        int choice = sc.nextInt();
        sc.nextLine();

        if (choice == 1) {

            attendance.addFirst(name);
            System.out.println("Attendance Added at Beginning!");

        } else if (choice == 2) {

            attendance.addLast(name);
            System.out.println("Attendance Added at End!");

        } else {
            System.out.println("Invalid Choice!");
        }
    }

    static void displayAttendance() {
        if (attendance.isEmpty()) {
            System.out.println("No Attendance Records Found!");
            return;
        }
        System.out.println("\n--------- ATTENDANCE LIST ---------");
        for (String name : attendance) {
            System.out.println(name);
        }
        System.out.println("Total Present Students: " + attendance.size());
    }
    static void removeAttendance() {
        System.out.print("Enter Student Name: ");
        String name = sc.nextLine();
        if (attendance.contains(name)) {
            attendance.remove(name);
            System.out.println("Attendance Removed Successfully!");
        } else {
            System.out.println("Student Not Found in Attendance!");
        }
    }
    static void displayStatistics() {
        if (studentMarks.isEmpty()) {
            System.out.println("No Student Records Available!");
            return;
        }
        int highest = Collections.max(studentMarks);
        int lowest = Collections.min(studentMarks);
        int total = 0;
        int above75 = 0;
        for (int marks : studentMarks) {
            total += marks;
            if (marks > 75) {
                above75++;
            }
        }
        double average = (double) total / studentMarks.size();
        System.out.println("\n--------- STUDENT STATISTICS ---------");
        System.out.println("Total Students: " + studentMarks.size());
        System.out.println("Highest Marks: " + highest);
        System.out.println("Lowest Marks: " + lowest);
        System.out.printf("Average Marks: %.2f%n", average);
        System.out.println("Students Above 75: " + above75);
    }
    static void sortNames() {
        if (studentNames.isEmpty()) {
            System.out.println("No Student Names Available!");
            return;
        }
        ArrayList<String> sortedNames = new ArrayList<>(studentNames);
        Collections.sort(sortedNames);
        System.out.println("\nAlphabetical Order:");
        System.out.println(sortedNames);
        Collections.reverse(sortedNames);
        System.out.println("\nReverse Order:");
        System.out.println(sortedNames);
    }
}
