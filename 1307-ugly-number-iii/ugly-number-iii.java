class Solution {
    public int nthUglyNumber(int n, int a, int b, int c) {
        long low = Math.min(a, Math.min(b, c));
        long high = (long) Math.min(a, Math.min(b, c)) * n;

        long lcmAB = (long) a * b / gcd(a, b);
        long lcmBC = (long) b * c / gcd(b, c);
        long lcmAC = (long) a * c / gcd(a, c);

        long lcmABC = lcm(lcmAB, c);

        while (low < high) {
            long mid = low + (high - low) / 2;

            long count = (mid / a) + (mid / b) + (mid / c)
                    - (mid / lcmAB) - (mid / lcmBC) - (mid / lcmAC)
                    + (mid / lcmABC);

            if (count >= n) {
                high = mid;
            } else {
                low = mid + 1;
            }
        }

        return (int) low;
    }

    public long gcd(long a, long b) {
        while (b != 0) {
            long temp = b;
            b = a % b;
            a = temp;
        }
        return a;
    }

    public long lcm(long a, long b) {
        return a / gcd(a, b) * b;
    }
}