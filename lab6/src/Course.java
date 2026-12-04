import java.util.ArrayList;
import java.util.List;

public class Course {
    private final String name;
    private final List<String> topics = new ArrayList<>();  // композиция
    private final Professor professor;                      // агрегация

    public Course(String name, Professor professor) {
        this.name = name;
        this.professor = professor;
    }

    public void addTopic(String topic) {
        topics.add(topic);
    }

    public String getName() {
        return name;
    }

    public List<String> getTopics() {
        return List.copyOf(topics);
    }

    public Professor getProfessor() {
        return professor;
    }
}