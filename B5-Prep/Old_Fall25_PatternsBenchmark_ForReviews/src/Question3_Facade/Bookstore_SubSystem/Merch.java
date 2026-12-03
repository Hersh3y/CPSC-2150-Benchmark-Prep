package Question3_Facade.Bookstore_SubSystem;

public class Merch
{
    public void orderMerchandise(String merchType)
    {
        System.out.println("Ordering merchandise: " + merchType + ".");
    }

    public void reserveMerchandise(String merchType)
    {
        System.out.println("Reserving merchandise: " + merchType + ".");
    }

    public void payForMerchandise(String merchType, double amount)
    {
        System.out.println("Paying $" + amount + " for merchandise: " + merchType + ".");
    }

    public void giftWrapMerchandise(String merchType)
    {
        System.out.println("Gift wrapping merchandise: " + merchType + ".");
    }
}
