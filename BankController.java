public class BankController {

    private BankAccount model;
    private BankView view;

    // Constructor
    public BankController(BankAccount model, BankView view) {

        this.model = model;
        this.view = view;
    }

    // Display Account
    public void displayAccount() {

        view.showAccountDetails(
                model.getAccountHolder(),
                model.getAccountNumber(),
                model.getBalance()
        );
    }

    // Deposit
    public void depositAmount(double amount) {

        model.deposit(amount);
        view.showMessage("Amount Deposited Successfully!");
    }

    // Withdraw
    public void withdrawAmount(double amount) {

        boolean status = model.withdraw(amount);

        if(status) {

            view.showMessage("Withdrawal Successful!");
        }
        else {

            view.showMessage("Insufficient Balance!");
        }
    }
}