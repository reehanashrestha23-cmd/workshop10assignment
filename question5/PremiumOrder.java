package question5;


/**
 * Write a description of class PremiumOrder here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class PremiumOrder extends Order
{
    public PremiumOrder(int orderId, String customerName, double amount)
    {
        super(orderId, customerName, amount);
    }

    public double calculateFinalAmount()
    {
        return super.calculateFinalAmount();
    }

    public double calculateFinalAmount(double discountAmount)
    {
        return super.calculateFinalAmount() - discountAmount;
    }
}