import java.util.Scanner;
public class FuelCosts {
    public static void main(String[] argsS){
        Scanner in = new Scanner(System.in);
        double galOfGas= 0;
        double fuelEffic= 0;
        double pricePerGal=0;
        double cost = 0;
        double distance = 0;
        boolean done=false;
        do {
            System.out.println("Please enter the number of gallons of gas in the tank");
            if (in.hasNextDouble()) {
                galOfGas= in.nextDouble();
                in.nextLine();
                done = true;
            } else {
                System.out.println("Please enter a valid number");
                in.nextLine();
                done=false;
            }
        }while (!done);
        do {
            System.out.println("Please enter the number of fuel efficiency per gallon in the tank");
            if (in.hasNextDouble()) {
                fuelEffic = in.nextDouble();
                in.nextLine();
                done = true;
            } else {
                System.out.println("Please enter a valid number");
                in.nextLine();
                done = false;
            }
        }while (!done);

        do {
            System.out.println("Please enter the price of gas per gallon");
            if (in.hasNextDouble()) {
                pricePerGal= in.nextDouble();
                in.nextLine();
                done = true;
            } else {
                System.out.println("Please enter a valid number");
                in.nextLine();
                done=false;
            }
        }while (!done);
        //The number of gallons of gas in the tank
        //The fuel efficiency in miles per gallon
        //The price of gas per gallon
        cost=(100/fuelEffic) * pricePerGal;
        System.out.println("The price of traveling 100 miles is "+cost);
        distance = fuelEffic*galOfGas;
        System.out.println("The distance you can travel on a full tank is "+distance);

    }
}