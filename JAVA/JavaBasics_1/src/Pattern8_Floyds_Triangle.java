import java.util.*;
public class Pattern8_Floyds_Triangle
{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter: ");
        int a = sc.nextInt();
        int num=1;
        for(int i=1;i<=a;i++)
        {
            for(int j=1;j<=i;j++)
            {
                System.out.print(num +" ");
                num++;
            }
            System.out.println();
        }
    }
}
