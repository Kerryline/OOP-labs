import java.util.ArrayList;
import java.util.List;

public class Course {

    private final String name;
    private final List<String> topics = new ArrayList<>();

    // Агрегация: ссылка на профессора, который создан СНАРУЖИ.
    // final — курс не может «переехать» к другому профессору после создания.
    private final Professor professor;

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

    // Геттер для профессора. Возвращаем ссылку, а не копию:
    // профессор один, и он не должен «размножаться».
    public Professor getProfessor() {
        return professor;
    }
}