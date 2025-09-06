/* 
Name          :- Raj Hasmukhbhai Patel  
Enrollment No :- 230180107048 
Sem           :- 4 
Experiment No :- 4 
Questione No  :- 1
*/
class CheckPalindrome {
    public static String reverse(String word) {
        return new StringBuilder(word).reverse().toString();
    }

    public static boolean isPalindrome(String word) {
        return word.equalsIgnoreCase(reverse(word));
    }

    public static void main(String[] args) {

        if (args.length != 5) {
            System.out.println("Please provide exactly 5 words as command line arguments.");
            return;
        }

        for (String word : args) {
            String reversedWord = reverse(word);
            boolean palindrome = isPalindrome(word);


            System.out.println("Original Word: " + word);
            System.out.println("Reversed Word: " + reversedWord);
            System.out.println("Palindrome: " + (palindrome ? "Yes" : "No"));
            System.out.println();
        }
    }
}
