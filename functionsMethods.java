import java.util.Scanner;

public class functionsMethods {

    // public static int calculateSum(int a, int b){
    //     int sum = a+b;
    //     return sum;
    // }
    // public static void main(String[] args) {

    //     System.out.println("ENTER TWO NUMBERS");
    //     Scanner sc = new Scanner(System.in);

    //     int a = sc.nextInt();
    //     int b = sc.nextInt();

    //     int sum = calculateSum(a, b);
    //     System.out.println("the sum of two given number is.." + sum);

    
    // public static int calculateProduct(int a, int b){
    //    return a*b;
    // }
    // public static void main(String[] args) {

    //     System.out.println("ENTER TWO NUMBERS");
    //     Scanner sc = new Scanner(System.in);

    //     int a = sc.nextInt();
    //     int b = sc.nextInt();

    //     System.out.println("the product of two given number is.." + calculateProduct(a, b) );

    
    public static int printFactorial(int n){
        if (n<0) {
             System.out.println(" invalid number");
            
        }
        

            int factorial = 1;

            for(int i=n; i>=1; i--){
                factorial = factorial*1;
            }
            System.out.println(factorial);
            return n;
            
    }
    public static void main(String[] args) {

        System.out.println("ENTER A NUMBER");
        Scanner sc = new Scanner(System.in);
        
        int n = sc.nextInt();

       printFactorial(n);
        
    }
}
