import java.util.Scanner;

public class HarvestCalculator {

    private static final double EXCELLENT_SOIL_MULTIPLIER = 1.0;
    private static final double SUB_OPTIMAL_SOIL_MULTIPLIER = 0.5;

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
                output = 33.3;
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

        if (area <= 0) {
            throw new IllegalArgumentException("Error: Invalid area entered.");
        }

        double soilFactor = check ? EXCELLENT_SOIL_MULTIPLIER : SUB_OPTIMAL_SOIL_MULTIPLIER;
        double finalresult = area * output * soilFactor;

        System.out.println("\n--- Analysis Result ---");
        if (check) {
            System.out.println("Status: Optimal Conditions");
        } else {
            System.out.println("Status: Sub-optimal (Soil needs treatment)");
        }
        System.out.println("Estimated Total Harvest: " + finalresult + " kg");
    }
}
