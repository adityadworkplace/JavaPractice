import java.util.Scanner;

public class User {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int ch;
        Account acc = null;
        do {
            System.out.println("Enter 1 to create account.");
            System.out.println("Enter 2 to display account details.");
            System.out.println("Enter 3 to credit.");
            System.out.println("Enter 4 to debit.");
            System.out.println("Enter 5 to check total number of accounts.");
            System.out.println("Enter 6 to exit.");
            ch = sc.nextInt();
            sc.nextLine();
            switch (ch) {
                case 1:
                    System.out.print("Enter your name: ");
                    String name = sc.nextLine().trim();
                    System.out.print("Enter you dob in the format dd/mm/yyyy: ");
                    String dob = sc.next().trim();
                    System.out.print("Enter your mobile number: ");
                    long mn = sc.nextLong();
                    Account a = Account.createAccount(name, dob, mn); 
                    acc = a;
                    break;
                
                case 2:
                    if (acc == null){
                        System.out.println("Create an Acc. first.");
                        break;
                    }
                    acc.displayAcc();
                    break;
                    
                case 3:
                    if (acc == null){
                        System.out.println("Create an Acc. first.");
                        break;
                    }
                    System.out.print("Enter value to credit: ");
                    int c = sc.nextInt();
                    acc.credit(c);
                    break;
                    
                case 4:
                    if (acc == null){
                        System.out.println("Create an Acc. first.");
                        break;
                    }
                    System.out.print("Enter value to debit: ");
                    int d = sc.nextInt();
                    acc.debit(d);
                    break;
                    
                case 5:
                    System.out.println("Total number of Accounts: " + Account.totalAcc());
                    break;
                    
                case 6:
                    System.out.println("\nEnd\n");
                    break;

                default:
                    System.out.println("Invalid Input");
                    break;
            }
        } while (ch != 6);
        sc.close();
    }
}
