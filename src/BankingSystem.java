import java.util.*;
public class BankingSystem {

    static Scanner sc = new Scanner(System.in);
    static double myBalance = 5000.00;
    static String name = "Karthik";
    public static void main(String[] args) throws Exception{
        System.out.println(" 1.Withdraw Amount\n 2.Deposit Amount\n 3.Check Balance\n 4.Print Receipt");
        System.out.println("Enter Choice: ");
        int input = sc.nextInt();

        switch (input){
            case 1:
                System.out.println("Enter Amount to be Withdraw: ");
                double withdraw= sc.nextDouble();
                if(canWithdraw(myBalance,withdraw))
                {
                    myBalance -= withdraw;
                    printReceipt(name, myBalance);
                }
                else {
                    System.err.println("Error: Insufficient Funds");
                    System.out.println("Available Balance: "+ myBalance);
                }
                break;
            case 2:
                System.out.println("Enter Amount to be Deposit: ");
                double deposit = sc.nextDouble();
                deposit(deposit);
                break;
            case 3:
                checkBalance();
                break;
            case 4:
                printReceipt(name,myBalance);
                break;

        }

    }

    public static boolean canWithdraw(double balance, double withdraw) throws Exception {
        System.out.println("Checking...........");
        Thread.sleep(2000);
        System.out.println(withdraw + " is available");
        return balance >= withdraw;
    }

    public static void deposit(double depositAmount){
        myBalance += depositAmount;
        System.out.println("Deposit Successful");
        System.out.println("Available Balance: "+ myBalance);
    }

    public static void checkBalance(){
        System.out.println("Balance: "+ myBalance);
    }

    public static void printReceipt(String name, double remainingBalance)
    {
        System.out.println("---------------------------");
        System.out.println("Customer: "+ name);
        System.out.println("Remaining Balance: "+ remainingBalance);
        System.out.println("---------------------------");
    }

}
