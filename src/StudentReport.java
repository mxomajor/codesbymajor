import javax.swing.*;

public class StudentReport {
    public static void main(String[] args){
        String students = JOptionPane.showInputDialog("How many students must be processed : ");
        int studentNum = Integer.parseInt(students);
        String subject = JOptionPane.showInputDialog("How many subjects each student has : ");
        int subjectNum = Integer.parseInt(subject);

        System.out.println("STUDENT REPORT");

        processStudent(studentNum , subjectNum );

        System.exit(0);

    }
    static void processStudent (int stuNum,int subNum){
        for (int i = 1 ; i <= stuNum ; i++){
            double totalMark = 0;
            System.out.print("Student "+ i );
            for (int j = 1 ; j <= subNum ; j++){
                String subjectMark = JOptionPane.showInputDialog("Enter student " + i + " marks for subject " + j + " : ");
                double subjectMarkNum = Double.parseDouble(subjectMark);
                totalMark += subjectMarkNum;
                System.out.print(" | " + subjectMarkNum );
            }
            System.out.println("");
            double studentAverage = totalMark / subNum;
            System.out.println("Student "+ i + " Total Marks: " + totalMark);
            System.out.println("Student "+ i + " Average Mark: " + studentAverage);
            if (studentAverage >= 50){
                System.out.println("Student "+ i + " Result: PASS");
            } else{
                System.out.println("Student "+ i + " Result: FAIL");

            }
            System.out.println("End Of Student "+ i + "'s Academic Record");
            System.out.println("");
            totalMark = 0;
            studentAverage = 0;
        }
    }
}
