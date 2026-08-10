import java.util.Scanner;

public class program8 {
    public static void main(String[] args) {
        Scanner Sc = new Scanner(System.in);
        int[] arr = new int[5];
        System.out.println("Enter five element:");
        for (int i = 0; i < 5; i++) {
            arr[i] = Sc.nextInt();
        }

        for (int i = 0; i < 5; i++) {

            System.out.println(arr[i] + " ");

        }

        // enhanced for-eachloop

        System.out.println("Enhanced for each loop:");

        for (int var : arr) {
            System.out.println(var);
        }

        Sc.close();

    }

}
