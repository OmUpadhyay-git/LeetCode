class Solution {
    public int nthUglyNumber(int n, int a, int b, int c) {
        long q1 = 1L;
        long q2 = 2_000_000_000L;
        long m1 = z9(a, b);
        long m2 = z9(b, c);
        long m3 = z9(a, c);
        long m4 = z9(m1, c);

        while (q1 < q2) {
            long k7 = q1 + (q2 - q1) / 2L;
            long v8 = k7 / a + k7 / b + k7 / c
                    - k7 / m1 - k7 / m2 - k7 / m3
                    + k7 / m4;
            if (v8 >= n) {
                q2 = k7;
            } else {
                q1 = k7 + 1L;
            }
        }
        return (int) q1;
    }

    private long x4(long p1, long p2) {
        while (p2 != 0L) {
            long r5 = p1 % p2;
            p1 = p2;
            p2 = r5;
        }
        return p1;
    }

    private long z9(long w1, long w2) {
        return (w1 / x4(w1, w2)) * w2;
    }
}