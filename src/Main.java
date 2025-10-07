import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        double gallons = 0;
        double fuel = 0;
        double MPG = 0;
        double pricePerGallon = 0;
        boolean valid = false;

        do {
            System.out.println("Enter the Number of Gallons: ");
            if  (input.hasNextDouble()) {
                gallons = input.nextDouble();
                input.nextLine();
                if (gallons > 0) {
                    valid = true;
                }else {
                    System.out.println("Must be greater than 0.");
                }
                }else {
                    System.out.println("Invalid Input. Enter a number ");
                    input.nextLine();
                    valid = false;

                }
            }while (!valid);

        do {
            System.out.println("Enter the Fuel Gallons (MPG): ");
            if  (input.hasNextDouble()) {
                MPG = input.nextDouble();
                input.nextLine();
                if (MPG > 0) {
                    valid = true;
                }else {
                    System.out.println("Must be greater than 0.");
                }
                }else{
                    System.out.println("Invalid Input. Enter a number ");
                    input.next();
                    valid = false;
                }
            }while (!valid);

        do {
            System.out.print("Enter price of gas per gallon: ");
            if (input.hasNextDouble()) {
                pricePerGallon = input.nextDouble();
                input.nextLine();
                valid = pricePerGallon > 0;
                if (!valid) System.out.println("Value must be greater than 0.");
            } else {
                System.out.println("Invalid input. Please enter a numeric value.");
                input.nextLine();
            }
        } while (!valid);


        double costPer200Miles = (100/MPG)*pricePerGallon;
        double totalDistance = gallons * MPG;

        System.out.println("Total Cost of Gallons: " + totalDistance);
        System.out.printf("Cost to Drive 200 Miles: $%.2f/n " , costPer200Miles);
        System.out.printf("Distance the Car goes with Full Tank: %.2f/n miles ", totalDistance);

        input.close();
    }
}