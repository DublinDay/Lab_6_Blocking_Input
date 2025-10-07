import java.util.Scanner;
import java.util.Random;
public class HighorLow {
    public static void main(String[] args) {
        //scanner to get user input; Random to generate random number
        Scanner in = new Scanner(System.in);
        Random rand = new Random ();

        int number = 0;//track the random number
        int guess=0;//track user input
        boolean done=false;

        number=rand.nextInt(1,10);//generate random number (between 1 and 10)
        do{
            System.out.println("Enter your a number between 1 and 10");
            guess = in.nextInt();
            in.nextLine(); //clears buffer
            if (guess>= 1 && guess <=10){
                done = true;
            }
            else{
                System.out.println("Please enter a number between 1 and 10");
            }
            }while (!done);
        do {
            if (guess >= number) {
            System.out.println("Your guess is too big");
            done=true;
            }else if (guess < number) {
            System.out.println("Your guess is too small");
            done=true;
            }else if (guess == number){
            System.out.println("You're right on the money!");
            done=true;
            }else{
            System.out.println("Please enter a number between 1 and 10");
            done=false;
            }
        }while (!done);
    System.out.println("The number was "+number);
    }
}