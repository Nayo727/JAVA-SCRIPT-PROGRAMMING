import java.util.Scanner;

public class SubstringReplace {


    public static int[] findOccurrences(String text, String substring) {
        int[] positions = new int[text.length()];
        int index = 0;
        int count = 0;
        

        while ((index = text.indexOf(substring, index)) != -1) {
            positions[count] = index;
            count++;
            index += substring.length(); // move past the current match
        }
        

        int[] result = new int[count];
        System.arraycopy(positions, 0, result, 0, count);
        return result;
    }


    public static String manualReplace(String text, String substring, String replacement) {
        int[] positions = findOccurrences(text, substring);
        StringBuilder newText = new StringBuilder();
        int lastPos = 0;
        

        for (int i = 0; i < positions.length; i++) {

            newText.append(text, lastPos, positions[i]);

            newText.append(replacement);

            lastPos = positions[i] + substring.length();
        }
        

        newText.append(text.substring(lastPos));
        
        return newText.toString();
    }


    public static boolean compareWithBuiltInReplace(String text, String substring, String replacement) {
        String manualResult = manualReplace(text, substring, replacement);
        String builtInResult = text.replace(substring, replacement);
        return manualResult.equals(builtInResult);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        

        System.out.println("Enter the main text:");
        String text = scanner.nextLine();
        
        System.out.println("Enter the substring to find and replace:");
        String substring = scanner.nextLine();
        
        System.out.println("Enter the replacement substring:");
        String replacement = scanner.nextLine();
        

        String manualResult = manualReplace(text, substring, replacement);
        

        boolean isEqual = compareWithBuiltInReplace(text, substring, replacement);
        
		
        System.out.println("\n--- Results ---");
        System.out.println("Original text: " + text);
        System.out.println("Manual replacement result: " + manualResult);
        System.out.println("Built-in replace() result: " + text.replace(substring, replacement));
        System.out.println("Do the manual and built-in results match? " + isEqual);
    }
}
