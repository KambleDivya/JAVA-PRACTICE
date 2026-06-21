import java.util.Scanner;

public class pass_or_fail {
    public static void main(String[] args) {
      Scanner sc = new Scanner(System.in);

      System.out.println("enter your subject 1 marks");
     byte a = sc.nextByte();

      System.out.println("enter your 2nd subject marks");
      byte b = sc.nextByte();
       
      System.out.println("enter your 3rd subject marks");
      byte c = sc.nextByte();

      // calculate the percentage
      float percentage = (a + b + c) / 3.0f;
      System.out.println(percentage);

    // if pass or fail

    if(percentage >= 40 && a> 33 && b>33 && c>33){
             System.out.println("congratulations you are pass in your examination");
    }          
        else{
             System.out.println(" you are fail in your examination try next time");         
  }

  sc.close();


}
}
