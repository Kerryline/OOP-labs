import java.util.ArrayList;
import java.util.List;

public class Student {

    private final String name;

    // Агрегация: список ссылок на курсы, созданные снаружи.
    private final List<Course> courses = new ArrayList<>();

    public Student(String name) {
        this.name = name;
    }

    /**
     * Записать студента на курс.
     * null игнорируем; повторную запись на тот же курс — тоже.
     */
    public void enroll(Course course) {
        if (course == null) {
            return; // защита от null
        }
        if (courses.contains(course)) {
            return; // защита от дубликата
        }
        courses.add(course);
    }

    public String getName() {
        return name;
    }

    // Как и в Course, наружу отдаём неизменяемую копию.
    public List<Course> getCourses() {
        return List.copyOf(courses);
    }
}