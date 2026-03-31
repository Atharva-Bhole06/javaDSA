import java.util.*;
public class Table {
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the Number For the Table: ");
        int num =sc.nextInt();
        for (int i=1;i<=10;i++)
        {
            int tab = num *i;
            System.out.println(num+" x "+i+"= "+tab);
        }
    }
}
