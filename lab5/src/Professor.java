public class Professor {

    // private — поле видно только внутри этого класса.
    // final   — после конструктора ссылку нельзя переприсвоить (имя не поменяется).
    private final String name;

    // Конструктор: вызывается при new Professor("...").
    public Professor(String name) {
        // this.name — поле класса, name — параметр конструктора.
        // Без this было бы name = name (присваивание параметра самому себе).
        this.name = name;
    }

    // Геттер: даёт прочитать имя снаружи, но не изменить.
    public String getName() {
        return name;
    }
}