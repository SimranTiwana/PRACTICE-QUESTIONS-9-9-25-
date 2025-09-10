/*Create a program to calculate the profit and loss in number and
 percentage based on the cost price of INR 129 and the selling price of INR 191. 
Hint => 
Use a single print statement to display multiline text and variables.
Profit = selling price - cost price
Profit Percentage = profit / cost price * 100
The Cost Price is INR ___ and Selling Price is INR ___
The Profit is INR ___ and the Profit Percentage is ___

*/
import java.util.*;
public class Ques4{
    public static void main(String[] args){
        int cost = 129;
        int sell = 191;
        int profit = sell - cost;
        System.out.println(profit);
        double profit_per = (profit / (double) cost) * 100;
        System.out.println(" The cost price is INR "+cost+" and selling price is INR "+sell+" .Profit is INR "+profit+" and the profit percentage is "+ profit_per+"%");
    }
}