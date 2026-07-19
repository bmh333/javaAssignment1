package com.codefirstgirls;

public class BrassSection extends OrchestraSection {
    //attributes
    private final String[] brassInstruments = {"FRENCH HORN", "TRUMPET", "TROMBONE", "TUBA"};

    public BrassSection(int selectedNumber) {
        super("BRASS", selectedNumber);
    }

    @Override
    public void displayChoices(String sectionName, int selectedNumber) {

        if (selectedNumber > brassInstruments.length) {
            // use one of the getters or setters
            // use the ENUM at least twice
            System.out.println("SORRY! TOO MANY! THERE ARE ONLY " + SectionNames.BRASS.getInstrumentTypes() + " INSTRUMENTS IN THE BRASS SECTION OF A TYPICAL ORCHESTRA!\nTHEY ARE:");
            selectedNumber = 4;
        }

        for (int i = 0; i < selectedNumber; i++) {
            System.out.println(brassInstruments[i]);
        }
    }
}
