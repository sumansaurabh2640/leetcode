
class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int m = s.length();
        int n = t.length();

        int[] left = new int[m + 1];
        int[] right = new int[m + 1];

        left[0] = 0;

        // Match prefix of s in t
        for (int i = 0; i < m; i++) {
            int j = left[i];

            while (j < n && t.charAt(j) != s.charAt(i)) {
                j++;
            }

            left[i + 1] = (j == n) ? n + 1 : j + 1;
        }

        right[m] = n;

        // Match suffix of s in t
        for (int i = m - 1; i >= 0; i--) {
            int j = right[i + 1] - 1;

            while (j >= 0 && t.charAt(j) != s.charAt(i)) {
                j--;
            }

            right[i] = j;
        }

        // Try replacing at most one character
        for (int i = 0; i < m; i++) {
            if (left[i] < right[i + 1]) {
                return true;
            }
        }

        // Check if s is already a subsequence of t
        return left[m] <= n;
    }
}
