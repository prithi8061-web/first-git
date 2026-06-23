class AgeException extends Exception {
    AgeException(String message) {
        super(message);
    }
}

public class Eligible1 {
    static void checkAge(int age) throws AgeException {
        if (age < 18) {
            throw new AgeException("Not Eligible to Vote");
        } else {
            System.out.println("Eligible to Vote");
        }
    }

    public static void main(String[] args) {
        try {
            checkAge(16);
        } catch (AgeException e) {
            System.out.println(e.getMessage());
        }
    }
}