public class AssignmentOperator {

    public static void main(String[] args) {

        int a = 10;
        int b = 5;

       System.out.println("Addition Assignment: " + (a+=b));

       System.out.println("Subtraction Assignment: " + (a-=b));

       System.out.println("Multiplication Assignment: " + (a*=b));

       System.out.println("Division Assignment: " + (a/=b));

       System.out.println("Modulus Assignment: " + (a%=b));
    }
}