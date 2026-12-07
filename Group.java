import java.util.ArrayList;
import java.util.List;

public class Group {
    private String groupId;
    private String name;
    private List<Object> members;

    public Group() {
        this.members = new ArrayList<>();
    }

    public Group(String groupId, String name, List<Object> members) {
        this.groupId = groupId;
        this.name = name;
        this.members = members;
    }

    public String getGroupId() {
        return groupId;
    }

    public String getName() {
        return name;
    }

    public List<Object> getMembers() {
        return members;
    }

    public void addMember(Object member) {
    }

    public void removeMember(Object member) {
    }

    public int getMemberCount() {
        return 0;
    }

    @Override
    public String toString() {
        return "Group{" +
                "groupId='" + groupId + '\'' +
                ", name='" + name + '\'' +
                ", members=" + members +
                '}';
    }
}