
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class StringAnalyzerTest {

    @Test
    void testIsPalindrome_SimpleCase(){
        assertTrue(StringAnalyzer.isPalindrome("level"));
    }

    @Test
    void testIsPalindrome_WithSpaces(){
        assertTrue(StringAnalyzer.isPalindrome("A man a plan a canal Panama"));
    }

    @Test
    void testIsPalindrome_NonPalindrome(){
        assertFalse(StringAnalyzer.isPalindrome("Hello"));
    }

    @Test
    void testIsPalindrome_EmptyAndNull(){
        assertTrue(StringAnalyzer.isPalindrome(""));
        assertFalse(StringAnalyzer.isPalindrome(null));
    }

    @Test
    void testCountVowels_EnglishOnly(){
        assertEquals(3, StringAnalyzer.countVowels("Examples"));
    }

    @Test
    void testCountVowels_MixedCase(){
        assertEquals(2, StringAnalyzer.countVowels("Testing"));
        assertEquals(12, StringAnalyzer.countVowels("AaEeIiOoUuYy"));
    }

    @Test
    void testCountVowels_UkrainianAndEnglish(){
        assertEquals(4, StringAnalyzer.countVowels("Якісний тест"));
    }

    @Test
    void testCountVowels_NoVowels() {
        assertEquals(0, StringAnalyzer.countVowels("rhythm"));
        assertEquals(0, StringAnalyzer.countVowels("1234556"));
    }

    @Test
    void testCountVowels_EmptyAndNull() {
        assertEquals(0, StringAnalyzer.countVowels(""));
        assertEquals(0, StringAnalyzer.countVowels(null));
    }

    @Test
    void testContainsDigits_WithDigits(){
        assertTrue(StringAnalyzer.containsDigits("asfasdg56awet"));
        assertTrue(StringAnalyzer.containsDigits("456"));
        assertTrue(StringAnalyzer.containsDigits("5a"));
    }

    @Test
    void testContainsDigits_NoDigits() {
        assertFalse(StringAnalyzer.containsDigits("StringTest"));
        assertFalse(StringAnalyzer.containsDigits(""));
        assertFalse(StringAnalyzer.containsDigits("@#$!%$"));
    }

    @Test
    void testContainsDigits_Null() {
        assertFalse(StringAnalyzer.containsDigits(null));
    }
}
