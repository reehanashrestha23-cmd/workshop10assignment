package question5;


/**
 * Write a description of class OrderApp here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class OrderApp
{
    public static void main(String[] args)
    {
        System.out.println("========== E-Commerce Order System ==========\n");
        
        NormalOrder order1 = new NormalOrder(1001, "Amit Kumar", 2500.75);
        System.out.println("Normal Order 1:");
        System.out.println(order1.toString());
        System.out.println("Final Amount: Rs." + order1.calculateFinalAmount());
        System.out.println();
        
        NormalOrder order2 = new NormalOrder(1002, "Priya Singh", 4500.50);
        System.out.println("Normal Order 2 (with discount):");
        System.out.println(order2.toString());
        System.out.println("Final Amount (with Rs.300 discount): Rs." + order2.calculateFinalAmount(300.0));
        System.out.println();
        
        PremiumOrder order3 = new PremiumOrder(2001, "Rajesh Patel", 12000.00);
        System.out.println("Premium Order 1:");
        System.out.println(order3.toString());
        System.out.println("Final Amount: Rs." + order3.calculateFinalAmount());
        System.out.println();
        
        PremiumOrder order4 = new PremiumOrder(2002, "Anita Desai", 7500.25);
        System.out.println("Premium Order 2 (with discount):");
        System.out.println(order4.toString());
        System.out.println("Final Amount (with Rs.750 discount): Rs." + order4.calculateFinalAmount(750.0));
        System.out.println();
        
        System.out.println("========== Invoice Summary ==========");
        System.out.println("Total Orders Processed: 4");
        System.out.println("Normal Orders: 2");
        System.out.println("Premium Orders: 2");
    }
}