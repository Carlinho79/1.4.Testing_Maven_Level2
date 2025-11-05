package exercise2.model;

public class DNI {
    private static final String LETTERS = "TRWAGMYFPDXBNJZSQVHLCKE";

    public static char calculateDNILetter(int dniNumber) {
        if (dniNumber < 0 || dniNumber > 99999999) {
            throw new IllegalArgumentException("DNI number must be between 0 and 99999999");
        }
        int result = dniNumber % 23;
        return LETTERS.charAt(result);
    }
}
