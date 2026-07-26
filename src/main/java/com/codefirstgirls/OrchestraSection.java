package com.codefirstgirls;

// create and use an abstract class, or interface
// fantastic abstract class, ensuring consistency across the instruments
public abstract class OrchestraSection {
    //shared info for all sections
    //create a class with at least 2 attributes
    private String sectionName;
    private int selectedNumber;

    //have at least one class with a constructor
    public OrchestraSection(String sectionName, int selectedNumber) {
        this.sectionName = sectionName;
        this.selectedNumber = selectedNumber;
    }

    //shared method
    //create at least one public, void method
    public void printSelected(){
        System.out.println("YOU HAVE CHOSEN " + selectedNumber + " INSTANCES OF THE " + sectionName + " SECTION");
    }

    //abstract method
    public abstract void displayChoices(String sectionName, int selectedNumber);
// lovely use of an abstract method to enforce individual implementation amongst children
}
