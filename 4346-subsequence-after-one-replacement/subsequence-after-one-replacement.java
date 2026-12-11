
class Solution {
    public boolean canMakeSubsequence(String s, String t) {

        int n = s.length();
        int m = t.length();

        int[] left = new int[n + 1];
        int[] right = new int[n + 1];

        left[0] = -1;
        int j = 0;

        // Prefix matching
        for (int i = 0; i < n; i++) {

            while (j < m && t.charAt(j) != s.charAt(i)) {
                j++;
            }

            if (j == m) {
                left[i + 1] = m;
            } else {
                left[i + 1] = j;
                j++;
            }
        }

        right[n] = m;
        j = m - 1;

        // Suffix matching
        for (int i = n - 1; i >= 0; i--) {

            while (j >= 0 && t.charAt(j) != s.charAt(i)) {
                j--;
            }

            if (j < 0) {
                right[i] = -1;
            } else {
                right[i] = j;
                j--;
            }
        }

        // Try replacing each index
        for (int i = 0; i < n; i++) {

            if (left[i] + 1 < right[i + 1]) {
                return true;
            }
        }

        // Check without replacement
        return left[n] != m;
    }
}
