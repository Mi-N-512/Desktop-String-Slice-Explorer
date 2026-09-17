/* Contributor exercise 1 of string manipulation exercises
 



LOOK AT NOTES on this pg




 */
package gr116exercise1stringmanupulationex;
import javax.swing.*;
/**
 *
 * @author Contributor
 */
public class Gr116Exercise1stringmanupulationex {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        
String humpty = "";
humpty = JOptionPane.showInputDialog("Enter a sentence");

char let = ' ';

int pos =0;

 String bit1= "";
  String bit2= "";
  
  
        //.indexOf() // gives you the number of a word oppisite of char at
        //.charAt() // method that will return a value non-static (needs to be attached to a class or variable
        //.substring() //takes pices of actual string
        
 let = humpty.charAt(5); //letter 6
        System.out.println(let);      
        
        
        pos = humpty.indexOf("Hello"); // will only find hello
        System.out.println(pos);
        
        bit1 = humpty.substring(3);
        bit2 = humpty.substring(1,2);
        
        
        
        System.out.println(bit1);
        System.out.println(bit2);
        
        
        
        
        
        
        
        
    }
    
}
