public class PaidStudent extends Student {
    private final int tuition;

    public PaidStudent(String name, int tuition) {
        super(name);
        this.tuition = tuition;
    }

    @Override
    public String getStatus() {
        return "Paid";
    }

    @Override
    public int getTuition() {
        return tuition;
    }
}