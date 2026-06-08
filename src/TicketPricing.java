import javax.swing.JOptionPane;
public class TicketPricing {
    public static void main(String[] args){
        // variables
        String category;
        //GET USER AGE
        String ageInput = JOptionPane.showInputDialog("Enter your age: ");
        int age = Integer.parseInt(ageInput); // string to integer

        //GET CATEGORY
        if (age < 13 ){
            category = "Child Ticket"; // under 13
        } else if (age <= 59) {
            category = "Adult Ticket"; // age 13–59
        } else {
            category = "Senior Ticket"; // age 60 and above
        }

        //PRINT TICKET

        System.out.println("--------TICKET--------");
        System.out.println("AGE \t\t CATEGORY");
        System.out.println(age + "\t\t\t" + category);

    }

}
