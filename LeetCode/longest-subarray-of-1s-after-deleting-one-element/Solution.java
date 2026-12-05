import java.util.*;

class Solution {
    public int longestSubarray(int[] nums) {
        int[] leftConsecutiveArr = new int[nums.length];
        int[] rightConsecutiveArr = new int[nums.length];

        leftConsecutiveArr[0] = nums[0];
        rightConsecutiveArr[nums.length-1] = nums[nums.length-1];
        int ans = 0;

        if(nums.length == 1) {
            return 0;
        }

        for(int i = 1; i < nums.length; i++) {
            if(nums[i] == 1) {
                leftConsecutiveArr[i] = leftConsecutiveArr[i-1] + 1;
            }
        }

        for(int i = nums.length -2; i >= 0; i--) {
            if(nums[i] == 1) {
                rightConsecutiveArr[i] = rightConsecutiveArr[i+1] + 1;

            }
        }

        for(int i = 1; i < nums.length-1; i++) {
            ans = Math.max(ans, leftConsecutiveArr[i-1] + rightConsecutiveArr[i+1]);
        }


        ans = Math.max(ans, rightConsecutiveArr[1]);
        ans = Math.max(ans, leftConsecutiveArr[nums.length-2]);


        return ans;
    }
}
