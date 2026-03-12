// Store character patterns
public static Map<Character, String[]> characterPatterns = new HashMap<>();

/**
 * Populates the characterPatterns map with patterns for the digits 0-9.
 * This is a static initialization block to ensure the map is ready when the class is loaded.
 */
static {
    characterPatterns.put('0', new String[]{
        " ***** ",
        "*     *",
        "*     *",
        "*     *",
        "*     *",
        "*     *",
        " ***** "
    });
    // ... patterns for 1-9 would go here ...
}

/**
 * Retrieves the character pattern for a given character.
 * @param character The character to retrieve the pattern for.
 * @return The String array representing the character pattern, or null if not found.
 */
public static String[] getCharacterPattern(char character) {
    return characterPatterns.get(character);
}

/**
 * Renders a message using the stored character patterns.
 * @param message The message to render.
 */
public static void renderMessage(String message) {
    // Determine the height of the banner (all patterns have the same height)
    int bannerHeight = characterPatterns.get('0').length; // Assuming '0' is always present

    // Iterate through each line of the banner
    for (int line = 0; line < bannerHeight; line++) {
        // Iterate through each character in the message
        for (char character : message.toCharArray()) {
            String[] pattern = getCharacterPattern(character);
            if (pattern != null) {
                System.out.print(pattern[line] + " ");
            } else {
                // Handle characters without a defined pattern (e.g., space, punctuation)
                System.out.print("       "); // Print spaces for unknown characters
            }
        }
        System.out.println(); // Move to the next line of the banner
    }
}
public class OOPSBannerApp {
    // Part 2 - Utility Static Methods (code above)

    // Part 3 - Main Method
    public static void main(String[] args) {
        String message = "000"; // The message to display

        System.out.println("Displaying banner for message: " + message);
        // Call the static render method
        renderMessage(message);
    }
}