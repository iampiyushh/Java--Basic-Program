import java.util.Scanner;

public class program5 {

    public static void main(String[] args) {
        Scanner Sc = new Scanner(System.in);

        System.out.println("Enter first number:");
        int a = Sc.nextInt();
        System.out.println("ENter Second number:");
        int b = Sc.nextInt();
        System.out.println("Enter Third number:");
        int c = Sc.nextInt();

        if (a >= b && a >= c)
            System.out.println("A Is Largest:" + a);
        else if (b >= a && b >= c)
            System.out.println("B is largest:" + b);
        else
            System.out.println("C is larger:" + c);

        Sc.close();

    }

}
