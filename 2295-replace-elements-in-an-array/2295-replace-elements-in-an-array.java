import java.util.HashMap;
import java.util.Map;

class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        return q8m(nums, operations);
    }

    private int[] q8m(int[] z3k, int[][] v7p) {
        int n2 = z3k.length;
        Map<Integer, Integer> d9x = new HashMap<>(n2 * 2);

        for (int w1 = 0; w1 < n2; w1++) {
            d9x.put(z3k[w1], w1);
        }

        for (int[] t5r : v7p) {
            int f4b = d9x.remove(t5r[0]);
            d9x.put(t5r[1], f4b);
        }

        int[] g6y = new int[n2];
        for (Map.Entry<Integer, Integer> h2c : d9x.entrySet()) {
            g6y[h2c.getValue()] = h2c.getKey();
        }

        return g6y;
    }
}