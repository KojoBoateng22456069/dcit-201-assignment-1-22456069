public abstract class Notification {

    private final String recipient;
    private final String message;

    public Notification(String recipient, String message) {
        this.recipient = recipient;
        this.message = message;
    }

    public String getRecipient() {
        return recipient;
    }

    public String getMessage() {
        return message;
    }

    // Each channel decides these for itself
    public abstract String getChannel();

    public abstract boolean isValidRecipient();

    public abstract double getCost();

    // final: the sending steps are fixed, and subclasses only supply the details above
    public final String send() {
        if (!isValidRecipient()) {
            return "FAILED: invalid " + getChannel() + " recipient: " + recipient;
        }
        String text = (message == null) ? "" : message;
        String preview = (text.length() > 30) ? text.substring(0, 30) + "..." : text;
        return String.format("[%s] To: %s | \"%s\" | Cost: GHS %.2f",
                getChannel(), recipient, preview, getCost());
    }
}
