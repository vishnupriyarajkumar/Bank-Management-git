public class BankView {

    // Display Account Details
    public void showAccountDetails(String name, int accNo, double balance) {

        System.out.println("\n===== ACCOUNT DETAILS =====");
        System.out.println("Account Holder : " + name);
        System.out.println("Account Number : " + accNo);
        System.out.println("Balance        : ₹" + balance);
    }

    // Display Message
    public void showMessage(String message) {

        System.out.println(message);
    }
}