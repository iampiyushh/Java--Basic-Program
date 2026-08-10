import java.util.Scanner;

public class program6 {
  public static void main(String[] args) {
    Scanner Sc = new Scanner(System.in);
    System.out.println("Enter  Day Number (1-7):");
    int Day = Sc.nextInt();

    switch (Day) {
      case 1:
        System.out.println("Monday");
        break;
      case 2:
        System.out.println("Tuesday");
        break;
      case 3:
        System.out.println("Wednesday");
        break;
      case 4:
        System.out.println("Thursday");
        break;
      case 5:
        System.out.println("Friday");
        break;
      case 6:
        System.out.println("Satuarday");
        break;
      case 7:
        System.out.println("sunday");

      default:
        System.out.println("Invalid day");
       
    }

    Sc.close();

  }

}
