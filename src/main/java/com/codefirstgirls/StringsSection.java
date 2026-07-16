package com.codefirstgirls;

public class StringsSection extends OrchestraSection {
    //attributes
    private final String[] stringInstruments = {"VIOLIN", "VIOLA", "CELLO", "DOUBLE BASS"};

    public StringsSection(int selectedNumber) {
        super("STRINGS", selectedNumber);
    }

    @Override
    public void displayChoices(String sectionName, int selectedNumber) {

        if (selectedNumber > stringInstruments.length) {
            // use one of the getters or setters
            // use the ENUM at least twice
            System.out.println("SORRY! TOO MANY! THERE ARE ONLY " + SectionNames.STRINGS.getInstrumentTypes() + " INSTRUMENTS IN THE STRING SECTION OF A TYPICAL ORCHESTRA!\nTHEY ARE:");
            selectedNumber = 4;
        }

        for (int i = 0; i < selectedNumber; i++) {
            System.out.println(stringInstruments[i]);
        }
    }
}