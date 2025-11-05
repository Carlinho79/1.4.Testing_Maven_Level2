package exercise3.model;

public class Array {

    public static int getElementOutOfBounds() {
        int[] numbers = {1, 2, 3, 4, 5}; // Create an array with 5 elements
        return numbers[5]; // Intentionally we ask for an index that does not exist
    }
}
