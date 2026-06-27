package Strings;

public class ReverseString {

    public static void reverse(char[] characters) {
        int left = 0;
        int right = characters.length - 1;

        while (left < right) {
            // Swap characters from both ends moving toward center.
            char temp = characters[left];
            characters[left] = characters[right];
            characters[right] = temp;
            left++;
            right--;
        }
    }

    public static void main(String[] args) {
        char[] word = {'h', 'e', 'l', 'l', 'o'};
        reverse(word);
        System.out.println(word);
    }
}
