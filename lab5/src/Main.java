import java.util.List;

public class Main {

    public static void main(String[] args) {

        // 1. Два профессора. Владелец — main (локальные ссылки).
        Professor ivanov = new Professor("Иванов И.И.");
        Professor petrova = new Professor("Петрова А.С.");

        // 2. Два курса, каждый со своим профессором.
        Course oop = new Course("ООП", ivanov);
        Course databases = new Course("Базы данных", petrova);

        // 3. По 2–3 темы в каждый курс.
        oop.addTopic("Классы и объекты");
        oop.addTopic("Наследование");
        oop.addTopic("Полиморфизм");

        databases.addTopic("SQL");
        databases.addTopic("Нормальные формы");
        databases.addTopic("Транзакции");

        // 4. Один студент, зачисляем на оба курса + проверяем дубликат.
        Student student = new Student("Сидоров П.П.");
        student.enroll(oop);
        student.enroll(databases);
        student.enroll(oop); // дубликат — игнорируется

        // 5. Профессоры и их курсы.
        System.out.println("=== Профессоры и их курсы ===");
        for (Course c : List.of(oop, databases)) {
            System.out.println("Профессор " + c.getProfessor().getName()
                    + " ведёт курс \"" + c.getName() + "\"");
        }

        // 6. Студент и его курсы.
        System.out.println();
        System.out.println("=== Студент ===");
        System.out.println("Студент: " + student.getName());
        for (Course c : student.getCourses()) {
            System.out.println("  - " + c.getName());
        }

        // 7. Количество тем в каждом курсе.
        System.out.println();
        System.out.println("=== Количество тем ===");
        for (Course c : List.of(oop, databases)) {
            System.out.println(c.getName() + ": " + c.getTopics().size() + " тем");
        }

        // 8. Названия тем по каждому курсу.
        System.out.println();
        System.out.println("=== Темы по курсам ===");
        for (Course c : List.of(oop, databases)) {
            System.out.println(c.getName() + ":");
            for (String topic : c.getTopics()) {
                System.out.println("  - " + topic);
            }
        }

        // После выхода из main локальные ссылки исчезают,
        // объекты становятся недостижимыми, GC освобождает память.
    }
}