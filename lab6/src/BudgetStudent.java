public class BudgetStudent extends Student {
    private final int scholarship;

    public BudgetStudent(String name, int scholarship) {
        super(name);                  // обязательный вызов конструктора базы
        this.scholarship = scholarship;
    }

    @Override
    public String getStatus() {
        return "Budget";
    }

    public int getScholarship() {
        return scholarship;
    }
}