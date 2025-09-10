public class Ques5 {
    public static void main(String[] args) {
        int total = 14;
        int students = 3;

        int each = total / students;   // division operator
        int remaining = total % students; // modulus operator

        System.out.println("The Pen Per Student is "+each+" and the remaining pen not distributed is "+remaining);

    }
}
