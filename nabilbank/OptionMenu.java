package nabilbank;
import java.text.DecimalFormat;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class OptionMenu extends Account {
    Scanner menuInput = new Scanner(System.in);
    DecimalFormat moneyFormat = new DecimalFormat("'$'###,##0.00");
    HashMap<Integer, Integer> data = new HashMap<>();

    public void getLogin() {
        data.put(9876543, 9876);
        data.put(8989898, 1890);

        int x = 1;

        do {
            try {
                System.out.println("Welcome to the ATM project!");
                System.out.print("Enter your customer number: ");
                setCustomerNumber(menuInput.nextInt());

                System.out.print("Enter your pin number: ");
                setPinNumber(menuInput.nextInt());

                boolean found = false;

                for (Map.Entry<Integer, Integer> entry : data.entrySet()) {
                    if (entry.getKey().equals(getCustomerNumber()) && entry.getValue().equals(getPinNumber())) {
                        found = true;
                        getAccountType();
                        x = 2;
                        break;
                    }
                }

                if (!found) {
                    System.out.println("\nWrong customer number or pin.\n");
                }

            } catch (Exception e) {
                System.out.println("\nInvalid character(s). Only numbers are allowed.\n");
                menuInput.nextLine(); // clear input buffer
            }
        } while (x == 1);
    }

    public void getAccountType() {
        while (true) {
            System.out.println("\nSelect the Account you want to access:");
            System.out.println("Type 1 - Checking Account");
            System.out.println("Type 2 - Saving Account");
            System.out.println("Type 3 - Exit");
            System.out.print("Choice: ");

            int selection = menuInput.nextInt();

            switch (selection) {
                case 1:
                    getChecking();
                    break;
                case 2:
                    getSaving();
                    break;
                case 3:
                    System.out.println("Thank you for using this ATM.");
                    return;
                default:
                    System.out.println("Invalid choice.");
            }
        }
    }

    public void getChecking() {
        while (true) {
            System.out.println("\nChecking Account:");
            System.out.println("Type 1 - View Balance");
            System.out.println("Type 2 - Withdraw Funds");
            System.out.println("Type 3 - Deposit Funds");
            System.out.println("Type 4 - Exit");
            System.out.print("Choice: ");

            int selection = menuInput.nextInt();

            switch (selection) {
                case 1:
                    System.out.println("Checking Account Balance: " + moneyFormat.format(getCheckingbalance()));
                    break;
                case 2:
                    getCheckingWithDrawInput();
                    break;
                case 3:
                    getCheckingDepositInput();
                    break;
                case 4:
                    return;
                default:
                    System.out.println("Invalid choice.");
            }
        }
    }

    public void getSaving() {
        while (true) {
            System.out.println("\nSaving Account:");
            System.out.println("Type 1 - View Balance");
            System.out.println("Type 2 - Withdraw Funds");
            System.out.println("Type 3 - Deposit Funds");
            System.out.println("Type 4 - Exit");
            System.out.print("Choice: ");

            int selection = menuInput.nextInt();

            switch (selection) {
                case 1:
                    System.out.println("Saving Account Balance: " + moneyFormat.format(getSavingbalance()));
                    break;
                case 2:
                    getSavingWithDrawInput();
                    break;
                case 3:
                    getSavingDepositInput();
                    break;
                case 4:
                    return;
                default:
                    System.out.println("Invalid choice.");
            }
        }
    }
}
