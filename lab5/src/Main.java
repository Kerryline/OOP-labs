import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        // профессорами владеет контейнер
        List<Professor> professors = new ArrayList<>();
        professors.add(new Professor("Иванов И.И."));
        professors.add(new Professor("Петрова А.С."));

        Course oop = new Course("ООП", professors.get(0));
        Course databases = new Course("Базы данных", professors.get(1));

        oop.addTopic("Классы и объекты");
        oop.addTopic("Наследование");
        oop.addTopic("Полиморфизм");

        databases.addTopic("SQL");
        databases.addTopic("Нормальные формы");
        databases.addTopic("Транзакции");

        Student student = new Student("Сидоров П.П.");
        student.enroll(oop);
        student.enroll(databases);
        student.enroll(oop); // дубликат игнорируется

        System.out.println("Профессоры:");
        for (Professor p : professors) {
            System.out.println("  " + p.getName());
        }

        System.out.println();
        System.out.println("Курсы:");
        for (Course c : List.of(oop, databases)) {
            System.out.println("  " + c.getName()
                    + " — " + c.getProfessor().getName()
                    + ", тем: " + c.getTopics().size());
        }

        System.out.println();
        System.out.println("Студент " + student.getName() + ":");
        for (Course c : student.getCourses()) {
            System.out.println("  " + c.getName());
            for (String topic : c.getTopics()) {
                System.out.println("    - " + topic);
            }
        }
    }
}