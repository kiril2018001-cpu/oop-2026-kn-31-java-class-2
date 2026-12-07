import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        Person person = new Person(
                "P-1",
                "Олена",
                "Коваленко",
                "olena.kovalenko@example.com",
                LocalDate.of(1998, 5, 14)
        );

        Course course = new Course(
                "C-101",
                "Основи алгоритмів",
                "Базовий курс з алгоритмічного мислення",
                40
        );

        ProgrammingCourse programmingCourse = new ProgrammingCourse(
                "PC-202",
                "ООП на Java",
                "Об'єктно-орієнтоване програмування мовою Java",
                60,
                "Java",
                "Середній",
                new ArrayList<>(List.of("Java 17", "Git", "JUnit"))
        );

        Student student = new Student(
                "P-2",
                "Максим",
                "Ткаченко",
                "maksym.tkachenko@example.com",
                LocalDate.of(2005, 9, 22),
                "ST-2024-01",
                2024,
                new ArrayList<>(List.of(programmingCourse))
        );

        Group group = new Group(
                "G-1",
                "Загальна група",
                new ArrayList<>(List.of(person, student))
        );

        StudentGroup studentGroup = new StudentGroup(
                "SG-1",
                "КН-21",
                new ArrayList<>(List.of(student)),
                programmingCourse,
                25,
                "Комп'ютерні науки"
        );

        System.out.println(person.toString());
        System.out.println(student.toString());
        System.out.println(group.toString());
        System.out.println(studentGroup.toString());
        System.out.println(course.toString());
        System.out.println(programmingCourse.toString());
    }
}