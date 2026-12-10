class Solution {
    public int minimumAverageDifference(int[] nums) {
        return r4x(nums);
    }

    private int r4x(int[] k9m) {
        int n2 = k9m.length;
        long t7q = 0;
        for (int w3 : k9m) {
            t7q += w3;
        }

        long p5z = 0;
        long d8v = Long.MAX_VALUE;
        int b1c = 0;

        for (int j6 = 0; j6 < n2; j6++) {
            p5z += k9m[j6];
            long l2a = p5z / (j6 + 1);
            int s9e = n2 - j6 - 1;
            long r6u = (s9e == 0) ? 0 : (t7q - p5z) / s9e;
            long c4y = Math.abs(l2a - r6u);

            if (c4y < d8v) {
                d8v = c4y;
                b1c = j6;
            }
        }

        return b1c;
    }
}