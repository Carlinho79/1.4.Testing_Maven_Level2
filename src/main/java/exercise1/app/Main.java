package exercise1.app;

import exercise1.model.Library;


public class Main {
    public static void main(String[] args) {
        Library library = new Library();
        library.addBook("Cien años de soledad");
        library.addBook("El Aleph");
        library.addBook("Pedro Páramo");

        System.out.println("WELCOME TO THE LIBRARY");
        System.out.println("------------------------");
        System.out.println("Current books in the library:");
        library.getBooks().forEach(System.out::println);
    }
}
