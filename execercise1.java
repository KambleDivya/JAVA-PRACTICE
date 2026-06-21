import java.util.Scanner;

public class execercise1 {
    
        public static void main(String[] args) {
            
    Scanner sc =  new Scanner(System.in);

            System.out.println("Subject 1 ");
            int a = sc.nextInt();
            
            System.out.println("Subject 2");
            int b = sc.nextInt();

            System.out.println("Subject 3");
            int c = sc.nextInt();
            
            System.out.println("Subject 4");
            int d = sc.nextInt();

            System.out.println("Subject 5");
            int e = sc.nextInt();
            
            System.out.println("subject 6");
            int f = sc.nextInt();
        
            // calculate the total percentage of given student.
            int total = a + b+c+d+e;
            double percentage = (total / 600.0) * 100;

            //display result.
            System.out.println("Total maarks =" +total+ "out of 500");
            System.out.println("percentage = "+ percentage + "%");

            sc.close();

           

        }
    }