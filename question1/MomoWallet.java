public class MoMoWallet {
 
    public static final double DAILY_LIMIT = 5000.0;

    private String ownerName;
    private final String phoneNumber;
    private String pin;
    private double balance;
    private double withdrawnToday;
    private int transactionCount;

    public MoMoWallet(String ownerName, String phoneNumber, String pin) {
        // Check null first, because matches() on null would throw NullPointerException
        if (phoneNumber == null || !phoneNumber.matches("0\\d{9}")) {
            throw new IllegalArgumentException("Phone number must be 10 digits starting with 0");
        }
        if (!isValidPin(pin)) {
            throw new IllegalArgumentException("PIN must be exactly 4 digits");
        }
        this.ownerName = ownerName;
        this.phoneNumber = phoneNumber;
        this.pin = pin;
        this.balance = 0;
        this.withdrawnToday = 0;
        this.transactionCount = 0;
    }

    // ---------- private helpers ----------

    private static boolean isValidPin(String p) {
        return p != null && p.matches("\\d{4}");
    }

    // Rejects 0, negatives, NaN and infinity
    private static boolean isValidAmount(double amount) {
        return amount > 0 && !Double.isInfinite(amount);
    }

    // ---------- operations ----------

    public boolean deposit(double amount) {
        if (!isValidAmount(amount)) {
            return false;
        }
        balance += amount;
        transactionCount++;
        return true;
    }

    public boolean withdraw(double amount, String pin) {
        // Every check happens before any state changes
        if (!this.pin.equals(pin)) {
            return false;
        }
        if (!isValidAmount(amount)) {
            return false;
        }
        if (amount > balance) {
            return false;
        }
        // "above DAILY_LIMIT" fails, so exactly DAILY_LIMIT is allowed
        if (withdrawnToday + amount > DAILY_LIMIT) {
            return false;
        }
        balance -= amount;
        withdrawnToday += amount;
        transactionCount++;
        return true;
    }

    // A transfer is one transaction for each wallet: withdraw() counts one for
    // the sender and the receiver's deposit() counts one for the receiver.
    public boolean transfer(MoMoWallet to, double amount, String pin) {
        if (to == null || to == this) {
            return false;
        }
        if (!withdraw(amount, pin)) {
            return false; // wrong PIN, bad amount, low balance or daily limit
        }
        return to.deposit(amount); // cannot fail here, the amount was already validated
    }

    public boolean changePin(String oldPin, String newPin) {
        if (!this.pin.equals(oldPin)) {
            return false;
        }
        if (!isValidPin(newPin)) {
            return false;
        }
        this.pin = newPin;
        return true;
    }

    // ---------- getters only (no setBalance, no getPin) ----------

    public String getOwnerName() {
        return ownerName;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public double getBalance() {
        return balance;
    }

    public int getTransactionCount() {
        return transactionCount;
    }

    // 0241234567 -> 024****567
    public String getMaskedPhone() {
        return phoneNumber.substring(0, 3) + "****" + phoneNumber.substring(7);
    }

    @Override
    public String toString() {
        return String.format("%s (%s): GHS %.2f", ownerName, getMaskedPhone(), balance);
    }
}
