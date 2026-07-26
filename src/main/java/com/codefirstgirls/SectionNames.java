package com.codefirstgirls;

// create an ENUM
// great enum, lovely comments & use of additional attributes such as instrument types!!
public enum SectionNames {
    WOODWIND (7),
    STRINGS (4),
    BRASS (4),
    PERCUSSION (6);

    //store key text
    private int instrumentTypes;

    // enum constructor
    // have at least one class with a constructor
    // create at least 1 private method
    private SectionNames(int instrumentTypes) {
        this.instrumentTypes = instrumentTypes;
    }

    // have at least one class with a getter and a setter
    //getter method to read the key
    //create at least one method with a return value
    public int getInstrumentTypes() {
        return instrumentTypes;
    }

    public void setInstrumentTypes(int instrumentTypes) {
        this.instrumentTypes = instrumentTypes;
    }

}
