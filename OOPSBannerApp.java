/**
 * OOPSBannerApp UC7 Store Character Pattern in a Class
 *
 * This use case extends UC6 by implementing a CharacterPatternMap class to encapsulate
 * character-to-pattern mappings. The application retrieves and displays the "OOPS"
 * banner using these mappings. This approach enhances code organization and modularity.
 *
 * @author Developer
 * @version 7.0
 */
public class OOPSBannerApp {

    /**
     * Inner class for storing character-to-pattern mappings.
     * Encapsulates a single character and its corresponding ASCII art pattern.
     */
    static class CharacterPatternMap {
        Character character;
        String[] pattern;

        // Constructor to initialize the character and its pattern
        public CharacterPatternMap(Character character, String[] pattern) {
            this.character = character;
            this.pattern = pattern;
        }

        // Getter for the character
        public Character getCharacter() {
            return character;
        }

        // Getter for the pattern
        public String[] getPattern() {
            return pattern;
        }
    }

    /**
     * Creates and initializes the CharacterPatternMap array.
     * @return array of CharacterPatternMap objects containing character patterns.
     */
    public static CharacterPatternMap[] createCharacterPatternMaps() {
        CharacterPatternMap[] charMaps = new CharacterPatternMap[4];
        
        charMaps[0] = new CharacterPatternMap('O', new String[]{
            "   *** ", " ** ** ", " ** ** ", " ** ** ", " ** ** ", " ** ** ", "   *** "
        });
        charMaps[1] = new CharacterPatternMap('P', new String[]{
            " ****** ", " ** ** ", " ** ** ", " ****** ", " ** ", " ** ", " ** "
        });
        charMaps[2] = new CharacterPatternMap('S', new String[]{
            "  ***** ", " ** ** ", " ** ", "  ***** ", "      ** ", " ** ** ", "  ***** "
        });
        // We add a space character pattern as a fallback/separator
        charMaps[3] = new CharacterPatternMap(' ', new String[]{
            "       ", "       ", "       ", "       ", "       ", "       ", "       "
        });
        
        return charMaps;
    }

    /**
     * Retrieves the ASCII pattern for a given character.
     * @param ch the character to look up
     * @param charMaps the array of CharacterPatternMap objects
     * @return the pattern array for the given character, or space pattern if not found
     */
    public static String[] getCharacterPattern(char ch, CharacterPatternMap[] charMaps) {
        for (CharacterPatternMap map : charMaps) {
            if (map.getCharacter() == ch) {
                return map.getPattern();
            }
        }
        // If character isn't found, return the blank space pattern (index 3)
        return charMaps[3].getPattern();
    }

    /**
     * Prints a message as a banner using ASCII art patterns.
     * @param message the message string to be displayed
     * @param charMaps the array of available patterns
     */
    public static void printMessage(String message, CharacterPatternMap[] charMaps) {
        // Loop through the 7 lines that make up the height of the banner
        for (int i = 0; i < 7; i++) {
            StringBuilder lineBuilder = new StringBuilder(); // Efficient string concatenation
            
            // For each line, append the corresponding slice of each letter in the message
            for (char ch : message.toCharArray()) {
                String[] pattern = getCharacterPattern(ch, charMaps);
                lineBuilder.append(pattern[i]);
            }
            System.out.println(lineBuilder.toString());
        }
    }

    /**
     * Main method - Entry point
     */
    public static void main(String[] args) {
        // Create CharacterPatternMap array
        CharacterPatternMap[] charMaps = createCharacterPatternMaps();
        
        // Define the message to be displayed
        String message = "OOPS";
        
        // Print the banner message
        printMessage(message, charMaps);
    }
}