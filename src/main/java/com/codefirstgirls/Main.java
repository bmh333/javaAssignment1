package com.codefirstgirls;

import java.util.Scanner;

import static com.codefirstgirls.ManageInput.*;

// idea: create objects from instruments as sections of the orchestra
public class Main {
// would be great to see even more of the functionality in here split out into other classes
    private static Scanner scanner = new Scanner(System.in); // Scanner class is used to get user input

    public static void main(String[] args) {
        //attributes
        //create an object of any non-primitive class
        //initiate integer for amountToCreate
        Integer amountToCreate = null;
        OrchestraSection chosenSection = null;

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

        //restart program after an incorrect input
        while (sectionChoice != null) {
            //switch statement to initiate next input
            switch (sectionChoice) {
                case ("BRASS"),
                     ("STRINGS"),
                     ("PERCUSSION"),
                     ("WOODWIND"):
                    //if input is correct
                    amountToCreate = ManageInput.parseInt();
                    break;
                default:
                    System.out.println("Please check your input");
                    sectionChoice = scanner.nextLine().toUpperCase().trim();
                    continue;
            }
            break;
        }
// great switch statement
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