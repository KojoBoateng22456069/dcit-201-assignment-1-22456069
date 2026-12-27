public class IntercityBus extends Vehicle {

    private final String company;

    public IntercityBus(String registrationNumber, int capacity, double baseFare, String company) {
        super(registrationNumber, capacity, baseFare);
        this.company = company;
    }

    public String getCompany() {
        return company;
    }

    // calculateFare() is deliberately not overridden: it uses Vehicle's formula

    @Override
    public String getDetails() {
        return super.getDetails() + " | Company: " + company;
    }
}
