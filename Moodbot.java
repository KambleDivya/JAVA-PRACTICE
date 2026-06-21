import java.util.Scanner;
public class Moodbot {
    
    public static void main(String[] args) {
        
        System.out.println("Hey coder how you feeling today??");
        Scanner sc =  new Scanner(System.in);

        String mood = sc.nextLine().toLowerCase();

        switch (mood) {
            case "happy": 
                 System.out.println("Yay! keep that energy. debugs fear you");
                break;

            case "tired":
            System.out.println("Coffee. Nap. Repeat");
            break;
            
            case "sressed":
            System.out.println("Take a break - even your computer needs rest");
            break;

            case "motivated":
            System.out.println("Run that code and your life goals toghether");
            break;
        
            default:
            System.out.println("hummm... sounds like a perfect mood to learn something new!");
              break;
        }
   sc.close();

    }
}
