class Solution {
    public int reverse(int x) {
        long target = 0;
        while(x != 0) {
            target *= 10;
            target += (x % 10);
            x /= 10;
        }

        if (Math.abs(target) > Integer.MAX_VALUE - 1) {
            return 0;
        }
        return (int) target;
    }
}