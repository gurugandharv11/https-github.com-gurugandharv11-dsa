class Solution {
    public int numDistinct(String s, String t) {

        int n = s.length();
        int m = t.length();

        int[][] dp = new int[n][m];
        for (int[] row : dp)
            Arrays.fill(row, -1);

        return count(dp, n - 1, m - 1, s, t);
    }

    private int count(int[][] dp, int i, int j, String s, String t) {

        if (j < 0) return 1;
        if (i < 0) return 0;

        if (dp[i][j] != -1)
            return dp[i][j];

        if (s.charAt(i) == t.charAt(j))
            return dp[i][j] =
                    count(dp, i - 1, j - 1, s, t)
                  + count(dp, i - 1, j, s, t);

        return dp[i][j] =
                count(dp, i - 1, j, s, t);
    }
}