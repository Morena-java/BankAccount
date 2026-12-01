import java.util.Scanner;

public class Account {
    int balance;

    int previousTransaction;


    String customerName;
    String customerId;

    Account(String name, String cid){
        customerName = name;
        customerId = cid;

    }

    void deposit(int amount){
        if (amount != 0){
            balance = balance + amount;
            previousTransaction = amount;
        }
    }

    void withdraw(int amount){
        if(amount != 0){
            balance = balance - amount;
            previousTransaction = -amount;
        }
    }

    void getPreviousTransaction(){
        if(previousTransaction > 0){
            System.out.println("Deposited: " + previousTransaction);
        }else if (previousTransaction <0){
            System.out.println("Withdrawn: " + Math.abs(previousTransaction));

        }else {
            System.out.println("No Transaction");
        }
    }

    void showMenu(){
        char option = '\0';
        Scanner scan = new Scanner(System.in);

        System.out.println("Welcome " + customerName);
        System.out.println("Your Id is: " + customerId);
        System.out.println("###########################");

        System.out.println("A. Check Balance");
        System.out.println("B. Deposit");
        System.out.println("C. Withdraw");
        System.out.println("D. Previous Transaction");
        System.out.println("E. Exit");



        do {
            System.out.println("******************");
            System.out.println("Enter Option");
            System.out.println("******************");
            option = scan.next().charAt(0);


          //  Character.toUpperCase(option);
            switch (option){
                case 'A':
                    System.out.println("********************");
                    System.out.println("Balance is: " + balance);
                    System.out.println("*********************");
                    System.out.println();
                    break;

                case 'B':
                    System.out.println("*****************");
                    System.out.println("Enter amount Deposited");
                    System.out.println("****************");
                    int amount = scan.nextInt();
                    deposit(amount);
                    System.out.println();
                    break;

                case 'C':
                    System.out.println("*****************");
                    System.out.println("Enter amount to Withdraw");
                    System.out.println("****************");
                    int amount2 = scan.nextInt();
                    withdraw(amount2);
                    System.out.println();
                    break;


                case 'D':
                    System.out.println("*****************");
                    getPreviousTransaction();
                    System.out.println("****************");
                    System.out.println();
                    break;


                case 'E':
                    System.out.println("********************");
                    break;

                default:
                    System.out.println("Invalid Option");
                    break;

            }
        }while (option != 'E');
    }

}
