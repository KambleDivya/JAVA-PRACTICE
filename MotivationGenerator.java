import java.util.Random;

public class MotivationGenerator {

    public static void main(String[] args) {
        String[] Quotes = {
             " Keep going, you're doing better than you think!",
             "Every bug you fix is one step closer to mastery",
             "Small progress is still a progress",
             "Trust the process great things take time",
             "You dont need to be perfect , just be consistent."
        };

        Random random = new Random();
        int Index = random.nextInt(Quotes.length);

        System.out.println("Your Quote for today is: ");
        System.out.println(Quotes[Index]);
    }
}