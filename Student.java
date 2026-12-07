import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Student extends Person {
    private String studentId;
    private int enrollmentYear;
    private List<Course> enrolledCourses;

    public Student() {
        super();
        this.enrolledCourses = new ArrayList<>();
    }

    public Student(
            String id,
            String firstName,
            String lastName,
            String email,
            LocalDate birthDate,
            String studentId,
            int enrollmentYear,
            List<Course> enrolledCourses
    ) {
        super(id, firstName, lastName, email, birthDate);
        this.studentId = studentId;
        this.enrollmentYear = enrollmentYear;
        this.enrolledCourses = enrolledCourses;
    }

    public void enrollInCourse(Course course) {
    }

    public void dropCourse(Course course) {
    }

    public int getCoursesCount() {
        return 0;
    }

    @Override
    public String toString() {
        return "Student{" +
                "id='" + getId() + '\'' +
                ", firstName='" + getFirstName() + '\'' +
                ", lastName='" + getLastName() + '\'' +
                ", email='" + getEmail() + '\'' +
                ", birthDate=" + getBirthDate() +
                ", studentId='" + studentId + '\'' +
                ", enrollmentYear=" + enrollmentYear +
                ", enrolledCourses=" + enrolledCourses +
                '}';
    }
}