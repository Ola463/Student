package test;

public class Student {
    private final int id;
    private String name;
    private double mathGrade, scienceGrade;

    private static int studentCount = 0;

    public Student(int id, String name){
        this(id,name,0.0,0.0);
    }

    public Student(int id, String name, double mathGrade, double scienceGrade) {
        this.id = id;
        this.name = name;
        setMathGrade(mathGrade);
        setScienceGrade(scienceGrade);
        studentCount++;
    }

    public static int getStudentCount(){
        return studentCount;
    }

    public int getId(){
        return id;
    }

    public String getName(){
        return name;
    }

    public double getMathGrade(){
        return mathGrade;
    }

    public double getScienceGrade(){
        return scienceGrade;
    }

    public void setMathGrade(double mathGrade){
        if(mathGrade >= 0.0 && mathGrade <= 100.0){
            this.mathGrade = mathGrade;
        }else{
            System.out.println("Invalid math grade, it has to be between 0 and 100.");
        }
    }

    public void setScienceGrade(double scienceGrade){
        if(scienceGrade >= 0.0 && scienceGrade <= 100.0){
            this.scienceGrade = scienceGrade;
        }else{
            System.out.println("Invalid science grade, it has to be between 0 and 100.");
        }
    }

    public double getAverage(){
        return (mathGrade + scienceGrade) /2.0;
    }

    public String getStatus(){
        return getAverage() >= 60.0 ? "Pass" : "Fail";
    }

    public void displayInfo(){
        System.out.println("Student ID: " + id);
        System.out.println("Student Name: " + name);
        System.out.println("Student Math Grade: " + mathGrade);
        System.out.println("Student Science Grade: " + scienceGrade);
        System.out.println("Average: " + getAverage());
        System.out.println("Status: " + getStatus());
    }
}
