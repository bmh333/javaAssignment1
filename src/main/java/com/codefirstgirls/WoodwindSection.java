package com.codefirstgirls;

public class WoodwindSection extends OrchestraSection {
    //attributes
    private final String[] woodwindInstruments = {"FLUTE", "PICCOLO", "OBOE", "COR ANGLAIS", "CLARINET", "BASS CLARINET", "BASSOON"};

    public WoodwindSection(int selectedNumber) {
        super("WOODWIND", selectedNumber);
    }

    @Override
    public void displayChoices(String sectionName, int selectedNumber) {

        if (selectedNumber > woodwindInstruments.length) {
            // use one of the getters or setters
            // use the ENUM at least twice
            System.out.println("SORRY! TOO MANY! THERE ARE ONLY " + SectionNames.WOODWIND.getInstrumentTypes() + " INSTRUMENTS IN THE WOODWIND SECTION OF A TYPICAL ORCHESTRA!\nTHEY ARE:");
            selectedNumber = 7;
        }

        for (int i = 0; i < selectedNumber; i++) {
            System.out.println(woodwindInstruments[i]);
        }
    }
}
