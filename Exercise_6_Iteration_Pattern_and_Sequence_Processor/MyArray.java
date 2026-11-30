import java.util.Scanner;

public class MyArray {

    private Scanner sc;

    public MyArray(Scanner sc){
        this.sc = sc;
    }
    
    public void array() {

        System.out.print("Enter size of array: ");
        int size = sc.nextInt();
        int[] array = new int[size];

        for (int i = 0; i < size; i++) {
            System.out.print("Enter array element: ");
            while(true){
                if(sc.hasNextInt()){
                    array[i] = sc.nextInt();
                    break;
                } else {
                    System.out.print("Enter a valid integer: ");
                    sc.next();
                }
            }
        }
        int ch;
        do {
            System.out.println("Enter 1 to Calculate sum, average, minimum, and maximum.");
            System.out.println("Enter 2 to Count even and odd numbers.");
            System.out.println("Enter 3 to Search for a particular value.");
            System.out.println("Enter 4 to exit");
            ch = sc.nextInt();
            switch (ch) {
                case 1:
                    int min = array[0];
                    int max = min;
                    int sum = 0;

                    for (int i : array) {
                        min = Math.min(min, i);
                        max = Math.max(max, i);
                        sum += i;
                    }
                    System.out.println("Sum: " + sum);
                    System.out.println("Average: " + sum/size);
                    System.out.println("Max: " + max);
                    System.out.println("Min " + min);
                    break;
            
                case 2:
                    int e = 0;
                    int o = 0;
                    for (int i : array) {
                        if (i%2 == 0){
                            e++;
                        } else {
                            o++;
                        }
                    }
                    System.out.println("Numer of even numbers: " + e);
                    System.out.println("Numer of odd numbers: " + o);
                    break;
                    
                case 3:
                    System.out.println("Enter the number to be searched: ");
                    int n = sc.nextInt();
                    boolean c = true;
                    for (int i = 0; i < size; i++) {
                        if (array[i] == n){
                            System.out.println(n + " found at index: " + i);
                            c = false;
                            break;
                        }
                    }
                    if(c){
                        System.out.println(n + " not found.");
                    }
                    break;
                    
                case 4:
                    System.out.println("Exiting Arrays.\n\n");
                    break;

                default:
                    System.out.println("Invalid Input");
                    break;
            }
        } while (ch!=4);
    }
}
