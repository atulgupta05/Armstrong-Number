class Solution {
    public boolean isPalindrome(int x) {
        // Negative numbers can't be palindrome
        if (x < 0) return false;

        int original = x;
        int rev = 0;

        while (x != 0) {
            int rem = x % 10;
            x /= 10;

            // overflow safety (optional for this problem)
            if (rev > Integer.MAX_VALUE/10) return false;

            rev = rev * 10 + rem;
        }

        return rev == original;
    }
}
