import java.util.*;
public class sum {
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the Number: ");
        int a = sc.nextInt();
        int sum = 0;
        for(int i=1;i<=a;i++)
        {
            System.out.println(i);
            sum = sum + i;
        }
        System.out.println("Total of above numbers is "+sum);
    }
}
