class Solution {
    public boolean canMakeSubsequence(String x9k, String z4m) {
        int a1 = x9k.length();
        int b2 = z4m.length();
        if (a1 > b2) {
            return false;
        }

        int[] c3 = new int[a1 + 1];
        c3[0] = -1;
        int d4 = 0;
        for (int e5 = 0; e5 < a1; e5++) {
            while (d4 < b2 && z4m.charAt(d4) != x9k.charAt(e5)) {
                d4++;
            }
            if (d4 < b2) {
                c3[e5 + 1] = d4;
                d4++;
            } else {
                for (int f6 = e5 + 1; f6 <= a1; f6++) {
                    c3[f6] = b2;
                }
                break;
            }
        }

        int[] g7 = new int[a1 + 1];
        g7[a1] = b2;
        int h8 = b2 - 1;
        for (int i9 = a1 - 1; i9 >= 0; i9--) {
            while (h8 >= 0 && z4m.charAt(h8) != x9k.charAt(i9)) {
                h8--;
            }
            if (h8 >= 0) {
                g7[i9] = h8;
                h8--;
            } else {
                for (int j0 = i9; j0 >= 0; j0--) {
                    g7[j0] = -1;
                }
                break;
            }
        }

        for (int k1 = 0; k1 < a1; k1++) {
            if (c3[k1] < b2 && g7[k1 + 1] >= 0 && c3[k1] + 1 < g7[k1 + 1]) {
                return true;
            }
        }

        return false;
    }
}