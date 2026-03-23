import java.util.Scanner;
public class pos_neg_zero{
   public static void main(String[] args) {
       try(Scanner input = new Scanner(System.in)){
         int num = input.nextInt();
         if (num ==0 ) {
            System.out.println("number is zero");
         }else if (num > 0) {
             System.out.println("number is number is postive");
         }else{
            System.out.println("number is number is negative");
         }
       }
   }
}
//I use try-with-resources because when I use Scanner, I have to close the resource manually.
