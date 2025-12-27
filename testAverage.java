/* 
  
  Ashley Palmer
  June 2025
  Chapter 2-10
*/
import java.util.*;

public class testAverage{
    //Definesconsole of source of input
   static Scanner console = new Scanner (System.in);
    
   public static void main(String[] args)
   {
      // declare variables
      double score1;
      double score2;
      double score3;
      double average;
      
      // Displays the user prompt and accepts input from console.
      System.out.print("Enter the first score: ");
      score1 = console.nextInt();
      System.out.print("Enter the second score: ");
      score2 = console.nextInt();
      System.out.print("Enter the third score: ");
      score3 = console.nextInt();
   
   
      //statements
      average = (score1 + score2 + score3)/3;
         
      System.out.println("First Score: " + score1);
      System.out.println("Second Score: " + score2);
      System.out.println("Third Score: " + score3);
      System.out.println("Average: " + average);
   
   
   
   }
}