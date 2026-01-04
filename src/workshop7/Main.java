package workshop7;

public class Main {

    public static void main(String[] args) {

        Student student = new Student("John", 20);

        GradeCalculator calculator = new GradeCalculator();

        int score = 85;

        char grade = calculator.calculateGrade(score);

        System.out.println("Student Name: " + student.getName());
        System.out.println("Student Age: " + student.getAge());
        System.out.println("Score: " + score);
        System.out.println("Grade: " + grade);
    }
}
