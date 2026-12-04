import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        // === Контейнер-владелец профессоров ===
        // ArrayList держит сильные ссылки на Professor.
        // Пока переменная professors жива, живы и профессора.
        List<Professor> professors = new ArrayList<>();
        professors.add(new Professor("Иванов И.И."));
        professors.add(new Professor("Петрова А.С."));

        // === Курсы получают ССЫЛКИ на элементы контейнера ===
        // Course по-прежнему НЕ владеет профессором:
        // он не создаёт его и не «удаляет» (в Java удаления и нет).
        Course oop = new Course("ООП", professors.get(0));
        Course databases = new Course("Базы данных", professors.get(1));

        // === Темы ===
        oop.addTopic("Классы и объекты");
        oop.addTopic("Наследование");
        oop.addTopic("Полиморфизм");

        databases.addTopic("SQL");
        databases.addTopic("Нормальные формы");
        databases.addTopic("Транзакции");

        // === Студент ===
        Student student = new Student("Сидоров П.П.");
        student.enroll(oop);
        student.enroll(databases);
        student.enroll(oop); // дубликат — игнорируется

        // === Вывод ===
        System.out.println("=== Профессоры в контейнере ===");
        for (Professor p : professors) {
            System.out.println("  - " + p.getName());
        }

        System.out.println();
        System.out.println("=== Профессоры и их курсы ===");
        for (Course c : List.of(oop, databases)) {
            System.out.println("Профессор " + c.getProfessor().getName()
                    + " ведёт курс \"" + c.getName() + "\"");
        }

        System.out.println();
        System.out.println("=== Студент ===");
        System.out.println("Студент: " + student.getName());
        for (Course c : student.getCourses()) {
            System.out.println("  - " + c.getName());
        }

        System.out.println();
        System.out.println("=== Количество тем ===");
        for (Course c : List.of(oop, databases)) {
            System.out.println(c.getName() + ": " + c.getTopics().size() + " тем");
        }

        System.out.println();
        System.out.println("=== Темы по курсам ===");
        for (Course c : List.of(oop, databases)) {
            System.out.println(c.getName() + ":");
            for (String topic : c.getTopics()) {
                System.out.println("  - " + topic);
            }
        }

        // При выходе из main:
        // 1) исчезает локальная ссылка professors;
        // 2) ArrayList становится недостижимым;
        // 3) вместе с ним недостижимыми становятся профессора;
        // 4) GC освобождает их. Никакого delete нет и не нужно.
    }
}