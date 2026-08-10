import java.util.Scanner;

public class program11 {
    public static void main(String[] args) {
        Scanner Sc = new Scanner(System.in);
        int a[][] = new int[2][2];
        int b[][] = new int[2][2];
        int c[][] = new int[2][2];
        System.out.println("Enter First Matrix");
        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < 2; j++)

            {

                a[i][j] = Sc.nextInt();

            }

        }
        System.out.println("Enter Second Matrix");
        for(int i=0;i<2;i++)
        {
            for(int j=0;j<2;j++)
            {
                b[i][j] = Sc.nextInt();
            }
        }
 for(int i=0; i<2; i++)
 {
    for(int j=0;j<2;j++)

    {
        c[i][j]=0;
        for (int k=0;k<2;k++)
        {
            c[i][j]+= a[i][k]*b[k][j];
        }
    }
 }

 System.out.println("Result");
 for(int i=0; i<2; i++)
 {
    for(int j=0;j<2; j++)
    {
        System.out.println(c[i][j]+"");
    }
 }
 System.out.println();


        Sc.close();

    }

}
