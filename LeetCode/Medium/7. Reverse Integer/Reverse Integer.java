class Solution {
    public int reverse(int x) {
        int target = 0;
        while(x != 0) {
            if (Math.abs(target) > Integer.MAX_VALUE / 10) {
                return 0;
            }
            target *= 10;
            target += (x % 10);
            x /= 10;
        }

        return target;
    }
}