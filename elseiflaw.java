import java.util.Scanner;

public class elseiflaw {

    public static void main(String[] args) {
        /* 
        System.out.println("what is your age?");
        Scanner sc = new Scanner(System.in);
        int age;
         age = sc.nextInt();

        if(age>56){
            System.out.println("you are eligibale to apply for this role");
        }
         else if(age>46){
            System.out.println("you can apply this role with your experience certificate");
         }
         else if(age>20){
            System.out.println("you can only apply for internship");
         }
         else{
            System.out.println("you are not eligible\n thankyou for appying\n try next time");
         }
            */

        System.out.println("what is your age?");
        Scanner sc = new Scanner(System.in);
        int age;
        age = sc.nextInt();
         
            switch (age) {
                case 18:
                    System.out.println("you are an adult now ");
                    break;

                case 23:
                System.out.println("you need to get a job");
                break;
                
                case 60:
                System.out.println("you retired now");
                break;
            
                default:
                System.out.println("enjoy your life");
                    break;
            }

         sc.close();
    }
}