package exercise2.model;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class DNITest {

    @ParameterizedTest
    @CsvSource({
            "12345678, Z",
            "87654321, X",
            "00000000, T",
            "99999999, R",
            "11111111, H",
            "22222222, J",
            "33333333, P",
            "44444444, A",
            "55555555, K",
            "66666666, Q",
            "77777777, B",
            "88888888, Y",
    })

    void testCalculateDNILetter(int dniNumber, char expectedLetter) {
        char actualLetter = DNI.calculateDNILetter(dniNumber);
        assertEquals(expectedLetter, actualLetter, "Calculated letter doesn't match expected letter for number: " + dniNumber);

        System.out.println("Testing DNI: " + dniNumber + " expected: " + expectedLetter);
    }


    @ParameterizedTest
    @CsvSource({
        "-1",
        "100000000"
    })
    void testCalculateDNILetter_InvalidInput(int invalidDNINumber) {
        try {
            DNI.calculateDNILetter(invalidDNINumber);
        } catch (IllegalArgumentException e) {
            assertEquals("DNI number must be between 0 and 99999999", e.getMessage());
        }
    }


}
