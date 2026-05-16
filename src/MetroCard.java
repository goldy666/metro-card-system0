public class MetroCard {
    private String studentId;
    private String studentName;
    private double balance;

    public MetroCard(String studentId, String studentName) {
        this.studentId = studentId;
        this.studentName = studentName;
        this.balance = 0.0;
    }

    public String getStudentId() {
        return studentId;
    }

    public String getStudentName() {
        return studentName;
    }

    public double getBalance() {
        return balance;
    }

    public void topUp(double amount) {
        balance += amount;
    }

    public boolean payFare(double amount) {
        if (balance >= amount) {
            balance -= amount;
            return true;
        }
        return false;
    }

    @Override
    public String toString() {
        return "ID: " + studentId +
                ", Name: " + studentName +
                ", Balance: " + balance;
    }
}