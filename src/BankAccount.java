public class BankAccount {

    // 1. decide the properties/fields of the class (*PRIVATE)
    // 2. decide the methods/responsibilities of the class (*PUBLIC)

    // Making field private
    private double balance;

    // creating public method to deposit amount (setter method)
    public void depositAmount(double amount) {
        if (amount<0) {
            throw new IllegalArgumentException("Amount cannot be negative");
        }
        else {
            balance = balance + amount;
        }
    }

    // creating public method to get balance (getter method)
    public double getBalance() {
        return balance;
    }

}
