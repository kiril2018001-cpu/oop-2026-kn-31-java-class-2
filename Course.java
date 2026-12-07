public class Course {
    private String courseId;
    private String title;
    private String description;
    private int durationHours;

    public Course() {
    }

    public Course(String courseId, String title, String description, int durationHours) {
        this.courseId = courseId;
        this.title = title;
        this.description = description;
        this.durationHours = durationHours;
    }

    public String getCourseId() {
        return courseId;
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public int getDurationHours() {
        return durationHours;
    }

    public void updateDescription(String newDescription) {
    }

    public void extendDuration(int additionalHours) {
    }

    public boolean isLongCourse() {
        return false;
    }

    @Override
    public String toString() {
        return "Course{" +
                "courseId='" + courseId + '\'' +
                ", title='" + title + '\'' +
                ", description='" + description + '\'' +
                ", durationHours=" + durationHours +
                '}';
    }
}