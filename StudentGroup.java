import java.util.List;

public class StudentGroup extends Group {
    private Course course;
    private int maxCapacity;
    private String specialization;

    public StudentGroup() {
        super();
    }

    public StudentGroup(
            String groupId,
            String name,
            List<Object> members,
            Course course,
            int maxCapacity,
            String specialization
    ) {
        super(groupId, name, members);
        this.course = course;
        this.maxCapacity = maxCapacity;
        this.specialization = specialization;
    }

    public boolean addStudent(Student student) {
        return false;
    }

    public boolean hasFreeSlots() {
        return false;
    }

    public void assignCourse(Course newCourse) {
    }

    @Override
    public String toString() {
        return "StudentGroup{" +
                "groupId='" + getGroupId() + '\'' +
                ", name='" + getName() + '\'' +
                ", members=" + getMembers() +
                ", course=" + course +
                ", maxCapacity=" + maxCapacity +
                ", specialization='" + specialization + '\'' +
                '}';
    }
}