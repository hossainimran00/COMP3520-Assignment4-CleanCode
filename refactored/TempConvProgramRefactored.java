import java.util.Scanner;

public class TempConvProgramRefactored {

    // ---- Constants (remove magic numbers) ----
    private static final double C_TO_F_MULTIPLIER = 9.0 / 5.0;
    private static final double F_OFFSET = 32.0;
    private static final double F_TO_C_MULTIPLIER = 5.0 / 9.0;
    private static final double K_OFFSET = 273.15;

    private static final int MIN_CHOICE = 1;
    private static final int MAX_CHOICE = 4;

    // ---- Conversion methods (clean naming) ----
    public static double convertCelsiusToFahrenheit(double celsius) {
        return (celsius * C_TO_F_MULTIPLIER) + F_OFFSET;
    }

    public static double convertFahrenheitToCelsius(double fahrenheit) {
        return (fahrenheit - F_OFFSET) * F_TO_C_MULTIPLIER;
    }

    public static double convertCelsiusToKelvin(double celsius) {
        return celsius + K_OFFSET;
    }

    // ---- UI methods ----
    public static void printMenu() {
        // Keep EXACT same menu output as original
        System.out.println("1 convert C to F");
        System.out.println("2 convert F to C");
        System.out.println("3 convert C to K");
        System.out.println("4 exit");
    }

    private static int readMenuChoice(Scanner sc) {
        while (true) {
            if (!sc.hasNextInt()) {
                sc.next(); // discard invalid input
                System.out.println("Invalid choice. Please enter a number between 1 and 4.");
                continue;
            }

            int choice = sc.nextInt();
            if (choice < MIN_CHOICE || choice > MAX_CHOICE) {
                // Original printed "wrong", but assignment asks to handle politely
                System.out.println("Invalid choice. Please enter a number between 1 and 4.");
                continue;
            }

            return choice;
        }
    }

    private static double readTemperature(Scanner sc, String prompt) {
        while (true) {
            System.out.println(prompt);

            if (!sc.hasNextDouble()) {
                sc.next(); // discard invalid input
                System.out.println("Invalid number. Please enter a valid temperature value.");
                continue;
            }

            return sc.nextDouble();
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Welcome! temp conv app");

        while (true) {
            printMenu();
            int choice = readMenuChoice(sc);

            switch (choice) {
                case 1: {
                    double temp = readTemperature(sc, "enter t");
                    double result = convertCelsiusToFahrenheit(temp);
                    System.out.println("res=" + result);
                    break;
                }
                case 2: {
                    double temp = readTemperature(sc, "enter t");
                    double result = convertFahrenheitToCelsius(temp);
                    System.out.println("res=" + result);
                    break;
                }
                case 3: {
                    double temp = readTemperature(sc, "enter cel");
                    double result = convertCelsiusToKelvin(temp);
                    System.out.println(result);
                    break;
                }
                case 4:
                    System.out.println("bye");
                    sc.close();
                    return;
            }
        }
    }
}