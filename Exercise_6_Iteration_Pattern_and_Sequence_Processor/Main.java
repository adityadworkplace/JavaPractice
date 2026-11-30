import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int ch;
        do {
            System.out.println("Enter 1 to play with patterns.");
            System.out.println("Enter 2 to play with arrays.");
            System.out.println("Enter 3 to exit.");
            ch = sc.nextInt();
            switch (ch) {
                case 1:
                    Patterns p = new Patterns(sc);
                    p.patterns();    
                    break;
                
                case 2:
                    MyArray a = new MyArray(sc);
                    a.array();
                    break;
                    
                case 3:
                    System.out.println("\nEnd\n");
                    break;

                default:
                    System.out.println("Invalid Input");
                    break;
            }
        } while (ch != 3);
        sc.close();
    }
}
