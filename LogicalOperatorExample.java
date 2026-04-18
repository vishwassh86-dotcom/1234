
public class LogicalOperatorExample {

    public static void main(String[] args) {
        int a = 10;
        int b = 5;

        // Logical AND (&&)
        if (a > 5 && b > 2) {
            System.out.println("Both conditions are true (AND)");
        }

        // Logical OR (||)
        if (a > 5 || b > 10) {
            System.out.println("At least one condition is true (OR)");
        }

        // Logical NOT (!)
        if (!(a < 5)) {
            System.out.println("Condition is false, so NOT makes it true");
        }
    }
}
