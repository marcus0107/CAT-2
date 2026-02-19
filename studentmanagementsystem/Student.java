public class Student extends Person {

    private String studentId;
    private Course course;

    public Student(String name, String studentId, Course course) {
        super(name);   // Inheritance
        this.studentId = studentId;
        this.course = course;
    }

    public String getStudentId() {
        return studentId;
    }

    public Course getCourse() {
        return course;
    }

    // Polymorphism (Method Overriding)
    @Override
    public void displayInfo() {
        System.out.println("\n----- STUDENT DETAILS -----");
        System.out.println("Student ID: " + studentId);
        System.out.println("Name: " + name);
        System.out.println("Course: " + course.getCourseName());
        System.out.println("Marks: " + course.getMarks());
        System.out.println("Grade: " + course.calculateGrade());
    }
}
