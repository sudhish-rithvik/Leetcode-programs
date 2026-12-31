class Solution {
    public int[] validSequence(String word1, String word2) {
        int n = word1.length();
        int m = word2.length();

        int[] suffix = new int[m + 1];
        Arrays.fill(suffix, -1);
        suffix[m] = n;

        int j = m - 1;

        for (int i = n - 1; i >= 0 && j >= 0; i--) {
            if (word1.charAt(i) == word2.charAt(j)) {
                suffix[j--] = i;
            }
        }

        int[] ans = new int[m];
        boolean changed = false;
        j = 0;

        for (int i = 0; i < n && j < m; i++) {
            if (word1.charAt(i) == word2.charAt(j)) {
                ans[j++] = i;
            } else if (!changed && i < suffix[j + 1]) {
                ans[j++] = i;
                changed = true;
            }
        }

        return j == m ? ans : new int[0];
    }
}