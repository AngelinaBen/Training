package day8;

public class PalindromeRecursion {
    static int reverse(int n, int rev) {
        if (n == 0) {
            return rev;
        }
        return reverse(n / 10, (rev * 10) + (n % 10));}
    static boolean isPalindrome(int num) {
        if (num < 0) {
            return false;
        }
        return num == reverse(num, 0);
    
    } public static void main(String[] args) {
        int num=202; 

        if (isPalindrome(num)) {
            System.out.println(num + " is palindrome.");
        } else {
        	
            System.out.println("is not palindrome");
        }
    }
    
    
    
    
    
}




