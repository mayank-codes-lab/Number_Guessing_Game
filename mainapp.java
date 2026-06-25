import java.util.Random;
import java.util.Scanner;

public class mainapp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random rand = new Random();

        System.out.println("=====================================Welcome! Number Guessing Game=================================================");
        System.out.println("This game is Developed by Mayank Kumar");
        System.out.println("The language which is used while making this project is Core java");
        int Random_num = rand.nextInt(10) + 1;
        int guess;
        int attempts = 0;

        while (true) {

            System.out.print("Enter Your Guess: ");
            guess = sc.nextInt();
            attempts++;

            System.out.println();


            if (guess > Random_num) {
                System.out.println("Oops! Guess is High");
                

            } else if (guess < Random_num) {
                System.out.println("Oops! Guess is Low");
                System.out.println();
            } else {
                System.out.println("Hurray! Congratulations You Guessd It");
                System.out.println("Random Number: " + Random_num);
                System.out.println(" No of Attempts: " + attempts);
                System.out.println();
                break;
            }

        }

        sc.close();
    }

}