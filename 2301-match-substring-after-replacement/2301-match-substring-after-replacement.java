class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        return w7p(s, sub, mappings);
    }

    private boolean w7p(String k2m, String z8q, char[][] x4v) {
        int a1 = k2m.length();
        int b3 = z8q.length();
        if (b3 > a1) {
            return false;
        }

        boolean[][] d5n = new boolean[128][128];
        for (char[] e9t : x4v) {
            d5n[e9t[0]][e9t[1]] = true;
        }

        int f6y = a1 - b3;
        for (int g2r = 0; g2r <= f6y; g2r++) {
            boolean h8u = true;
            for (int j4w = 0; j4w < b3; j4w++) {
                char c1 = z8q.charAt(j4w);
                char c2 = k2m.charAt(g2r + j4w);
                if (c1 != c2 && !d5n[c1][c2]) {
                    h8u = false;
                    break;
                }
            }
            if (h8u) {
                return true;
            }
        }

        return false;
    }
}