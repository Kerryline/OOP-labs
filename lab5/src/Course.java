import java.util.ArrayList;
import java.util.List;

public class Course {

    private final String name;

    // Композиция: поле инициализируется прямо здесь, а не приходит снаружи.
    // Course — единственный владелец этого списка.
    private final List<String> topics = new ArrayList<>();

    public Course(String name) {
        this.name = name;
    }

    // Добавить тему. push_back из C++ здесь называется add.
    public void addTopic(String topic) {
        topics.add(topic);
    }

    public String getName() {
        return name;
    }

    // Возвращаем НЕ сам список, а его неизменяемую копию.
    // Иначе снаружи можно было бы сделать course.getTopics().clear()
    // и сломать инвариант «курс владеет темами».
    public List<String> getTopics() {
        return List.copyOf(topics);
    }
}
