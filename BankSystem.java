import java.util.Scanner;
public class BankSystem {

    static Scanner scan = new Scanner(System.in);
    static Double balance = 0.0;
    static char symbol = '$';

    public static void main(String[] args) {

        System.out.println("============== Welcome to Trusty Banking System ============");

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
        int Attempts = 3;

        System.out.print("Enter your username: ");
        String username = scan.nextLine();
        
             
    if(username.contains("_") || username.contains(" ")){
        System.out.println("userName must not contain underscore or space");
      return;
    } 
    if(username.length() < 4 || username.length() > 13){
       System.out.println("userName  must be 4 - 13 character");
            return;
        }
             System.out.println("welcome " + username);
        while(Attempts > 0){
       
        System.out.println("Enter your pin: ");
        int pin = scan.nextInt();
        scan.nextLine();
        
       if (username.equals("stephen001") &&  pin == 2121) {
       System.out.println("Login successful");
          menu();
          return;
           
        } else {
        Attempts --;
        
        System.out.print("Wrong pin");
        System.out.println( Attempts  +" Attempts left");
        }
        }
        
        System.out.print("Account Locked due to failed ATTEMPTS"); 
    }

    // creating an account
    public static void createAccount() {
        System.out.println("Creating account...\n");
        System.out.println("Default username: stephen001 | Default pin: 2121");

        System.out.print("Enter your username: ");
      String username =   scan.nextLine();

        System.out.print("Enter your 4-digit pin: ");
       int pin =  scan.nextInt();
       
   if (username.equals("stephen001") &&  pin == 2121) {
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
        System.out.println("\n======== MENU ========");
        System.out.println("=====================");
        System.out.println("1.    Deposit");
        System.out.println("=====================");
        System.out.println("2.    Withdraw");
        System.out.println("=====================");  
        System.out.println("3.    Check Balance");
        System.out.println("=====================");
        System.out.println("4.    Transfer");
        System.out.println("=====================");
        System.out.println("5.     Exit");
        System.out.println("======================");
        
        System.out.print("Choose an option (1-5): ");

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
                   Transfer();
                 break;
               case 5:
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

  //         Deposit
    public static void deposit() {
        System.out.print("How much do you want to deposit: ");
       Double amount = scan.nextDouble();

        balance += amount;
        System.out.printf("You deposited %c%.2f%n", symbol, amount);
       
    }

        //              Withdraw
    public static void withdraw() {
        System.out.print("How much do you want to withdraw: ");
     Double amount = scan.nextDouble();

        if (balance < amount) {
            System.out.println("Insufficient funds");
        } else {
            balance -= amount;
            System.out.printf("You withdraw %c%.2f%n", symbol, amount);
            
        }
    }

//==================Checkbalance=============    
    public static void checkBalance() {
        System.out.printf("Your current balance is %c%.2f%n", symbol, balance);
    }
    
    
// ====================== Transfer ======================
public static void Transfer() {

    int otp = 0;
    int otpCode = 0;
    String customerName;

    System.out.println("Enter your account number: ");
   int custAcc = scan.nextInt();
    scan.nextLine();
    
    System.out.println("Enter your name:");
    customerName = scan.nextLine();

    System.out.println("Enter the amount you want to transfer: ");
    double amount = scan.nextDouble();
    
    
    if (amount <= balance) {

        otp = (int)(Math.random() * 9000) + 1000;
        System.out.println("Please enter OTP: " + otp);
        otpCode = scan.nextInt();

        if (otp == otpCode) {
            balance -= amount;
            System.out.println("You have successfully transferred " + amount + " to " + customerName);
        } else {
            System.out.println("Invalid OTP");
        }

    } else {
        System.out.println("Insufficient balance");
    }
    scan.close();
}

}
 