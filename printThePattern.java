public class printThePattern {

    public static void main(String[] args) {
      
        // for solid rectangle
       // int n= 4;
       // int m= 5;

        // for(int i= 1; i<=n; i++ ){
        //     for(int j=1; j<=m; j++){
        //         System.out.print("*");
        //     }
        //     System.out.println();
        // }

        // // for hollow rectangle

        // for(int i=1; i<=n; i++){
        //     // inner loop.
        //     for(int j=1; j<=m; j++){

        //         if( i==1 || j==1 || i==n || j==m ){
        //             System.out.print("*");
        //         } else{
        //             System.out.print(" ");
        //         }
        //     }
        //     System.out.println();

        // }

        // half pyramid

       // int n = 4;
        // // outer loop
        // for( int i=1; i<=n; i++){
        //     for(int j=1; j<=i; j++){
        //         System.out.print("*");
        //     }
        //     System.out.println();
        // }

        //inverted half pyramid
        
        //int m=4;

        //outer loop
        // for(int i=n; i>=1; i--){
        //     //inner loop
        //     for(int j=1; j<=i; j++){
        //         System.out.print("*");
        //     }
        //     System.out.println();
        // }

        // half pyramid 180 degree
        //  int n=4;
        //  for(int i = 1; i<=n; i++){
        //     //inner loop.

        //     for(int j = 1; j<=n-i ; j++){
        //         System.out.print(" ");
        //     }

        //     // one more inner loop.
        //     for(int j=1; j<=i; j++){
        //         System.out.print("*");
        //     }

        //     System.out.println();
        //  }
    

        // for half number pyramid

        //int n=5;

        // for(int i=1; i<=n;i++){

        //     // inner loop

        //     for(int j=1; j<=i; j++){
        //         System.out.print(j);
        //     }
        //     System.out.println();
        // }

        // inverted half pyramid numbers

        // for(int i=1; i<=n; i++){

        //     // inner loop
        //     for(int j=1; j<=n-i+1; j++){
        //         System.out.print(j);
        //     }
        //     System.out.println();
        // }

        //flyods triangle
        
        // int n =5;
        // int number = 1;

        // for(int i=1; i<=n; i++){

        //     //inner loop

        //     for(int j=1; j<=i; j++ ){
        //         System.out.print(number + " ");
        //         number++;
        //     }
        //     System.out.println();
        // }

        //o-1 triangle

        int n=5;
        for(int i=1; i<=n; i++){
        
            //inner loop
            for(int j=1; j<=i; j++){

               int sum = i+j;
              if(sum %2 == 0){
               
                System.out.print("1");
              } else{
                System.out.print("0");
              }
              
            }
            System.out.println();
        }
    }
}   