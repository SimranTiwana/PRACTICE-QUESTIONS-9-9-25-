import java.util.*;
public class Ques11{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println(" Enter value 1: ");
        float a = sc.nextFloat();
        System.out.println(" Enter value 2: ");
        float b = sc.nextFloat();
        float add = a+b;
        float sub = a-b;
        float mul = a*b;
        float div = a/b;
        System.out.println(" The addition, subtraction, multiplication and division value of 2 numbers A: "+a+" B: "+b+" with result for add is "+add+" subtract is "+sub+" divide is "+div+" multiply is "+mul);
    }
}