class Solution {
    public int countGoodArrays(int[] nums) {
        long ans[][] = new long[nums.length][101];
        long res = 0;
        for (int i = 0; i < nums.length; i++) {
            if (i == 0) {
                for (int j = 1; j <= nums[i]; j++) {
                    ans[i][j] = 1;
                }
            } else {
                for (int j = 1; j <= nums[i]; j++) {
                    if (j == 1) {
                        ans[i][j] = ans[i - 1][1] + ans[i - 1][2];
                    } else if (j == 100) {
                        ans[i][j] = ans[i - 1][100] + ans[i - 1][99];
                    } else {
                        ans[i][j] = ans[i - 1][j] + ans[i - 1][j - 1] + ans[i - 1][j + 1];
                    }

                    ans[i][j]=ans[i][j]%(1000000007);
                }
            }
        }

        for (int i = 1; i <= 100; i++) {
            res += ans[nums.length - 1][i];
            res = res % (1000000007);
        }

        return (int) (res);
    }
}
