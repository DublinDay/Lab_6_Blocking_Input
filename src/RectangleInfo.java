
import java.util.Scanner;
public class RectangleInfo {
    public static void main(String [] args) {
        Scanner in = new Scanner(System.in);
        double length = 0;
        double width = 0;
        double diagional = 0;
        boolean done = false;

        do {
            System.out.println("Enter the length of the rectangle");
            if (in.hasNextDouble()) {
                length = in.nextDouble();
                in.nextLine();
                done = true;
            } else {
                System.out.println("Sorry you must enter a double");
                in.nextLine();
                done = false;
            }
        }while (!done);

        do {
            System.out.println("Enter the width of the rectangle");
            if (in.hasNextDouble()) {
                width = in.nextDouble();
                in.nextLine();
                done = true;
            } else {
                System.out.println("Sorry you must enter a double");
                in.nextLine();
                done=false;
            }
        } while (!done);
        double area = length * width;
        System.out.println("The area is " + area);
        diagional= Math.sqrt(Math.pow(length,2) + Math.pow(width,2));
        System.out.println("The diagional of the rectangle is "+diagional);
    }
}