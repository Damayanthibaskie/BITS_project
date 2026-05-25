public class ReverseString {
    public static void main(String[] args) {

        String str = "Hello";
        String reverse = "";

        // Reversing the string
        for (int i = str.length() - 1; i >= 0; i--) {
            reverse = reverse + str.charAt(i);
        }

        // Displaying the reversed string
        System.out.println("Original String: " + str);
        System.out.println("Reversed String: " + reverse);
    }
} 
 
