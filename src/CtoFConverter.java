import java.util.Scanner;
public class CtoFConverter {
    public static void main(String[] argsS) {
        Scanner in = new Scanner(System.in);
        double fahrenheit =0;
        double userInput = 0;
        boolean done = false;
        do {
            System.out.println("Please enter the Celsius");
            if (in.hasNextDouble()) {
                userInput = in.nextDouble();
                in.nextLine();
                done = true;
            } else {
                System.out.println("Please enter a valid number");
                in.nextLine();
                done = false;
            }
        }while(!done);

        do {
            fahrenheit = (1.8 * userInput) + 32;
            if (fahrenheit == 212) {
                System.out.println("Your temperature is equal to fahrenheits boiling point, being " + fahrenheit);
            } else if (fahrenheit == 32) {

                System.out.println("Your temperature is equal to fahrenheits freezing point, being " + fahrenheit);
            } else {
                System.out.println("Your temperature is equal to neither the boiling nor freezing point of water in fahrenheit, but converts to " + fahrenheit);
            }
        }while (!done);
    }
}