public class Main {
    public static void main(String[] args) {
        Student s = new Student("Петров");
        System.out.println(s.getName() + " (" + s.getStatus() + "), tuition: " + s.getTuition());
    }
}