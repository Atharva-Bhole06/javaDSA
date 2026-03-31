import java.util.*;
public class incomeTax_1 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your Annual Income:");
        int income = sc.nextInt();
        if(income<=500000){
            System.out.println("0% tax,the final amount is "+income);
        }
        else if (income > 500000 && income <= 1000000) {
            System.out.println("20% tax,that will be "+(income*0.20));
        }
        else{
            System.out.println("30% tax,that will be "+(income*0.30));
        }
    }
}

