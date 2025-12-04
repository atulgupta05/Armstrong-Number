class Solution {
    public int reverse(int x) {
        long revrseN = 0;
        int lastG;
        // It's safer to avoid Math.abs on Integer.MIN_VALUE, so we'll work with x directly:
        int temp = x;
        while (temp != 0) {
            lastG = temp % 10;
            temp /= 10;
            revrseN = revrseN * 10 + lastG;
        }

        if (revrseN < Integer.MIN_VALUE || revrseN > Integer.MAX_VALUE) return 0;
        return (int) revrseN;
    }
}
