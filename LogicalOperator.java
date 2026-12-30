public class LogicalOperator {

    public static void main(String[] args) {

        int a = 10;
        int b = 20;

       
        System.out.println("Logical AND: " + (a < b && a > 5));

      
        System.out.println("Logical OR: " + (a > b || a < 20));

        
        System.out.println("Logical NOT: " + !(a < b));

    }
}