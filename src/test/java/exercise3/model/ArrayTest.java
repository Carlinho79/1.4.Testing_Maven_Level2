package exercise3.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class ArrayTest {

    @Test
    void testThrowArrayIndexOutOfBoundsException() {
        assertThrows(ArrayIndexOutOfBoundsException.class,
                Array::getElementOutOfBounds,
                "The method should throw ArrayIndexOutOfBoundsException");
    }
}
