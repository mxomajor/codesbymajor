import java.util.Scanner;
public class DiscountSimulator {
    public static void main(String[] args){

        Scanner input = new Scanner(System.in);
        //Variables

        double price;
        double totalCost = 0;
        double discount = 0;
        double finalAmount;

        //get number of items

        System.out.print("Enter number of items: ");
        int numItem = input.nextInt();

        //loop for input price for each item

        for (int item = 1 ; item <= numItem ; item++){
            //get price per item
            System.out.print("Enter price of item " + item + ": R");
            price = input.nextDouble();
            //get total cost
            totalCost = totalCost + price;
        }

        //apply discount to total cost

        if (totalCost >= 500){
            discount = totalCost * 0.10; // 10 % discount
        } else if (totalCost >= 200 ) {
            discount = totalCost * 0.05; // 5% discount
        } else {
            discount = 0;
        }

        //Get final payable amount
        finalAmount = totalCost - discount;

        //Print results
        System.out.println(" ");
        System.out.println("--------DISCOUNT SIMULATOR--------");
        System.out.println("Total before discount: R"+ totalCost );
        System.out.println("Discount applied: R"+ discount);
        System.out.println("Final amount: R" + finalAmount);

        input.close();
    }
}
