public class Main {

    public static void main(String[] args) {

        // Профессор создаётся здесь, в main. main — его владелец.
        Professor ivanov = new Professor("Иванов И.И.");

        // Курс получает ссылку на уже существующего профессора.
        Course oop = new Course("ООП", ivanov);
        oop.addTopic("Классы и объекты");
        oop.addTopic("Наследование");

        System.out.println("Курс: " + oop.getName());
        System.out.println("Профессор: " + oop.getProfessor().getName());
        System.out.println("Тем: " + oop.getTopics().size());
    }
}
