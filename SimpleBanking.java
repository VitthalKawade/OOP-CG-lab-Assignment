import java.util.Scanner;

public class SimpleBanking {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        double balance = 100000.0;
        int choice;
 
        do {
            System.out.println("\n--- Simple Banking System ---");
            System.out.println("1. Deposit Money");
            System.out.println("2. Withdraw Money");
            System.out.println("3. Check Balance");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");
            choice = scanner.nextInt();

            switch(choice) {
                case 1:
                    System.out.print("Enter amount to deposit: ");
                    double deposit = scanner.nextDouble();
                    if(deposit > 0) {
                        balance += deposit;
                        System.out.println("Amount deposited: $" + deposit);
                    } else {
                        System.out.println("Invalid amount.");
                    }
                    break;

                case 2:
                    System.out.print("Enter amount to withdraw: ");
                    double withdraw = scanner.nextDouble();
                    if(withdraw > 0 && withdraw <= balance) {
                        balance -= withdraw;
                        System.out.println("Amount withdrawn: $" + withdraw);
                    } else {
                        System.out.println("Invalid amount or insufficient balance.");
                    }
                    break;

                case 3:
                    System.out.println("Current balance: $" + balance);
                    break;

                case 4:
                    System.out.println("Thank you for banking with us!");
                    break;

                default:
                    System.out.println("Invalid choice, please try again.");
            }

        } while(choice != 4);

        scanner.close();
    }
}
