public class if_elseif {
    public static void main(String[] args) {

        int a = 20;
        int b = 10;

        if (a > b) {
            System.out.println("A is greater");
        }
        else if (a < b) {
            System.out.println("A is smaller");
        }
        else {
            System.out.println("Both numbers are equal");
        }
    }
}