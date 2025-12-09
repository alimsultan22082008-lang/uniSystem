public class Student extends Person {
    private String studentId;
    private double gpa;

    public Student(String name, int age, String studentId, double gpa) {
        super(name, age);
        setGpa(gpa);
        setStudentId(studentId);
    }

    public void setStudentId(String studentId) {
        if (studentId == null || studentId.isEmpty()) {
            System.out.println("Student ID cannot be empty!");
        } else {
            this.studentId = studentId;
        }

    }

    public String getStudentId() {
        return studentId;
    }

    public double getGpa() {
        return gpa;
    }

    public void setGpa(double gpa) {
        if (gpa < 0) {
            System.out.println("GPA must be greatest than 0!");
        } else {
            this.gpa = gpa;
        }
    }

    public void updateGpa(double newGpa) {
        if (newGpa < 0 || newGpa > 4.0) {
            System.out.println("Invalid GPA!");
        } else {
            this.gpa = newGpa;
        }
    }

    @Override
    public void printInfo() {
        System.out.println(
                "Student:\n" +
                        "  Name: " + getName() + "\n" +
                        "  Age: " + getAge() + "\n" +
                        "  ID: " + getStudentId() + "\n" +
                        "  GPA: " + getGpa()
        );

    }
}