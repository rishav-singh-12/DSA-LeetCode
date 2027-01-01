class Solution {

    public static boolean happy(int n) {
        if (n == 1) return true;
        if (n == 4) return false;

        int sum = 0;

        while (n > 0) {
            int rem = n % 10;
            sum += rem * rem;
            n /= 10;
        }

        return happy(sum);
    }

    public boolean isHappy(int n) {
        return happy(n);
    }
}