import java.util.Scanner;

public class BankSystem {

    static Scanner scan = new Scanner(System.in);
    static int balance = 0;
    static char symbol = '$';

    public static void main(String[] args) {

        System.out.println("====== Welcome to Trusty Banking System ========");

        System.out.print("Do you have an existing account (yes or no): ");
        String choice = scan.nextLine().toLowerCase();

        if (choice.equals("yes")) {
            login();
        } else if (choice.equals("no")) {
            createAccount();
        } else {
            System.out.println("Invalid input");
        }
    }

    // LOGIN
    public static void login() {
        System.out.print("Enter your username: ");
        String username = scan.nextLine();

        System.out.print("Enter your pin: ");
        int pin = scan.nextInt();
        scan.nextLine();

        if (username.equals("stephen12") &&  pin == 2121) {
            System.out.println("Login successful");
            menu();
        } else {
            System.out.println("Incorrect username or pin");
        }
    }

    // creating an account
    public static void createAccount() {
        System.out.println("Creating account...");
        System.out.println("Default username: stephen12 | Default pin: 2121");

        System.out.print("Enter your username: ");
      String username =   scan.nextLine();

        System.out.print("Enter your 4-digit pin: ");
       int pin =  scan.nextInt();
       
   if (username.equals("stephen12") &&  pin == 2121) {
        System.out.println("Account created successfully");
        menu();
    }
    else{
        System.out.print("incorrect password or username");    
    }
    }
    
    public static void menu() {
        
    boolean running = true;

    while (running) {
        System.out.println("\n===== MENU =====");
        System.out.println("1. Deposit");
        System.out.println("2. Withdraw");
        System.out.println("3. Check Balance");
        System.out.println("4. Exit");
        System.out.print("Choose an option (1-4): ");

        try {
            int choice = scan.nextInt();

            switch (choice) {
                case 1:
                    deposit();
                    break;
                case 2:
                    withdraw();
                    break;
                case 3:
                    checkBalance();
                    break;
                case 4:
                    System.out.println("Thank you for banking with us, have a nice day");
                    running = false;
                    break;
                default:
                    System.out.println("Invalid option. Choose 1–4.");
            }
        } catch (Exception e) {
            System.out.println(" Please enter a valid number");
            scan.nextLine(); // these help to clear wrong input
        }
    }
}

  
    public static void deposit() {
        System.out.print("How much do you want to deposit: ");
        int amount = scan.nextInt();

        balance += amount;
        System.out.printf("You deposited %c%d%n", symbol, amount);
       
    }

   
    public static void withdraw() {
        System.out.print("How much do you want to withdraw: ");
        int amount = scan.nextInt();

        if (balance < amount) {
            System.out.println("Insufficient funds");
        } else {
            balance -= amount;
            System.out.printf("You withdrew %c%d%n", symbol, amount);
            
        }
    }

    
    public static void checkBalance() {
        System.out.printf("Your current balance is %c%d%n", symbol, balance);
        scan.close();
    }
}

