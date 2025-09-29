
package crickettest;
import java.util.Scanner; 
 

public class CricketTest {

    
    public static void main(String[] args) {
        
        Scanner scan = new Scanner(System.in);
        
        //Main interface
        System.out.println("SA Cricketer Application");
        System.out.println("----------------------------------------------------");
        
        
        //array for loop to calcuate how many cricketrs you want and display them 
        System.out.println("Enter the number of Cricketers? ");
        
        int numCricketers = scan.nextInt();
        scan.nextLine();
        String[] Cricketer = new String[numCricketers];
        
        for (int i = 0; i < numCricketers; i++) {
            System.out.print("Enter Cricketer " + (i + 1) + ": ");
            Cricketer[i] = scan.nextLine();
        }
        
        //another for loop array to enter the fields
        System.out.println("");
        System.out.print("Enter the number of Fields ");
        
        int numFields = scan.nextInt();
        scan.nextLine();
        String[] Fields = new String[numFields];
        
        for (int i = 0; i < numFields; i++) {
            System.out.print("Enter Fields " + (i + 1) + ": ");
            Fields[i] = scan.nextLine();
        }
        
        //2d array to store score and assign them to the cricketers on the fields
        int[][] scores = new int[numCricketers][numFields];
        
        
        // Ask for the scores
        System.out.println("----------------------------------------------------");
        System.out.println("Score per cricketer");
        System.out.println("----------------------------------------------------");
        
        //asks the user to enter the runs and displays each cricketer and field for the index of the array
        for (int i = 0; i < numCricketers; i++) {
            for (int j = 0; j < numFields; j++) {
                System.out.print("Enter runs scored by " + Cricketer[i] + " at " + Fields[j] + ": ");
                scores[i][j] = scan.nextInt();
            }
        }

        
        
        System.out.println("----------------------------------------------------");
        System.out.println("Run Score Report");
        System.out.println("----------------------------------------------------");
        
        // Display the results
        for (int j = 0; j < numFields; j++) {
            for (int i = 0; i < numCricketers; i++) {
                System.out.println("Enter runs scored by " + Cricketer[i] + " at " + Fields[j] + ": " + scores[i][j]);
            }
        }
        
        System.out.println("----------------------------------------------------");
        System.out.println("Total Runs At the Stadiums");
        System.out.println("----------------------------------------------------");
        
        //calcuates the sum of the values by getting the index for cricketers and which field and then adding it to a total sum wich is fieldruns
        int[] FieldRuns = new int[numFields];
        for (int j = 0; j < numFields; j++) {
            int sum = 0;
            for (int i = 0; i < numCricketers; i++) {
                sum += scores[i][j];
            }
            FieldRuns[j] = sum;
        }
         
        //Output
        for (int j = 0; j < numFields; j++) {
            System.out.println(Fields[j] + ": " + FieldRuns[j]);
        }
        
        //uses bubblesort and maxindex as a variable to see which number is the highest in the array
        int maxIndex = 0;
        int maxRuns = FieldRuns[0];
        for (int j = 1; j < numFields; j++) {
            if (FieldRuns[j] > maxRuns) {
                maxRuns = FieldRuns[j];
                maxIndex = j;
            }
        }

        System.out.println("----------------------------------------------------");
        System.out.println("Stadium with most total runs: " + Fields[maxIndex]);
        System.out.println("----------------------------------------------------");
        
        //scanner close
        scan.close();
    }
    
}
