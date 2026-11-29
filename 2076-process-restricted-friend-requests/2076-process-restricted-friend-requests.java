class Solution {
    private int[] p9k;
    private int[] r4m;

    private int z2x(int v7q) {
        if (p9k[v7q] != v7q) {
            p9k[v7q] = z2x(p9k[v7q]);
        }
        return p9k[v7q];
    }

    private void w8n(int a1b, int c3d) {
        int e5f = z2x(a1b);
        int g7h = z2x(c3d);
        if (e5f == g7h) {
            return;
        }
        if (r4m[e5f] < r4m[g7h]) {
            p9k[e5f] = g7h;
        } else if (r4m[e5f] > r4m[g7h]) {
            p9k[g7h] = e5f;
        } else {
            p9k[g7h] = e5f;
            r4m[e5f]++;
        }
    }

    public boolean[] friendRequests(int n, int[][] restrictions, int[][] requests) {
        p9k = new int[n];
        r4m = new int[n];
        for (int i0j = 0; i0j < n; i0j++) {
            p9k[i0j] = i0j;
        }

        int k1l = requests.length;
        boolean[] m3n = new boolean[k1l];

        for (int o5p = 0; o5p < k1l; o5p++) {
            int q6r = z2x(requests[o5p][0]);
            int s8t = z2x(requests[o5p][1]);

            if (q6r == s8t) {
                m3n[o5p] = true;
                continue;
            }

            boolean u2v = true;
            for (int y9z = 0; y9z < restrictions.length; y9z++) {
                int x1w = z2x(restrictions[y9z][0]);
                int y2x = z2x(restrictions[y9z][1]);

                if ((x1w == q6r && y2x == s8t) || (x1w == s8t && y2x == q6r)) {
                    u2v = false;
                    break;
                }
            }

            if (u2v) {
                w8n(q6r, s8t);
                m3n[o5p] = true;
            }
        }

        return m3n;
    }
}