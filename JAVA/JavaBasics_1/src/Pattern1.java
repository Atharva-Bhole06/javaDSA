import java.util.*;
public class Pattern1{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number of rows: ");
        int a = sc.nextInt();
        System.out.print("Enter the number of stars in a row: ");
        int b = sc.nextInt();

        for(int i=1;i<=a;i++)
        {
            for(int j=1;j<=b;j++){
                System.out.print("*");
            }
            System.out.println(" ");
        }
        sc.close();
    }
}

