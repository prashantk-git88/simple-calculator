package Developer;
import java.util.Random;
import java.util.Scanner;
public class NumberGuessingGame {
   public static void main(String[]args) {
        Random rc = new Random();
        Scanner sc = new Scanner(System.in);

        int secretNumber = rc.nextInt(100) + 1;
        int guess = 0;
        int attempts = 0;
       System.out.println("===Number Guessing Game===");
       System.out.println("I picked a number between 1 and 100.");
       System.out.println("Can you guess it?");

       while(guess != secretNumber){
           System.out.println("\nEnter your guess: ");
           guess = sc.nextInt();
           attempts++;
           if(guess < secretNumber){
               System.out.println("Too LOW! Try higher .");
           }
           else if(guess > secretNumber){
               System.out.println("Too HIGH! Try lower .");
           }
           else{
               System.out.println("Correct! You guessed it in "+ attempts + " attempts !");
           }
       }
        sc.close();
    }
}
