package Question3_Facade.Bookstore_SubSystem;

public class Cafe
{
    public void orderCoffee(String coffeeType)
    {
        System.out.println("Ordering a cup of " + coffeeType + ".");
    }

    public void orderSnack(String snackType)
    {
        System.out.println("Ordering a " + snackType + ".");
    }

    public void tableReservation(int tableNumber)
    {
        System.out.println("Setting table reservation at table number " + tableNumber + ".");
    }

    public void cleanTable(int tableNumber)
    {
        System.out.println("Cleaning table number " + tableNumber + ".");
    }

    public void payBill(double amount)
    {
        System.out.println("Paying the cafe bill of $" + amount + ".");
    }
}
