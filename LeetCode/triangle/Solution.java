import java.util.*;

class Solution {



    public int minimumTotal(List<List<Integer>> triangle) {

        int[][] dp = new int[triangle.size()][triangle.get(triangle.size()-1).size()];
        for(int[] row : dp) {
            Arrays.fill(row, Integer.MAX_VALUE);
        }

        dp[0][0] = triangle.get(0).get(0);

        for(int level = 1; level < triangle.size(); level++) {
            for(int index = 0 ; index <= level; index++) {
                
                if(index != 0) {
                    dp[level][index] = Math.min(dp[level][index], dp[level-1][index-1] + triangle.get(level).get(index));
                }
                
                if(index != level) {
                    dp[level][index] = Math.min(dp[level][index], dp[level-1][index] + triangle.get(level).get(index));
                }
                
            }
        }
        
        int minAnswer = Integer.MAX_VALUE;
        for(int sum : dp[dp.length-1]) {
            minAnswer = Math.min(sum, minAnswer);
        }
        
        return minAnswer;
    }


    
}
