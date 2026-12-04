import java.util.ArrayList;
import java.util.List;

public class Course {
    private final String name;

    // композиция: список создаётся здесь, наружу не отдаём
    private final List<String> topics = new ArrayList<>();

    // агрегация: ссылка на внешнего профессора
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

    // копия, чтобы снаружи нельзя было менять темы
    public List<String> getTopics() {
        return List.copyOf(topics);
    }

    public Professor getProfessor() {
        return professor;
    }
}