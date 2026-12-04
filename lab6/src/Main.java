public class Main {
    public static void main(String[] args) {
        BudgetStudent alice = new BudgetStudent("Alice", 1500);
        PaidStudent bob = new PaidStudent("Bob", 200000);

        System.out.println(alice.getName() + " (" + alice.getStatus()
                + "), tuition: " + alice.getTuition()
                + ", scholarship: " + alice.getScholarship());

        System.out.println(bob.getName() + " (" + bob.getStatus()
                + "), tuition: " + bob.getTuition());

        // bob.getScholarship(); // не компилируется — у платника нет стипендии
    }
}