import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        QueueManager manager = new QueueManager();
        QueueReport report = new QueueReport();
        int choice;

        do {
            System.out.println("\n===== SMART QUEUE MANAGEMENT =====");
            System.out.println("1. Generate Token");
            System.out.println("2. Call Next Customer");
            System.out.println("3. View Waiting Queue");
            System.out.println("4. Cancel Token");
            System.out.println("5. View Current Token");
            System.out.println("6. Generate Report");
            System.out.println("7. Exit");
            System.out.println("8. msg");
          
            System.out.print("Enter your choice: ");

            while (!sc.hasNextInt()) {
                System.out.println("Please enter a number from 1 to 7.");
                sc.nextLine();
                System.out.print("Enter your choice: ");
            }
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter customer name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter phone number: ");
                    String phone = sc.nextLine();
                    manager.generateToken(name, phone);
                    break;
                case 2:
                    manager.callNextCustomer();
                    break;
                case 3:
                    manager.displayWaitingQueue();
                    break;
                case 4:
                    System.out.print("Enter token number to cancel: ");
                    while (!sc.hasNextInt()) {
                        System.out.println("Please enter a valid token number.");
                        sc.nextLine();
                        System.out.print("Enter token number to cancel: ");
                    }
                    int tokenNumber = sc.nextInt();
                    sc.nextLine();
                    manager.cancelToken(tokenNumber);
                    break;
                case 5:
                    Token current = manager.getCurrentToken();
                    if (current != null) {
                        System.out.println("Current Serving Token:");
                        current.displayToken();
                    } else {
                        System.out.println("No customer is currently being served.");
                    }
                    break;
                case 6:
                    report.generateReport(manager);
                    break;
                case 7:
                    System.out.println("Thank you for using Smart Queue Management!");
                    break;
                case 7:
                    System.out.println("Thank you for using manikanta's Smart Queue Management!");
                    break;
                
                default:
                    System.out.println("Invalid choice. Try again.");
            }
        } while (choice != 7);

        sc.close();
    }
}
