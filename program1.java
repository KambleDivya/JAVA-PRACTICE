import java.util.Scanner;

public class program1 {
    // java ptogram to add three numbers
    
    public static void main(String[] args) {
        Scanner sc  = new Scanner(System.in);

        System.out.println("Enter first number");
    int num1 = sc.nextInt();

        System.out.println("Enter second number");
             int num2 = sc.nextInt();

        System.out.println("Enter third numer");
          int num3 = sc.nextInt();

        //add the numbers
          int sum = num1 + num2 + num3;

        //displaying result
        System.out.println("The sum of all three numbers is:" + sum);

        sc.close();

    }
}
