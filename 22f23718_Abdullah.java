import java.util.Scanner;

public class HarvestCalculator {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        System.out.println("--- Welcome to integrated system for Agricultural Production Analysis ---");
        System.out.print("Enter crop name (Tomato/Pepper/Cucumber): ");
        String cropType = input.next().toLowerCase();
        
        double output = 0;
        
        switch (cropType) {
            case "tomato":
                output = 11.9;
                break;
            case "pepper":
                output = 35.0;
                break;
            case "cucumber":
                output = 17.2;
                break;
            default:
                output = 4.2;
                System.out.println("Crop type not in database, using default yield.");
                break;
        }
        
        System.out.print("Enter farm area in square meters: ");
        double area = input.nextDouble();
        
        System.out.print("Is the soil health good? (true/false): ");
        boolean check = input.nextBoolean();

        if (area > 0 && check) {
            double finalresult = area * output;
            System.out.println("\n--- Analysis Result ---");
            System.out.println("Status: Optimal Conditions");
            System.out.println("Estimated Total Harvest: " + finalresult + " kg");
        } 
        else if (area > 0 && !check) {
            double finalresult = (area * output) * 0.5;
            System.out.println("\n--- Analysis Result ---");
            System.out.println("Status: Sub-optimal (Soil needs treatment)");
            System.out.println("Estimated Total Harvest: " + finalresult + " kg");
        }
        else {
            System.out.println("Error: Invalid area entered.");
        }
    }
}
