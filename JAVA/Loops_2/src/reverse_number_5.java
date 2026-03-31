import java.util.*;
public class reverse_number_5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number: ");
        int num = sc.nextInt();

        int finalNumber = 0;
        while (num > 0) {
            int lastDigit = num % 10;
            finalNumber = (finalNumber * 10) + lastDigit;   //or System.out.print(lastDigit);
            num = num / 10;
        }

        System.out.println("The reverse of the given number is: "+finalNumber);
    }
}
