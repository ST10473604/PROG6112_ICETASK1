/**
 * @author tiastamboul
 * PROG6112 - ICE TASK 1
 * Learning Unit: Advanced Array Concept
 * Question 2:
 * 
 */

package Question2;

public class Student_Report extends Student {
    double finalResult = 0;

    //Constructor:
    public Student_Report(int studentNumber, double testResult, double assignmentResult, double examResult) {
        super(studentNumber, testResult, assignmentResult, examResult);
    }
    
    //Method to calculate the results:
    @Override
    public void print_report() {  
   double testResult = this.testResult * 0.25; 
   double assignmentResult = this.assignmentResult * 0.25;
   double examResult = this.examResult * 0.50;
   
   double finalResult = testResult + assignmentResult + examResult;
                        
    
    //Displays the student report
        System.out.println("STUDENT REPORT");
        System.out.println();
        System.out.println("*********************************************");
        System.out.println("STUDENT NUMBER: " + studentNumber);
        System.out.println("TEST WEIGHTING: " + testResult);
        System.out.println("ASSIGNMENT WEIGHTING: " + assignmentResult);
        System.out.println("EXAM WEIGHTING: " + examResult);
        System.out.println("FINAL RESULT: " + finalResult);
        System.out.println("*********************************************");
    }
    

}
