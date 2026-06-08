import javax.swing.*;

public class FuelCost {
    public static void main(String[] args){

        // prompt user litres
        String litresInput = JOptionPane.showInputDialog("Enter litres bought : ");
        double litres = Double.parseDouble(litresInput);
        // prompt user petrol price per litre
        String petrolPriceInput = JOptionPane.showInputDialog("Enter petrol price per litre : ");
        double petrolPrice = Double.parseDouble(petrolPriceInput);

        double total = litres * petrolPrice;
        double discount = total * 0.05;
        double discountedTotal = total - discount;

        System.out.println("FUEL PURCHASE SUMMARY");


        if (total > 500){
            System.out.println("Litres bought: " + litres);
            System.out.println("Price per litre: R" + petrolPrice);
            System.out.println("Total before discount: R" + total);
            System.out.println("Discount: R" + discount);
            System.out.println("Final amount to pay: R" + discountedTotal);
        } else {
            System.out.println("Litres bought: " + litres);
            System.out.println("Price per litre: R" + petrolPrice);
            System.out.println("Final amount to pay: R" + total);
        }

    }
}
