package module8;

import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class HomeInventory {

    public static void main(String[] args) {

        try {

            Scanner input = new Scanner(System.in);

            // Create home using parameterized constructor
            Home home = new Home(
                    2200,
                    "123 Main Street",
                    "Denver",
                    "CO",
                    80202,
                    "Aspen",
                    "Available");

            System.out.println("Original Home Information");
            printHome(home.listHome());

            // Remove home
            System.out.println();
            System.out.println(home.removeHome());

            // Add new home
            System.out.println();
            System.out.println(home.addHome(
                    1800,
                    "456 Oak Avenue",
                    "Boulder",
                    "CO",
                    80301,
                    "Summit",
                    "Available"));

            // Display new home
            System.out.println();
            System.out.println("New Home Information");
            printHome(home.listHome());

            // Update home
            System.out.println();
            System.out.println(home.updateHome("Under Contract"));

            // Display updated home
            System.out.println();
            System.out.println("Updated Home Information");
            printHome(home.listHome());

            // Ask to print to file
            System.out.print("\nPrint home information to file? (Y/N): ");
            String choice = input.nextLine();

            if (choice.equalsIgnoreCase("Y")) {

            	FileWriter writer = new FileWriter("Home.txt");

                String[] info = home.listHome();

                for (int i = 0; i < info.length; i++) {
                    writer.write(info[i] + "\n");
                }

                writer.close();

                System.out.println("Home information saved to C:\\Temp\\Home.txt");

            } else {

                System.out.println("File was not printed.");

            }

            input.close();

        } catch (IOException e) {

            System.out.println("File error.");

        } catch (Exception e) {

            System.out.println("Program error.");

        }

    }

    public static void printHome(String[] homeInfo) {

        for (int i = 0; i < homeInfo.length; i++) {

            System.out.println(homeInfo[i]);

        }

    }

}