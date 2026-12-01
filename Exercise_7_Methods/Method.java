import java.util.Scanner;

public class Method {

    public void overload(int a){
        System.out.println("overload(int)");
        a*=10;
        System.out.println("a in the function overload after being altered: " + a);
    }

    public void overload(final byte a){
        System.out.println("overload(byte)");
        System.out.println("cannot alter b due to having it as a constant.");
    }

    public void overload(final int... a){
        System.out.println("overload(int[])");
        for (int i = 0; i < a.length; i++) {
            a[i] *= 10;
        }
        System.out.print("c(vararg) in function overload after being altered: " );
        for (int i : a) {
            System.out.print(i + ", ");
        }
        System.out.println();
    }

    public int fact(int a){
        if (a==0){System.out.println("call: 0");return 1;}
        System.out.println("call: " + a);
        return a * fact(a-1);
    }

    public static void main(String[] args) {
        Method m = new Method();
        int a = 10;
        System.out.println("a before is " + a);
        m.overload(a);
        System.out.println("a after is " + a);
        byte b = 10;
        System.out.println("b before is explicit (byte) " + b);
        m.overload(b);
        System.out.println("b after is " + b);
        final int[] c = {10, 20, 30, 40};
        System.out.println("c before is 10, 20, 30, 40");
        m.overload(c);
        System.out.print("c after is ");
        for (int i : c) {
            System.out.print(i + ", ");
        }
        System.out.println();
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number to get its factorial: ");
        int d = sc.nextInt();
        d = m.fact(d);
        System.out.println("Factorial is " + d);
    }
}
