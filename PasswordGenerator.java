import java.security.SecureRandom;
import java.util.Scanner;

public class PasswordGenerator {

    private static final String LOWER = "abcdefghijklmnopqrstuvwxyz";
    private static final String UPPER = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
    private static final String NUMBERS = "0123456789";
    private static final String SYMBOLS = "!@#$%^&*()-_=+[]{};:,.<>?/|~`";

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        SecureRandom random = new SecureRandom();

        System.out.println("=== Java Password Generator ===");

    
        System.out.print("Enter password length: ");
        int length = sc.nextInt();
        sc.nextLine(); 

        
        System.out.print("Include lowercase letters? (y/n): ");
        boolean useLower = sc.nextLine().equalsIgnoreCase("y");

        System.out.print("Include uppercase letters? (y/n): ");
        boolean useUpper = sc.nextLine().equalsIgnoreCase("y");

        System.out.print("Include numbers? (y/n): ");
        boolean useNumbers = sc.nextLine().equalsIgnoreCase("y");

        System.out.print("Include symbols? (y/n): ");
        boolean useSymbols = sc.nextLine().equalsIgnoreCase("y");

        String charset = "";
        if (useLower) charset += LOWER;
        if (useUpper) charset += UPPER;
        if (useNumbers) charset += NUMBERS;
        if (useSymbols) charset += SYMBOLS;

        if (charset.isEmpty()) {
            System.out.println("Error: At least one character type must be selected.");
            return;
        }

        String password = generatePassword(length, charset, random);
        System.out.println("Generated password: " + password);
    }

    private static String generatePassword(int length, String charset, SecureRandom random) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < length; i++) {
            int index = random.nextInt(charset.length());
            sb.append(charset.charAt(index));
        }
        return sb.toString();
    }
}
