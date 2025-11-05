package exercise3.app;

import exercise3.model.Array;

public class Main {
    public static void main(String[] args) {
        try {
            Array.getElementOutOfBounds();
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Caught an ArrayIndexOutOfBoundsException: " + e.getMessage());
        }
    }
}
