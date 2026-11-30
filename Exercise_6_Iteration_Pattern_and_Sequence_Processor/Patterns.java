import java.util.Scanner;

public class Patterns {

    private Scanner sc;

    public Patterns(Scanner sc){
        this.sc = sc;
    }
    
    public void patterns() {
        int ch;
        do {
            System.out.println("Enter 1 to Generate multiplication tables.");
            System.out.println("Enter 2 to Generate number pyramid.");
            System.out.println("Enter 3 to Generate number sequences.");
            System.out.println("Enter 4 to exit");
            ch = sc.nextInt();
            int n;
            switch (ch) {
                case 1:
                    while(true){
                        System.out.println("Enter a number to get its multiplication table.\n Enter 0 to exit.\n");
                        n = sc.nextInt();
                        if (n == 0){break;}
                        for (byte i = 1; i<11; i++){
                            System.out.println(n + " X " + i + " = " + i*n);
                        }
                        System.out.println();
                    }
                    break;
            
                case 2:
                    System.out.println("Enter a number");
                    n = sc.nextInt();
                    for (int i = 1; i <= n; i++) {
                        for (int j = 0; j < n-i; j++) {
                            System.out.print(" ");
                        }
                        for (int j = 1; j < i+1; j++) {
                            System.out.print(j);
                        }
                        System.out.println();
                    }
                    break;
                    
                case 3:
                    System.out.print("First number: ");
                    int s = sc.nextInt();
                    System.out.print("Last number: ");
                    int l = sc.nextInt();
                    System.out.print("Increment by: ");
                    n = sc.nextInt();
                    for (int i = s; i < l+1; i+=n) {
                        System.out.print(i + ", ");
                    }
                    break;
                    
                case 4:
                    System.out.println("Exiting patterns.\n\n");
                    break;
                    
                default:
                    System.out.println("Invalid Input");
                    break;
            }
        } while (ch!=4);
    }
}
