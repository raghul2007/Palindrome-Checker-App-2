public class UseCase3PalindromeCheckerApp {

    public static void main(String[] args) {

        String input = "level";
        String reverse = "";

        for(int i = input.length()-1; i >= 0; i--){
            reverse += input.charAt(i);
        }

        if(input.equals(reverse))
            System.out.println("Palindrome");
        else
            System.out.println("Not Palindrome");
    }
}