package MyBank;
import java.util.Scanner;

public class bankmain {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        bankproject bp = new bankproject();
        int choice;

        do {
            System.out.println("\n------ BANK MENU ------");
            System.out.println("0 Exit");
            System.out.println("1 Add Customer");
            System.out.println("2 Credit Money");
            System.out.println("3 Debit Money");
            System.out.println("4 Check Balance");
            System.out.print("Enter your choice: ");

            choice = sc.nextInt();

            switch (choice) {
                case 1: bp.addCustomer(); break;
                case 2: bp.creditMoney(); break;
                case 3: bp.debitMoney(); break;
                case 4: bp.checkBalance(); break;
                case 0: System.out.println("Exiting..."); break;
                default: System.out.println("Invalid Choice!");
            }

        } while (choice != 0);

        sc.close();
    }
}
