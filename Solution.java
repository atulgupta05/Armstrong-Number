class Solution {
    public int countDigit(int n) {
        int cnt = (int)(Math.log10(n) + 1);
        return cnt;
    }
}