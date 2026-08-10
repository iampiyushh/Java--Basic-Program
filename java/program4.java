
// Q.3 WAP Find whether a number is Even or Odd using an if-else statement
import java.util.Scanner;

public class program4 {
    public static void main(String[] args) {

        System.out.println("Enter a number:");
        Scanner Sc = new Scanner(System.in);
        int num = Sc.nextInt();

        if (num % 2 == 0) {
            System.out.println("is even.");
        } else {

            System.out.print("is odd");
          Sc.close();
        }

    }

}
