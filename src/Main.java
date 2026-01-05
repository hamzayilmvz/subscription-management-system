import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        SubscriptionManager manager = new SubscriptionManager();

        while (true) {
            System.out.println("\n====== Subscription Management System ======");
            System.out.println("1 - Add Subscription");
            System.out.println("2 - Pause Subscription");
            System.out.println("3 - Resume Subscription");
            System.out.println("4 - Cancel Subscription");
            System.out.println("5 - List Subscriptions");
            System.out.println("0 - Exit");
            System.out.print("Select: ");

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {

                case 1 -> {
                    System.out.print("Subscription ID: ");
                    int id = scanner.nextInt();
                    scanner.nextLine();

                    System.out.print("User Email: ");
                    String email = scanner.nextLine();

                    Subscription subscription = new Subscription(id, email);
                    boolean added = manager.addSubscription(subscription);

                    System.out.println(added ? "Subscription added." : "Subscription already exists.");
                }

                case 2 -> {
                    System.out.print("Subscription ID: ");
                    int id = scanner.nextInt();

                    boolean result = manager.pauseSubscription(id);
                    System.out.println(result ? "Subscription paused." : "Cannot pause subscription.");
                }

                case 3 -> {
                    System.out.print("Subscription ID: ");
                    int id = scanner.nextInt();

                    boolean result = manager.resumeSubscription(id);
                    System.out.println(result ? "Subscription resumed." : "Cannot resume subscription.");
                }

                case 4 -> {
                    System.out.print("Subscription ID: ");
                    int id = scanner.nextInt();

                    boolean result = manager.cancelSubscription(id);
                    System.out.println(result ? "Subscription cancelled." : "Cannot cancel subscription.");
                }

                case 5 -> manager.listSubscriptions();

                case 0 -> {
                    System.out.println("Exiting...");
                    scanner.close();
                    return;
                }

                default -> System.out.println("Invalid selection.");
            }
        }
    }
}
