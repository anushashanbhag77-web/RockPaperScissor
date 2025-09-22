import java.util.Scanner;
import java.util.Random;

public class RockPaperScissors
 {
    public static void main(String[] args) 
    {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();
        String[] options = {"Rock", "Paper", "Scissors"};
        String userChoice;
        boolean playAgain = true;

        System.out.println("Let's play  Rock,Paper,Scissors Game!");

        while (playAgain) 
        {
            
            System.out.print("Enter your choice Rock, Paper, Scissors: ");
            userChoice = scanner.nextLine().trim();

                        if (!userChoice.equalsIgnoreCase("Rock") &&
                !userChoice.equalsIgnoreCase("Paper") &&
                !userChoice.equalsIgnoreCase("Scissors"))
                 {
                System.out.println("Invalid choice entered. Please enter Rock, Paper, or Scissors.");
                continue; 
                }
            String computerChoice = options[random.nextInt(3)];
            System.out.println("Computer chose: " + computerChoice);

            if (userChoice.equalsIgnoreCase(computerChoice))
             {
                System.out.println("It's a tie!");
            } else if ((userChoice.equalsIgnoreCase("Rock") && computerChoice.equals("Scissors")) ||
                       (userChoice.equalsIgnoreCase("Paper") && computerChoice.equals("Rock")) ||
                       (userChoice.equalsIgnoreCase("Scissors") && computerChoice.equals("Paper"))) {
                System.out.println("You win the game!");
            } else {
                System.out.println("Computer wins the game!");
            }

            
            System.out.print("Would you like to play the game again? (yes/no): ");
            String response = scanner.nextLine().trim();
            if (!response.equalsIgnoreCase("y")) 
            {
                playAgain = false;
                System.out.println("Thanks for playing with me.");
            }
        }

        scanner.close();
    }
}