import java.util.ArrayList;
import java.util.List;

public class Student {
    private final String name;
    private final List<Course> courses = new ArrayList<>();

    public Student(String name) {
        this.name = name;
    }

    public void enroll(Course c) {
        if (c == null) return;
        if (courses.contains(c)) return;
        courses.add(c);
    }

    public String getName() {
        return name;
    }

    public List<Course> getCourses() {
        return List.copyOf(courses);
    }

    public int getCourseCount() {
        return courses.size();
    }

    // заглушки: наследники будут возвращать своё
    public String getStatus() {
        return "Student";
    }

    public int getTuition() {
        return 0;
    }

    public int getScholarship() {
        return 0;
    }
}