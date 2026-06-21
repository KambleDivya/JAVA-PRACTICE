import java.util.Scanner;

public class finding_url_video_type {
    public static void main(String[] args) {
        
        // to find out the website type from the url
         

       Scanner sc = new Scanner(System.in);

       String website = sc.next();
       
      if( website.endsWith(".com")){
      System.out.println(" commercial website");
      }

      else if(website.endsWith(".org")){
      System.out.println(" organisation weebsite");
      }

      else if(website.endsWith(".in")){
      System.out.println("Indain website");
      }

      sc.close();

    }
    
}
