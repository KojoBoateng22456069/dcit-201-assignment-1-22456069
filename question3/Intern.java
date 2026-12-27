public class Intern extends Employee {

    public static final double STIPEND = 1200.0;

    public Intern(String name, String staffId) {
        super(name, staffId, STIPEND); // calculatePay() is inherited, only the role changes
    }

    @Override
    public String getRole() {
        return "Intern";
    }
}
