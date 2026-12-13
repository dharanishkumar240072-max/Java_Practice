import java.util.Scanner;

public class VowelCounter {

    public static int countVowels(String str) {
        if (str == null) {
            return 0;
        }
        int count = 0;
        String lower = str.toLowerCase();

        for (int i = 0; i < lower.length(); i++) {
            char ch = lower.charAt(i);
            if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') {
                count++;
            }
        }
        return count;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String input = scanner.nextLine();

        System.out.println("Number of vowels: " + countVowels(input));
        scanner.close();
    }
}
