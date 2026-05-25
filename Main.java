import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // User Input
        System.out.print("Enter Account Holder Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Account Number: ");
        int accNo = sc.nextInt();

        System.out.print("Enter Initial Balance: ");
        double balance = sc.nextDouble();

        // Create Objects
        BankAccount model = new BankAccount(name, accNo, balance);

        BankView view = new BankView();

        BankController controller =
                new BankController(model, view);

        int choice;

        do {

            System.out.println("\n===== BANK MENU =====");
            System.out.println("1. Deposit");
            System.out.println("2. Withdraw");
            System.out.println("3. Check Balance");
            System.out.println("4. Exit");

            System.out.print("Enter Choice: ");
            choice = sc.nextInt();

            switch(choice) {

                case 1:

                    System.out.print("Enter Deposit Amount: ");
                    double deposit = sc.nextDouble();

                    controller.depositAmount(deposit);
                    break;

                case 2:

                    System.out.print("Enter Withdraw Amount: ");
                    double withdraw = sc.nextDouble();

                    controller.withdrawAmount(withdraw);
                    break;

                case 3:

                    controller.displayAccount();
                    break;

                case 4:

                    System.out.println("Thank You!");
                    break;

                default:

                    System.out.println("Invalid Choice!");
            }

        } while(choice != 4);

        sc.close();
    }
}