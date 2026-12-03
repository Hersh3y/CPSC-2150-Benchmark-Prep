package Question3_Facade.views;

import Question3_Facade.Bookstore.BookstoreFacade;

public class FacadeDriver
{
    public static void main(String[] args)
    {
        System.out.println("Welcome to the Bookstore!");
        System.out.println("------------------------");

        BookstoreFacade bookstore = new BookstoreFacade();

        System.out.println("\nRequesting a textbook:");
        bookstore.requestTextbook("Introduction to Algorithms", 120.00);

        System.out.println("\nRequesting merchandise:");
        bookstore.requestMerchandise("University Hoodie", 45.00);

        System.out.println("\nVisiting the cafe:");
        bookstore.visitCafe(5, "Cappuccino", "Blueberry Muffin", 8.50);
    }
}
