class Solution {
    public boolean isArmstrong(int n) {
        int dup = n;
        int sum = 0;
        int digi = (int) (Math.log10(n) + 1);
        while (n > 0) {
            int rem = n % 10;
            n = n / 10;
            sum = sum + (int) Math.pow(rem, digi);

        }
        return (dup == sum);
    }
}