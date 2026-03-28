package com.asciiconverter.model;

public enum CharacterSet {
    STANDARD(" .:-=+*#%@"),
    REVERSE("@#%*+=-:. "),
    BLOCKS(" ░▒▓█"),
    DETAILED(" .'`^\",:;Il!i><~+_-?][}{1)(|\\/tfjrxnuvczXYUJCLQ0OZmwqpdbkhao*#MW&8%B@$");
    
    private final String characters;
    
    CharacterSet(String characters) {
        this.characters = characters;
    }
    
    public String getCharacters() {
        return characters;
    }
    
    public char getCharForBrightness(int brightness) {
        int index = (int) ((brightness / 255.0) * (characters.length() - 1));
        return characters.charAt(index);
    }
}
