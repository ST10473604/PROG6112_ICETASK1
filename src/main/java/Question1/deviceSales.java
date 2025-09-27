/**
 * @author tiastamboul
 * PROG6112 - ICE TASK 1
 * Learning Unit: Advanced Array Concept
 * Question 1:
 * 
 * (Past Paper - 2018)
 */

package Question1;

public class deviceSales {

    public static void main(String[] args) {
        
        //Declaraction and Population of 2D Array:
       int monthlyTotal = 0;
       int [] monthlyTotals = new int [3];
        
        int [] [] phoneSales = {{30, 15, 35, 80},
                                {20, 25, 30, 75},
                                {25, 11, 32, 68}};
        
        String [] phoneNames = { "IPhone 7", "Samsung S8", "Huawei Mate 10"};
        int max = 0;
        int min = phoneSales [0][0];
        
        System.out.println("**********************************************************************");
        System.out.println("TOP CELL PHONE SALES REPORT - 2018");
        System.out.println("**********************************************************************");
        System.out.println("\t\tJAN\t" + "\tFEB\t" + "\tMAR\t" + "\tTOTAL"); 
        System.out.println("**********************************************************************");
        
        //Display array:
        for(int row = 0; row<phoneSales.length;row++){
            System.out.print(phoneNames[row]);
        
        for (int col=0; col<phoneSales[0].length;col++){
            System.out.print("\t" + phoneSales[row][col] + "\t" );
        }           
        System.out.println("");
        }
        
        //Method to calculate the monthly total :
        System.out.println("**********************************************************************");
        for(int col = 0; col<3; col++){
            for (int row = 0; row<phoneSales.length;row++){
             monthlyTotal += phoneSales[row][col];   
            }
            monthlyTotals [col] = monthlyTotal;
            monthlyTotal = 0;
    }
        System.out.print("Monthly Totals");
        for(int x = 0; x<monthlyTotals.length; ++x){
            
        System.out.print("\t" + monthlyTotals[x] + "\t");  
        
        }
       
    }
        
    }
    

