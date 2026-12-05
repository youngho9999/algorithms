# 1493. Longest Subarray of 1's After Deleting One Element

- 플랫폼: LeetCode
- 난이도: Medium
- 문제: https://leetcode.com/problems/longest-subarray-of-1s-after-deleting-one-element

## 문제 설명

You are given a binary array `nums`, you should delete <strong>one</strong> element from it.

Return the size of the <strong>longest non-empty subarray</strong> containing only 1's in the resulting array. Return 0 if there is no such <strong>subarray</strong>.

<strong>Example 1:</strong>

```
Input: nums = [1,1,0,1]
Output: 3
Explanation: After deleting the number in position 2, [1,1,1] contains 3 numbers with value of 1's.
```

<strong>Example 2:</strong>

```
Input: nums = [0,1,1,1,0,1,1,0,1]
Output: 5
Explanation: After deleting the number in position 4, [0,1,1,1,1,1,0,1] longest subarray with value of 1's is [1,1,1,1,1].
```

<strong>Example 3:</strong>

```
Input: nums = [1,1,1]
Output: 2
Explanation: You must delete one element.
```

<strong>Constraints:</strong>

- `1 <= nums.length <= 105`
- `nums[i]` is either 0 or 1.

출처: LeetCode, https://leetcode.com/problems/longest-subarray-of-1s-after-deleting-one-element
