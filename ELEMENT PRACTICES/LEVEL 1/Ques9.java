import java.util.*;
public class Ques9{
    public static void main(String[] args){
        Scanner sc= new Scanner(System.in);
        System.out.println(" Enter the student fees: ");
        double fee  = sc.nextDouble();
        double discount = 0.1;
        double dis_amount = fee * discount;
        double dis_price = fee - dis_amount;

        System.out.println("The discount amount is INR "+dis_amount+" and final discounted fee is INR "+dis_price);
    }

}