import java.util.List;

public class Main {

    public static void main(String[] args) {

        Professor ivanov = new Professor("Иванов И.И.");
        Professor petrova = new Professor("Петрова А.С.");

        Course oop = new Course("ООП", ivanov);
        Course math = new Course("Математика", petrova);
        Course physics = new Course("Физика", ivanov);

        oop.addTopic("Классы и объекты");
        oop.addTopic("Конструкторы");
        oop.addTopic("Правило трёх");

        math.addTopic("Пределы");
        math.addTopic("Производные");

        physics.addTopic("Механика");
        physics.addTopic("Термодинамика");
        physics.addTopic("Электромагнетизм");

        BudgetStudent alice = new BudgetStudent("Alice", 1500);
        PaidStudent bob = new PaidStudent("Bob", 200000);
        BudgetStudent gleb = new BudgetStudent("Gleb", 1200);

        // со стороны студента
        alice.enroll(oop);
        alice.enroll(math);
        bob.enroll(physics);
        gleb.enroll(oop);
        gleb.enroll(physics);

        // со стороны курса
        oop.enrollStudent(alice);
        oop.enrollStudent(gleb);
        oop.enrollStudent(gleb); // дубликат — игнорируется
        math.enrollStudent(alice);
        physics.enrollStudent(bob);
        physics.enrollStudent(gleb);

        // студенты
        System.out.println("Студенты:");
        for (Student s : List.of(alice, bob, gleb)) {
            System.out.println(s.getName() + " (" + s.getStatus()
                    + "), tuition: " + s.getTuition()
                    + ", scholarship: " + s.getScholarship());
            for (Course c : s.getCourses()) {
                System.out.println("  " + c.getName()
                        + " (Prof. " + c.getProfessor().getName() + ")");
            }
        }

        // курсы
        System.out.println();
        System.out.println("Курсы:");
        for (Course c : List.of(oop, math, physics)) {
            System.out.println(c.getName() + " (Prof. " + c.getProfessor().getName() + ")");
            System.out.println("  Тем: " + c.getTopics().size());
            for (String t : c.getTopics()) {
                System.out.println("    - " + t);
            }
            System.out.println("  Студентов: " + c.getStudentCount());
            for (Student s : c.getStudents()) {
                System.out.println("    - " + s.getName() + " (" + s.getStatus() + ")");
            }
        }

        // сумма платы
        int totalTuition = 0;
        for (Student s : List.of(alice, bob, gleb)) {
            totalTuition += s.getTuition();
        }
        System.out.println();
        System.out.println("Сумма платы: " + totalTuition);

        // ЭЭЭксперимент
        Student[] all = {alice, bob, gleb};
        int totalScholarship = 0;
        for (Student s : all) {
            totalScholarship += s.getScholarship();
        }
        System.out.println("Стипендии: " + totalScholarship);
    }
}