import java.util.*;
class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {

        int m = matrix.length;
        int n = matrix[0].length;

        if(target < matrix[0][0] || target > matrix[m-1][n-1]) {
            return false;
        }

        int lo = 0; int hi = m-1;
        int mid = 0;
        while(lo <= hi) {
            mid = (lo+hi) >>> 1;

            if(matrix[mid][0] > target) {
                hi = mid - 1;
            } else {
                if(mid == m-1) {
                    break;
                }
                if(matrix[mid+1][0] <= target) {
                    lo = mid + 1;
                } else {
                    break;
                }
            }
        }


        return doesContainTarget(matrix[mid], target);

    }

    private boolean doesContainTarget(int[] arr, int target) {
        int lo = 0;
        int hi = arr.length - 1;

        while(lo <= hi) {
            int mid = (lo+hi) >>> 1;
            if(arr[mid] == target) {
                return true;
            } else if(arr[mid] > target) {
                hi = mid - 1;
            } else {
                lo = mid + 1;
            }
        }

        return false;

    }
}
