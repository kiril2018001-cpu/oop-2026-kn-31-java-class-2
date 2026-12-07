import java.util.ArrayList;
import java.util.List;

public class ProgrammingCourse extends Course {
    private String programmingLanguage;
    private String difficultyLevel;
    private List<String> techStack;

    public ProgrammingCourse() {
        super();
        this.techStack = new ArrayList<>();
    }

    public ProgrammingCourse(
            String courseId,
            String title,
            String description,
            int durationHours,
            String programmingLanguage,
            String difficultyLevel,
            List<String> techStack
    ) {
        super(courseId, title, description, durationHours);
        this.programmingLanguage = programmingLanguage;
        this.difficultyLevel = difficultyLevel;
        this.techStack = techStack;
    }

    public void addTechnology(String technology) {
    }

    public void removeTechnology(String technology) {
    }

    public boolean usesLanguage(String language) {
        return false;
    }

    @Override
    public String toString() {
        return "ProgrammingCourse{" +
                "courseId='" + getCourseId() + '\'' +
                ", title='" + getTitle() + '\'' +
                ", description='" + getDescription() + '\'' +
                ", durationHours=" + getDurationHours() +
                ", programmingLanguage='" + programmingLanguage + '\'' +
                ", difficultyLevel='" + difficultyLevel + '\'' +
                ", techStack=" + techStack +
                '}';
    }
}