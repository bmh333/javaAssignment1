package com.codefirstgirls;

import java.util.Scanner;
// idea: create objects from instruments as sections of the orchestra
public class Main {

    private static Scanner scanner = new Scanner(System.in); // Scanner class is used to get user input

    public static void main(String[] args) {
        //attributes
        //create an object of any non-primitive class
        //initiate integer for amountToCreate
        Integer amountToCreate = null;

        System.out.println("WELCOME TO THE INSTRUMENT GENERATOR");
        System.out.println("*******************************");
        System.out.println("PLEASE ENTER ONE OF THE FOLLOWING SECTIONS FROM THE ORCHESTRA TO DISPLAY SOME INSTRUMENTS");

        //methods
        //output to user: at least 2 items to choose from
        //print out your list here
        for(SectionNames section : SectionNames.values()) {
            System.out.println(section);
        }

        //use the user input
        //apply string methods to ensure text is pulled into the program the way I want
        String sectionChoice = scanner.nextLine().toUpperCase().trim();

        //switch statement to initiate next input
        switch (sectionChoice){
            case ("BRASS"),
                 ("STRINGS"),
                 ("PERCUSSION"),
                 ("WOODWIND"):
                //if input is correct
                System.out.println("HOW MANY TYPES OF INSTRUMENT FROM THIS SECTION WOULD YOU LIKE TO DISPLAY?");
                amountToCreate = scanner.nextInt();
                break;
            default:
                System.out.println("Please check your input");
                //ideally need to figure out if there is a way this can restart rather than end the program
        }

        //only want to initiate this once the user has input a number
        if (amountToCreate != null){
            OrchestraSection chosenSection = null;

            //switch logic to assign the choice the relevant subclass
            switch (sectionChoice){
                case("BRASS"):
                    chosenSection = new BrassSection(amountToCreate);
                    break;
                case("STRINGS"):
                    chosenSection = new StringsSection(amountToCreate);
                    break;
                case("PERCUSSION"):
                    chosenSection = new PercussionSection(amountToCreate);
                    break;
                case("WOODWIND"):
                    chosenSection = new WoodwindSection(amountToCreate);
                    break;
            }

            // create the items, and output to the user as appropriate
            // use user output at the end (finish)

                System.out.println("SUCCESS!");
                chosenSection.printSelected();
                chosenSection.displayChoices(sectionChoice, amountToCreate);
        }






    }
}