import java.util.Scanner;

public class DiceSimV2 {

    public static void main(String[] args) throws InterruptedException {

        boolean gameActive = true;  // a boolean to control the game loop
        Scanner scanner = new Scanner(System.in);
        while (gameActive) {
            System.out.println("Welcome to the dice creator");
            Thread.sleep(3000);
            System.out.println("Here we can create any kind of dice we want. Even dice nobody wants!");
            Thread.sleep(3000);
            System.out.println("First, what should we name these dice?");
            Dice diceGame1 = new Dice(scanner.next());
            System.out.printf("%s...   ",diceGame1.name);
            Thread.sleep(2000);
            System.out.println("nice.");
            Thread.sleep(2000);
            System.out.println(" ");
            diceGame1.setNumberOfDice();    // Calling numberOfDice, numberOfSides, and numberOfRolls
            diceGame1.setNumberOfSides();   // to set user defined parameters for the game.
            //diceGame1.setNumberOfRolls();
            //converting user defined parameters to integers for easier use in printing here.
            int NoD = Dice.numberOfDice;
            int NoS = Dice.numberOfSides;
            int NoR = Dice.numberOfRolls;
            System.out.println(" ");       //displaying user defined parameters
            System.out.printf("OK!%nWe will roll " + NoD + " dice.%n");
            Thread.sleep(1000);
            System.out.println("Each die will have " + NoS + " sides.");
            Thread.sleep(1000);
            //System.out.println("We will roll for " + NoR + " rounds");
            Thread.sleep(500);

            diceGame1.diceRoll();
            diceGame1.getScore();
            diceGame1.calculateStats();

            Thread.sleep(5000);
            System.out.println(" ");
            System.out.println("Restarting game... ");
            Thread.sleep(3000);
            System.out.println(" ");
            System.out.println(" ");
        }
    }
}

