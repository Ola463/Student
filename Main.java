import java.util.Scanner;
import test.Student;

public class Main {
    static Scanner scan = new Scanner(System.in);

    static Student[] createStudents(){
        int n;
        do{
            System.out.print("Enter number of students: ");
            n = scan.nextInt();
            if (n <= 0){
                System.out.println("Please enter a positive integer.");
            }
        }while (n <= 0);

        Student[] students = new Student[n];


        for(int i = 0; i < n; i++){
            System.out.println("Student " + (i+1) + ": ");
            int id = readUniqueID(students,i);
            scan.nextLine();
            System.out.print("Name: ");
            String name = scan.nextLine();
            double math = readGrade("Math Grade: ");
            double science = readGrade("Science Grade: ");
            students[i] = new Student(id,name,math,science);
        }
        return students;
    }

    //filled is there so we don't go through the entire loop only the ones that hold a student
    static int readUniqueID(Student[] students, int filled){
        while(true){
            System.out.print("ID: ");
            int id = scan.nextInt();
            boolean used = false;
            for(int i = 0; i < filled; i++){
                if(students[i].getId() == id){
                    used = true;
                    break;
                }
            }
            if(used){
                System.out.println("ID already exists.");
            }else{
                return id;
            }
        }
    }

    static double readGrade(String prompt){
        double grade;
        do{
            System.out.print(prompt);
            grade = scan.nextDouble();
            if(grade < 0 || grade > 100){
                System.out.println("Invalid grade. Must be between 0 and 100.");
            }
        }while(grade < 0 || grade > 100);
        return grade;
    }

    static void printMenu(){
        System.out.println("-----STUDENT GRADE MANAGER-----");
        System.out.println("1. Display all");
        System.out.println("2. Search by ID");
        System.out.println("3. Update grades");
        System.out.println("4. Highest average");
        System.out.println("5. Display passed students");
        System.out.println("6. Pass/fail totals");
        System.out.println("7. Display sorted by average (optional)");
        System.out.println("0. Exit");
    }

    static void displayAll(Student[] students){
        System.out.println("Registered students: " + Student.getStudentCount());
        for (Student student : students) {
            student.displayInfo();
        }
    }

    static Student findById(Student[] students, int id){
        for (Student student : students) {
            if (student.getId() == id) {
                return student;
            }
        }
        return null;
    }

    static void searchById(Student[] students){
        System.out.print("Enter student ID: ");
        int id = scan.nextInt();
        Student s = findById(students,id);
        if(s == null){
            System.out.println("Student not found.");
        }else{
            s.displayInfo();
        }

    }

    static void updateGrades(Student[] students){
        System.out.print("Enter student ID: ");
        int id = scan.nextInt();
        Student s = findById(students, id);
        if(s == null){
            System.out.println("Student not found.");
        }else{
            double mathGrade = readGrade("New Math Grade: ");
            double scienceGrade = readGrade("New Science Grade: ");
            s.setMathGrade(mathGrade);
            s.setScienceGrade(scienceGrade);
            System.out.println("Updated grades.");
        }
    }

    static void showHighestAverage(Student[] students){
        Student best = students[0];
        for(int i = 1; i < students.length; i++){
            if (students[i].getAverage() > best.getAverage()){
                best = students[i];
            }
        }
        System.out.println("Highest average: ");
        best.displayInfo();
    }

    static void showPassed(Student[] students){
        boolean passed = false;

        System.out.println("Passed students: ");
        for (Student student : students) {
            if (student.getAverage() >= 60) {
                student.displayInfo();
                passed = true;
            }
        }
        if(!passed){
            System.out.println("No students passed.");
        }
    }

    static void showTotals(Student[] students){
        int passed = 0;
        int failed = 0;
        for (Student student : students) {
            if (student.getStatus().equals("Pass")) {
                passed++;
            } else failed++;
        }
        System.out.println("Total passed: " + passed);
        System.out.println("Total failed: " + failed);
    }

    static void showSorted(Student[] students){
        Student[] sorted = new Student[students.length];
        for(int i = 0; i < students.length; i++){
            sorted[i] = students[i];
        }

        for(int i = 0; i < sorted.length; i++){
            for(int j = 0; j < sorted.length - 1 - i; j++){
                if(sorted[j].getAverage() < sorted[j+1].getAverage()){
                    Student temp = sorted[j];
                    sorted[j] = sorted[j+1];
                    sorted[j+1] = temp;
                }
            }
        }

        System.out.println("Sorted students by average (highest to lowest): ");
        for (Student student : sorted) {
            student.displayInfo();
        }
    }


    static void main(String[] args) {
        Student[] students = createStudents();

        int choice;
        do{
            printMenu();
            System.out.print("Enter choice: ");
            choice = scan.nextInt();
            switch (choice){
                case 1: displayAll(students); break;
                case 2: searchById(students); break;
                case 3: updateGrades(students); break;
                case 4: showHighestAverage(students); break;
                case 5: showPassed(students); break;
                case 6: showTotals(students); break;
                case 7: showSorted(students); break;
                case 0:
                    System.out.println("Goodbye!"); break;
                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }while (choice!=0);
    }
}