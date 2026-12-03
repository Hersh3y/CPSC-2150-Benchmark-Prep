package Question3_Facade.Bookstore_SubSystem;

public class Textbooks
{
    public void orderTextbook(String title)
    {
        System.out.println("Ordering the textbook: " + title + ".");
    }

    public void reserveTextbook(String title)
    {
        System.out.println("Reserving the textbook: " + title + ".");
    }

    public void payForTextbook(String title, double amount)
    {
        System.out.println("Paying $" + amount + " for the textbook: " + title + ".");
    }

    public void confirmAdoption(String title)
    {
        System.out.println("Confirming adoption of the textbook: " + title + " for use in class.");
    }
}
