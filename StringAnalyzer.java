
public class StringAnalyzer {

    public static boolean isPalindrome(String text) {
        if (text == null) {
            return false;
        }
        text = text.replaceAll("\\s+", "").toLowerCase();
        return text.equals(new StringBuilder(text).reverse().toString());
    }

    public static int countVowels(String input) {
        if (input == null) return 0;
        String vowels = "aeiouAEIOUаеєиіїоуюяАЕЄИІЇОУЮЯ";
        int count = 0;
        for (char c : input.toCharArray()) {
            if (vowels.indexOf(c) >= 0) {
                count++;
            }
        }
        return count;
    }

    public static boolean containsDigits(String input) { // 👈 исправлено с ContainsDigits
        if (input == null) return false;
        for (char c : input.toCharArray()) {
            if (Character.isDigit(c)) {
                return true;
            }
        }
        return false;
    }
}
