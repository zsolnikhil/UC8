import java.util.HashMap;
import java.util.Map;

/**
 * UC8 implementation of the OOPS Banner App.
 *
 * <p>This version stores character banner patterns in a HashMap for efficient
 * lookup and renders the banner through a dedicated display function.</p>
 */
public class OOPSBannerAppUC8 {

    /**
     * Builds the banner pattern for the letter O.
     *
     * @return the 7-line banner pattern for O
     */
    public static String[] getOPattern() {
        return new String[] {
            String.join("", "  ", "*****", "  "),
            String.join("", " ", "**", "   ", "**", " "),
            String.join("", "**", "     ", "**"),
            String.join("", "**", "     ", "**"),
            String.join("", "**", "     ", "**"),
            String.join("", " ", "**", "   ", "**", " "),
            String.join("", "  ", "*****", "  ")
        };
    }

    /**
     * Builds the banner pattern for the letter P.
     *
     * @return the 7-line banner pattern for P
     */
    public static String[] getPPattern() {
        return new String[] {
            String.join("", "*******", "  "),
            String.join("", "**", "    ", "**", " "),
            String.join("", "**", "    ", "**", " "),
            String.join("", "*******", "  "),
            String.join("", "**", "       "),
            String.join("", "**", "       "),
            String.join("", "**", "       ")
        };
    }

    /**
     * Builds the banner pattern for the letter S.
     *
     * @return the 7-line banner pattern for S
     */
    public static String[] getSPattern() {
        return new String[] {
            String.join("", "  ", "*****", "  "),
            String.join("", " ", "**", "   ", "**", " "),
            String.join("", "**", "       "),
            String.join("", "  ", "*****", "  "),
            String.join("", "       ", "**"),
            String.join("", " ", "**", "   ", "**", " "),
            String.join("", "  ", "*****", "  ")
        };
    }

    /**
     * Creates the character-pattern map used for banner rendering.
     *
     * @return a map of characters to their 7-line banner patterns
     */
    public static Map<Character, String[]> createCharacterPatternMap() {
        Map<Character, String[]> characterPatterns = new HashMap<>();
        characterPatterns.put('O', getOPattern());
        characterPatterns.put('P', getPPattern());
        characterPatterns.put('S', getSPattern());
        return characterPatterns;
    }

    /**
     * Returns the stored banner pattern for the supplied character.
     *
     * @param character the character whose pattern is needed
     * @param characterPatterns the map containing banner patterns
     * @return the 7-line banner pattern for the character
     */
    public static String[] getCharacterPattern(char character, Map<Character, String[]> characterPatterns) {
        String[] pattern = characterPatterns.get(character);
        if (pattern == null) {
            throw new IllegalArgumentException("Pattern not found for character: " + character);
        }
        return pattern;
    }

    /**
     * Renders the banner for the given message.
     *
     * @param message the text to render
     * @param characterPatterns the map containing banner patterns
     */
    public static void displayBannerMessage(String message, Map<Character, String[]> characterPatterns) {
        for (int line = 0; line < 7; line++) {
            StringBuilder builder = new StringBuilder();

            for (int index = 0; index < message.length(); index++) {
                char currentCharacter = message.charAt(index);
                String[] currentPattern = getCharacterPattern(currentCharacter, characterPatterns);
                builder.append(currentPattern[line]);

                if (index < message.length() - 1) {
                    builder.append("  ");
                }
            }

            System.out.println(builder);
        }
    }

    /**
     * Entry point of the program.
     *
     * @param args command-line arguments
     */
    public static void main(String[] args) {
        Map<Character, String[]> characterPatterns = createCharacterPatternMap();
        displayBannerMessage("OOPS", characterPatterns);
    }
}
