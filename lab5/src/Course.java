import java.util.ArrayList;
import java.util.List;

public class Course {

    private final String name;

    // Композиция: список тем создаётся ВНУТРИ Course и наружу не отдаётся.
    private final List<String> topics = new ArrayList<>();

    // Агрегация: ссылка на профессора, созданного СНАРУЖИ.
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

    /**
     * Возвращает НЕ сам список topics, а его неизменяемую копию.
     * Аналог const std::vector<std::string>& из C++:
     * снаружи можно читать, но нельзя менять.
     */
    public List<String> getTopics() {
        return List.copyOf(topics);
    }

    public Professor getProfessor() {
        return professor;
    }
}