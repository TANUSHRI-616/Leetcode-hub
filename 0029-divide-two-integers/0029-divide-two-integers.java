class Solution {
    public int divide(int dividend, int divisor) {

        if(dividend == Integer.MIN_VALUE && divisor == -1) {
            return Integer.MAX_VALUE;
        }

        if(dividend == Integer.MIN_VALUE && divisor == 1) {
            return Integer.MIN_VALUE;
        }

        long divi = Math.abs((long)dividend);
        long n = Math.abs((long)divisor);

        int count = 0;

        while(divi >= n) {
            divi = divi - n;
            count++;
        }

        return (dividend < 0 ^ divisor < 0) ? -count : count;
    }
}