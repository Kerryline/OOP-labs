public class Main {

    // Точка входа. JVM вызывает этот метод при запуске.
    // static — метод принадлежит классу, а не объекту.
    // String[] args — аргументы командной строки (нам не нужны).
    public static void main(String[] args) {

        // Локальная переменная oop хранит ССЫЛКУ на объект Course в куче.
        Course oop = new Course("Объектно-ориентированное программирование");

        oop.addTopic("Классы и объекты");
        oop.addTopic("Наследование");
        oop.addTopic("Полиморфизм");

        System.out.println("Курс: " + oop.getName());
        System.out.println("Тем: " + oop.getTopics().size());
    }
}
