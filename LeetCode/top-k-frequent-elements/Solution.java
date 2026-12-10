import java.util.Arrays;

class Solution {
    public int[] topKFrequent(int[] nums, int k) {

        int[][] countArr = new int[30000][2];
        for(int x : nums) {
            countArr[x+10000][0]++;
            countArr[x+10000][1] = x+10000;
        }

        Arrays.sort(countArr,(x,y) -> y[0] - x[0]);
        int[] ans = new int[k];
        
        for(int i = 0; i < k; i++) {
            ans[i] = countArr[i][1] - 10000;
        }
        
        return ans;
    }
}
