// USING BOX STRATEGY BY COMPARING ONLY ROWS AND COLUMNS IE I & J

/* Pattern 1 sq triangle
import java.util.Scanner;
public class pattern {
    public static void main(String args[]){
        Scanner sc= new Scanner(System.in);
        int n=sc.nextInt();
        for (int i=1; i<=n; i++){
            for (int j=1; j<=n; j++){
                System.out.print("*");
            }
            System.out.println();
        }
    }
}
*/

/*Pattern 2 bottom left triangle
import java.util.Scanner;
public class pattern {
    public static void main(String args[]){
        Scanner sc= new Scanner(System.in);
        int n=sc.nextInt();
        for (int i=1; i<=n; i++){
            for (int j=1; j<=n; j++){
                if (i>=j){
                    System.out.print("*");
                }
                
            }
            System.out.println();
        }
    }
}
*/

/*Pattern 3 top left triangle
import java.util.Scanner;
public class pattern {
    public static void main(String args[]){
        Scanner sc= new Scanner(System.in);
        int n=sc.nextInt();
        for (int i=1; i<=n; i++){
            for (int j=1; j<=n; j++){
                if (i+j<=n+1){
                    System.out.print(j);
                }
                
            }
            System.out.println();
        }
    }
}
*/

/*  Pattern 4 count triangle
import java.util.Scanner;
public class pattern {
    public static void main(String args[]){
        Scanner sc= new Scanner(System.in);
        int n=sc.nextInt();
        for (int i=1; i<=n; i++){
            for (int j=1; j<=n; j++){
                if (i>=j){
                    System.out.print(j);
                }
                
            }
            System.out.println();
        }
    }
}*/


/*Pattern 5 top rigjt triangle
import java.util.Scanner;
public class pattern {
    public static void main(String args[]){
        Scanner sc= new Scanner(System.in);
        int n=sc.nextInt();
        for (int i=1; i<=n; i++){
            for (int j=1; j<=n; j++){
                if (j-i>=0){
                    System.out.print("*");
                } else{
                    System.out.print(" ");
                }
                
            }
            System.out.println();
        }
    }
}
*/

/*Pattern 6 X pattern triangle
import java.util.Scanner;
public class pattern {
    public static void main(String args[]){
        Scanner sc= new Scanner(System.in);
        int n=sc.nextInt();
        for (int i=1; i<=n; i++){
            for (int j=1; j<=n; j++){
                if (i-j==0 || i+j==n+1){
                    System.out.print("*");
                } else{
                    System.out.print(" ");
                }
                
            }
            System.out.println();
        }
    }
}
*/

/*Pattern 7 floyd's triangle
import java.util.Scanner;
public class pattern {
    public static void main(String args[]){
        int count =1;
        Scanner sc= new Scanner(System.in);
        int n=sc.nextInt();
        for (int i=1; i<=n; i++){
            for (int j=1; j<=n; j++){
                if (i>=j){
                    System.out.print(count++);

                }
                
            }
            System.out.println();
        }
    }
} 
*/

/*Pattern 8 hollow rectangle
public class pattern {
    public static void hollow_rect(int r, int c){
        for (int i=1; i<=r; i++){
            for (int j=1; j<=c; j++){
                if ((i==1||i==r||j==1||j==c)){
                    System.out.print("*");

                }else{
                    System.out.print(" ");}
                
            }
            System.out.println();
        }
    }


    public static void main(String args[]){
        hollow_rect(4,5); 
}
}
*/

/*Pattern 9 bottom left 0 1 0 1 triangle
import java.util.Scanner;
public class pattern {
    
    public static void main(String args[]){
        
        Scanner sc= new Scanner(System.in);
        int n=sc.nextInt();
        for (int i=1; i<=n; i++){
            for (int j=1; j<=n; j++){
                if (i>=j){
                    if ((i+j)%2==0){
                        System.out.print("1");
                    }else System.out.print("0");
                    
                    
                }
                
            }
            System.out.println();
        }
    }
}
*/

/*Pattern 10 butterfly pattern
import java.util.Scanner;
public class pattern {
    public static void butterfly(int n){
        for ( int i=1; i<=n; i++){
            for (int j=1; j<=i; j++){
                System.out.print("*");
            }
            for (int j = 1; j <=2*(n-i); j++) {
                System.out.print(" ");
            }
            for (int j = 1; j <=i; j++) {
                System.out.print("*");
                
            }
            System.out.println();
        }
     

        for ( int i=n; i>=1; i--){
            for (int j=1; j<=i; j++){
                System.out.print("*");
            }
            for (int j = 1; j <=2*(n-i); j++) {
                System.out.print(" ");
            }
            for (int j = 1; j <=i; j++) {
                System.out.print("*");
            
        }
        System.out.println();
    }
}
    
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        butterfly(n);

    }
}
*/