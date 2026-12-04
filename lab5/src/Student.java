import java.util.ArrayList;
import java.util.List;

public class Student {
    private final String name;

    // агрегация: храним ссылки на курсы, созданные снаружи
    private final List<Course> courses = new ArrayList<>();

    public Student(String name) {
        this.name = name;
    }

    public void enroll(Course course) {
        if (course == null) return;
        if (courses.contains(course)) return; // дубликат не добавляем
        courses.add(course);
    }

    public String getName() {
        return name;
    }

    public List<Course> getCourses() {
        return List.copyOf(courses);
    }
}