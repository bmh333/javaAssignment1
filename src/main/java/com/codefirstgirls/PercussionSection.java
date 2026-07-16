package com.codefirstgirls;

public class PercussionSection extends OrchestraSection {
    //attributes
    private final String[] percussionInstruments = {"TIMPANI", "DRUMS", "KEYBOARD PERCUSSION", "CYMBALS", "TRIANGLES", "TAMBOURINES"};

    public PercussionSection(int selectedNumber) {
        super("PERCUSSION", selectedNumber);
    }

    @Override
    public void displayChoices(String sectionName, int selectedNumber) {

        if (selectedNumber > percussionInstruments.length) {
            // use one of the getters or setters
            // use the ENUM at least twice
            System.out.println("SORRY! TOO MANY! THERE ARE ONLY " + SectionNames.PERCUSSION.getInstrumentTypes() + " INSTRUMENTS IN THE PERCUSSION SECTION OF A TYPICAL ORCHESTRA!\nTHEY ARE:");
            selectedNumber = 6;
        }

        for (int i = 0; i < selectedNumber; i++) {
            System.out.println(percussionInstruments[i]);
        }
    }
}
