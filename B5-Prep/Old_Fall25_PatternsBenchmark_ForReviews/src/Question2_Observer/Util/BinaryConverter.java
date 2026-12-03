package Question2_Observer.Util;

public class BinaryConverter
{
    public static String convertToBinary(String message) {
        StringBuilder binaryMessage = new StringBuilder();
        for (char character : message.toCharArray()) {
            String binaryString = String.format("%8s", Integer.toBinaryString(character)).replace(' ', '0');
            binaryMessage.append(binaryString).append(" ");
        }
        return binaryMessage.toString().trim();
    }


}
