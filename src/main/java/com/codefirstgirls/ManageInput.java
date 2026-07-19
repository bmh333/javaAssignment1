package com.codefirstgirls;

import java.util.Scanner;

public class ManageInput {

    public static int parseInt() {
        Scanner scanner = new Scanner(System.in);
        int amountToCreate = 0;
        boolean isValid = false;

        while (!isValid) {
            System.out.println("HOW MANY TYPES OF INSTRUMENT FROM THIS SECTION WOULD YOU LIKE TO DISPLAY?");
            String userInput = scanner.nextLine();

            try {
                //try to convert string to a number
                amountToCreate = Integer.parseInt(userInput);
                //if successful, break the loop
                isValid = true;
            } catch (NumberFormatException e) {
                System.out.println("Error: That is not a valid integer. Please try again");
            }
        }
        return amountToCreate;
    }
}
