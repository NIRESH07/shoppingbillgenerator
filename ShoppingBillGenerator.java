import java.util.Scanner;
public class ShoppingBillGenerator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of products: ");
        int n = sc.nextInt();
        double[] prices = new double[n];
        double totalBill = 0;
        System.out.println("Enter product prices:");
        for (int i = 0; i < n; i++)
        {
            prices[i] = sc.nextDouble();
            totalBill += prices[i];
        }
         double discount = 0;
        if (totalBill > 5000) 
        {discount = totalBill * 0.10; }
        double discountamt = totalBill - discount; 
        double gst = discountamt * 0.05;
        double finalAmount = discountamt + gst;
        System.out.println("Total Bill:" + totalBill);
        System.out.println("Discount:" + discount);
        System.out.println("Amount After Discount:" + discountamt);
        System.out.println("GST (5%): " + gst);
        System.out.println("Final Amount:" + finalAmount);
        sc.close();
    }
}