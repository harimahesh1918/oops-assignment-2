
class DivisionByZeroException extends Exception {
    public DivisionByZeroException(String message) {
        super(message);
    }
}


public class Throw{
    public static void main(String[] args) {
        int numerator = 10;
        int denominator = 0; 

        try {
            if (denominator == 0) {
                throw new DivisionByZeroException("Error: Division by Zero is not allowed!");
            }
            int result = numerator / denominator;
            System.out.println("Result = " + result);
        } catch (DivisionByZeroException e) {
            System.out.println("Caught Exception: " + e.getMessage());
        }

        System.out.println("Program continues after exception handling...");
        System.out.println("HARIKARAMUTHUKUMAR 2117240070103");
    }
}
