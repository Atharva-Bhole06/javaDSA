/*
import java.util.*;
public class sumFirst_nNatural_3 {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the Number:");
        int n=sc.nextInt();
        int sum =(n*(n+1))/2;

        //for (n(n+1))/2 Java does not allow multiplication without an operator.
        //reason- n(n + 1) looks like a function call to Java

        System.out.println("The sum of first n Natural number is "+ sum);
  }
}
*/

//using loop
import java.util.*;
public class sumFirst_nNatural_3 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the Number:");
        int n=sc.nextInt();
        int i=1;
        int add =0;
        while(i<=n)
        {
            add = add +i;
            i++;
        }
        System.out.println("The sum of first "+n+" Natural number is "+ add);
    }
}
