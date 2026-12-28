class Solution {
    public int reverse(int x) {
        int res = 0;
        int max = Integer.MAX_VALUE / 10;
        int min = Integer.MIN_VALUE / 10;

        while (x != 0) {
            int digit = x % 10;
            x /= 10;

            if (res > max || (res == max && digit > 7)) return 0;
            if (res < min || (res == min && digit < -8)) return 0;

            res = res * 10 + digit;
        }

        return res;
    }
}