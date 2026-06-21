import java.util.Scanner;

public class practice3 {

    public static void main(String[] args) {
 
        Scanner sc = new Scanner(System.in);

        // to lower case.
    //String name = ("    DIVYA    ");
   // System.out.println(name.toLowerCase());
      
     // to replace space into underscore

     String text = (" HELLO GUYS THIS IS DIVYA");
     System.out.println( text.replace(" ", "_"));
    
     // to custom a name.

    // System.out.println("whats your name");
     //String name = sc.nextLine();

     //System.out.println(" dear "+ name +" thanks alot");

     // to detect double nd triple spaces.
     String myString = " this string contains double  and   triple spaces";
     System.out.println(myString.indexOf("  "));
    System.out.println(myString.indexOf("   "));

    // escape string
     
    String myletter = " dear harry, \n\t this java course is nice. \n \tthanks";
    System.out.println(myletter);


     sc.close();




    }
}