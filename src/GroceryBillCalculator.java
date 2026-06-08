
import java.util.Scanner;
public class GroceryBillCalculator {
    public static void main(String[] args){
        //variables
        //fixed discount
        final double discountRate = 0.15;
        double overallTotal = 0;
        double discount = 0;
        double discountedTotal;
        double finalAmount;


        // get num items
        Scanner input = new Scanner(System.in);
        System.out.print("Enter number of items: ");
        int numItems = input.nextInt();


        for (int i = 1 ; i <= numItems ; i++  ){

            // get quantity
            System.out.print("Enter quantity of item "+ i + ": ");
            int numQuantity = input.nextInt();

            //get price per item
            System.out.print("Enter price of item " + i + ": ");
            double priceItem = input.nextDouble();

            //get subtotal
            double subtotal = numQuantity * priceItem;

            //Print subtotal
            System.out.println("Subtotal for item "+ i + ": R" + subtotal);

            // Get overall total

            overallTotal = overallTotal + subtotal;

        }

        // print total before discount
        System.out.println("Total before discount: R"+ overallTotal);

        //apply discount if total > 500
        if (overallTotal > 500){
            discount = overallTotal * discountRate;
            discountedTotal = overallTotal - discount;

            System.out.println("Discount applied: "+ discount);
            System.out.println("Final amount payable: R"+ discountedTotal);
        }else{
            System.out.println("Final amount payable: R" + overallTotal);
        }




        input.close();
    }
}
