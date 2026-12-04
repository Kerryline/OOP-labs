public class Main {

    public static void main(String[] args) {

        Professor ivanov = new Professor("Иванов И.И.");

        Course oop = new Course("ООП", ivanov);
        Course algorithms = new Course("Алгоритмы", ivanov);

        oop.addTopic("Классы и объекты");
        oop.addTopic("Наследование");
        algorithms.addTopic("Сортировки");
        algorithms.addTopic("Графы");

        Student student = new Student("Сидоров П.П.");
        student.enroll(oop);
        student.enroll(algorithms);
        student.enroll(oop); // дубликат — должен быть проигнорирован
        student.enroll(null); // null — должен быть проигнорирован

        System.out.println("Студент: " + student.getName());
        System.out.println("Курсы:");
        for (Course c : student.getCourses()) {
            System.out.println("  - " + c.getName()
                    + " (профессор: " + c.getProfessor().getName()
                    + ", тем: " + c.getTopics().size() + ")");
        }
    }
}