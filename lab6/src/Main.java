public class Main {
    public static void main(String[] args) {
        Professor ivanov = new Professor("Иванов И.И.");
        Course oop = new Course("ООП", ivanov);

        BudgetStudent alice = new BudgetStudent("Alice", 1500);
        PaidStudent bob = new PaidStudent("Bob", 200000);

        oop.enrollStudent(alice);
        oop.enrollStudent(bob);
        oop.enrollStudent(alice); // дубликат — игнорируется

        System.out.println(oop.getName() + " (Prof. " + oop.getProfessor().getName() + ")");
        System.out.println("Students: " + oop.getStudentCount());
        for (Student s : oop.getStudents()) {
            System.out.println("  - " + s.getName() + " (" + s.getStatus() + ")");
        }
    }
}