class AgeException extends Exception {          // user-defined exception
    AgeException(String msg) { super(msg); }
}
public class ExceptionDemo {
    static void checkAge(int age) throws AgeException {
        if (age < 18) throw new AgeException("Not eligible to vote");
        System.out.println("Eligible to vote");
    }
    public static void main(String[] args) {
        try {
            int a = 10 / 0;                      // ArithmeticException
        } catch (ArithmeticException e) {
            System.out.println("Caught: " + e.getMessage());
        } finally {
            System.out.println("finally always runs");
        }
        try {
            checkAge(15);
        } catch (AgeException e) {
            System.out.println("Caught: " + e.getMessage());
        }
    }
}
