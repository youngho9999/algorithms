# 347. Top K Frequent Elements

- 플랫폼: LeetCode
- 난이도: Medium
- 문제: https://leetcode.com/problems/top-k-frequent-elements

## 문제 설명

Given an integer array `nums` and an integer `k`, return <em>the</em> `k` <em>most frequent elements</em>. You may return the answer in <strong>any order</strong>.

<strong>Example 1:</strong>

<strong>Input:</strong> nums = \[1,1,1,2,2,3\], k = 2

<strong>Output:</strong> \[1,2\]

<strong>Example 2:</strong>

<strong>Input:</strong> nums = \[1\], k = 1

<strong>Output:</strong> \[1\]

<strong>Example 3:</strong>

<strong>Input:</strong> nums = \[1,2,1,2,1,2,3,1,3,2\], k = 2

<strong>Output:</strong> \[1,2\]

<strong>Constraints:</strong>

- `1 <= nums.length <= 105`
- `-104 <= nums[i] <= 104`
- `k` is in the range `[1, the number of unique elements in the array]`.
- It is <strong>guaranteed</strong> that the answer is <strong>unique</strong>.

<strong>Follow up:</strong> Your algorithm's time complexity must be better than `O(n log n)`, where n is the array's size.

출처: LeetCode, https://leetcode.com/problems/top-k-frequent-elements
