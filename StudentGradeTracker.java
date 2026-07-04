import java.util.ArrayList;
import java.util.Scanner;

class Student {
    String name;
    int marks;

    Student(String name, int marks) {
        this.name = name;
        this.marks = marks;
    }

    String getGrade() {
        if (marks >= 90)
            return "A+";
        else if (marks >= 80)
            return "A";
        else if (marks >= 70)
            return "B";
        else if (marks >= 60)
            return "C";
        else if (marks >= 50)
            return "D";
        else
            return "F";
    }
}

public class StudentGradeTracker {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ArrayList<Student> students = new ArrayList<>();

        while (true) {

            System.out.println("\n===== STUDENT GRADE TRACKER =====");
            System.out.println("1. Add Student");
            System.out.println("2. View Report");
            System.out.println("3. Exit");
            System.out.print("Enter Choice: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:

                    System.out.print("Enter Student Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Marks: ");
                    int marks = sc.nextInt();

                    students.add(new Student(name, marks));

                    System.out.println("Student Added Successfully!");
                    break;

                case 2:

                    if (students.isEmpty()) {
                        System.out.println("No Student Records Found!");
                        break;
                    }

                    int total = 0;
                    int highest = students.get(0).marks;
                    int lowest = students.get(0).marks;

                    System.out.println("\n------------------------------------------");
                    System.out.printf("%-15s %-10s %-10s\n", "Name", "Marks", "Grade");
                    System.out.println("------------------------------------------");

                    for (Student s : students) {

                        System.out.printf("%-15s %-10d %-10s\n",
                                s.name, s.marks, s.getGrade());

                        total += s.marks;

                        if (s.marks > highest)
                            highest = s.marks;

                        if (s.marks < lowest)
                            lowest = s.marks;
                    }

                    double average = (double) total / students.size();

                    System.out.println("------------------------------------------");
                    System.out.println("Total Students : " + students.size());
                    System.out.println("Average Marks  : " + average);
                    System.out.println("Highest Marks  : " + highest);
                    System.out.println("Lowest Marks   : " + lowest);

                    break;

                case 3:

                    System.out.println("Thank You!");
                    sc.close();
                    System.exit(0);

                default:
                    System.out.println("Invalid Choice!");

            }

        }

    }
}