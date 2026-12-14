
import java.util.Scanner;

public class NumberGuess {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int number=7;


        while (true){

            System.out.println("Enter Your Guessing Number: ");
            int guess =sc.nextInt();

            if (number == guess) {
                System.out.println("Correct");
                break;
            }
            else {
                System.out.println("Try Again");
            }
        }
        sc.close();
    }
}
