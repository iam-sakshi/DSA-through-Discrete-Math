class Solution {
    public int countValidParentheses(int n) {
        int[] catalan = new int[n + 1];

        catalan[0] = 1;

        for (int pairs = 1; pairs <= n; pairs++) {
            for (int left = 0; left < pairs; left++) {
                catalan[pairs] += catalan[left] * catalan[pairs - 1 - left];
            }
        }

        return catalan[n];
    }
}
