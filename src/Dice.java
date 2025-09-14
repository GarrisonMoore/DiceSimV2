import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Scanner;
import java.util.Collections;

public class Dice {
    public String name;
    static int randomRoll;
    static int numberOfDice;
    static int numberOfSides;
    static int numberOfRolls;
    private String scoreModifier;

    Scanner scanner = new Scanner(System.in);
    ArrayList<Integer> rolls = new ArrayList<>();   // an arraylist to store the scores of each roll
    boolean validInt = false;         // a boolean to control loops in methods with scanners, ensuring user enters a valid integer

    public Dice(String name){
        boolean validInt = false;
        this.name = name;
        this.scoreModifier = "sum";
    }
    public void setNumberOfDice() throws InterruptedException {
        while (!validInt) {
            System.out.println("Enter the number of dice you want to roll.");
            try {
                numberOfDice = scanner.nextInt();
                Thread.sleep(1000);
                validInt = true;

            } catch (InputMismatchException e) {
                System.out.println("That's not a number... ");
                scanner.nextLine();
                Thread.sleep(1000);
            }
        }
    }
    public void setNumberOfSides() throws InterruptedException {
        while (validInt) {
            System.out.println("Enter the number of sides the dice should have.");
            try {
                numberOfSides = scanner.nextInt();
                Thread.sleep(1000);
                validInt = false;
            } catch (InputMismatchException | InterruptedException e) {
                System.out.println("That's not a number... ");
                scanner.nextLine();
                Thread.sleep(1000);
            }
        }
    }
    public void setNumberOfRolls() {
        while (!validInt) {
            System.out.println("Enter numberOfRolls");
            try {
                numberOfRolls = scanner.nextInt();
                validInt = true;
            } catch (InputMismatchException e) {
                System.out.println("That's not a number... ");
                scanner.nextLine();
            }
        }
    }
    public void setScoreModifier(){
        while (validInt) {
            System.out.printf("Enter a score modifier: %nx - to multiply score, %ns - to sum score, %nor nothing to use default");
            try {
                scoreModifier = scanner.nextLine();
                validInt = false;
            } catch (InputMismatchException e) {
                System.out.println("Invalid input, try again.");
            }
        }
    }

    public void diceRoll() throws InterruptedException {
        Thread.sleep(1000);
        System.out.println(" ");
        System.out.println("Press ENTER to roll the dice");
        scanner.nextLine();//
        scanner.nextLine();// i'm not sure why this needs two lines to work.
        for (int i = 0; i < numberOfDice; i++) {
            randomRoll = (int) (Math.random() * numberOfSides + 1);
            System.out.printf("Rolling...  %s%n", randomRoll);
            rolls.add(randomRoll);
            Collections.sort(rolls);
            Thread.sleep(250);
        }
    }

    public boolean getScore() throws InterruptedException {
        Thread.sleep(1000);
        System.out.println(" ");
        System.out.print("Your score sorted is: ");
        for (int i = 0; i < rolls.size(); i++) {
            System.out.printf("%d",rolls.get(i));
        }
        return false;
    }
    public double calculateStats() throws InterruptedException {

        ArrayList<Integer> sortedRolls = new ArrayList<>(rolls);
        Collections.sort(sortedRolls);

        //min
        int min = rolls.getFirst();
        System.out.printf("%nMin Score: %d",min);
        //max
        int max = rolls.getLast();
        System.out.printf("%nMax Score: %d",max);

        int middleIndex;
        float mean;
        float median;
        float sum = 0;

        //mean
        for (int i: rolls){
            sum += i;
        }
        mean = sum / rolls.size();
        System.out.printf("%nScore Mean: %f", mean);

        //median
        middleIndex = sortedRolls.size()/2;
        if (sortedRolls.size() % 2 == 1){
            median = sortedRolls.get(middleIndex);
        } else {
            median = (float) (sortedRolls.get(middleIndex-1) + sortedRolls.get(middleIndex))/2.0f;
        }
        System.out.printf("%nScore Median: %f%n", median);

        return sum;
    }
}

