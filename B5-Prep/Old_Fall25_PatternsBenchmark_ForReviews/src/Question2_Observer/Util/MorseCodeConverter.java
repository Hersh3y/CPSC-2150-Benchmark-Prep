package Question2_Observer.Util;

public class MorseCodeConverter
{
    private static final String[] MORSE_CODE = {
        ".-","-...","-.-.","-..",".","..-.",
        "--.","....","..",".---","-.-",".-..",
        "--","-.","---",".--.","--.-",".-.",
        "...","-","..-", "...-",".--","-..-","-.--","--.."
    };

    public static String convertToMorseCode(String message)
    {
        StringBuilder morseMessage = new StringBuilder();
        for (char character : message.toUpperCase().toCharArray()) {
            if (character >= 'A' && character <= 'Z') {
                morseMessage.append(MORSE_CODE[character - 'A']).append(" ");
            } else if (character == ' ') {
                morseMessage.append("/ "); // Use '/' to represent space between words
            }
        }
        return morseMessage.toString().trim();
    }
}
