import java.util.Scanner;
public class LibraryTracker {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);

        //variables
        int booksBorrowed;
        int totalBooks = 0;

        //loop for 7 days

        for (int day = 1 ; day <= 7 ; day++){

            //Get number of books borrowed
            System.out.print("Enter number of books borrowed on day "+ day + ": ");
            booksBorrowed = input.nextInt();

            // get total number of books borrowed
            totalBooks = totalBooks + booksBorrowed;

        }

        //print results

        System.out.println("--------LIBRARY TRACKER--------");
        System.out.println(" ");
        System.out.println("Total number of books borrowed: " + totalBooks);
        System.out.println("GREAT JOB! - KEEP UP THE GOOD WORK");


        input.close();
    }
}
