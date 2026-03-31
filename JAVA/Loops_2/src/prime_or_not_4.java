import java.util.*;
public class prime_or_not_4 {
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.print("Prime Checker: ");
        int num = sc.nextInt();

        boolean flag = true;
        if(num <= 1){
            flag = false;
        }
        else {
            for (int i = 2; i <= num - 1; i++) { //This loop will work for n-2 times
                //for (int i = 2; i <= Math.sqrt(n); i++) , this will work root n times (better)
                if (num % i == 0) {
                    flag = false;
                    break;
                }
            }
        }
        if(flag) {
            System.out.println(num + " is a prime number.");
        }
        else{
            System.out.println(num + " is a not prime number.");
        }
    }
}
