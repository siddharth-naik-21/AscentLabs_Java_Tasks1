package  AscentLabs_Java_Task1;
import java.util.Scanner;
import java.util.Random;

public class taskone {
    public static void main(String[] args) {

        Scanner insert = new Scanner(System.in);
        Random rand = new Random();

        int user_guess = 0;
        int guess = 0;
        int attempts = 0;
        int num = 0;

        boolean running = true;

        do {
            System.out.println("1. Start Game"); 
            System.out.println("2. Exit");

            num = insert.nextInt();

            switch (num) {

                case 1:
                    System.out.println("Start");

                    
                    guess = rand.nextInt(100) + 1;

                    
                    attempts = 0;

                    do {
                        System.out.println("Enter a number between 1 to 100:");
                        user_guess = insert.nextInt();

                        if (user_guess > 100 || user_guess <= 0) {
                            System.out.println("Number is out of Range");
                            continue;
                        }

                        attempts++;

                        if (guess == user_guess) {
                            System.out.println("Number is correct!");
                            System.out.println("Number of attempts: " + attempts);
                        }
                        else if (user_guess < guess) {
                            System.out.println("Your Guess is low");
                        }
                        else {
                            System.out.println("Your Guess is High");
                        }

                    } while (user_guess != guess);

                    
                    break;

                case 2:
                    System.out.println("Exit");
                    running = false;
                    break;

                default:
                    System.out.println("Invalid Choice");
                    break;
            }

        } while (running);

        insert.close();
    }
}
