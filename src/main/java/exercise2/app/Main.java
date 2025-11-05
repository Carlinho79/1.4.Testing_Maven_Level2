package exercise2.app;

import exercise2.model.DNI;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        System.out.println("DNI Letter Calculator");
        System.out.println("---------------------");
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a DNI number without letter (0 - 99999999): ");
        int number = sc.nextInt();
        char letter = DNI.calculateDNILetter(number);
        System.out.println("The letter for DNI number " + number + " is: " + letter);
    }
}
