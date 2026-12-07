# 74. Search a 2D Matrix

- 플랫폼: LeetCode
- 난이도: Medium
- 문제: https://leetcode.com/problems/search-a-2d-matrix

## 문제 설명

You are given an `m x n` integer matrix `matrix` with the following two properties:

- Each row is sorted in non-decreasing order.
- The first integer of each row is greater than the last integer of the previous row.

Given an integer `target`, return `true` <em>if</em> `target` <em>is in</em> `matrix` <em>or</em> `false` <em>otherwise</em>.

You must write a solution in `O(log(m * n))` time complexity.

<strong>Example 1:</strong>

![](https://assets.leetcode.com/uploads/2020/10/05/mat.jpg)

```
Input: matrix = [[1,3,5,7],[10,11,16,20],[23,30,34,60]], target = 3
Output: true
```

<strong>Example 2:</strong>

![](https://assets.leetcode.com/uploads/2020/10/05/mat2.jpg)

```
Input: matrix = [[1,3,5,7],[10,11,16,20],[23,30,34,60]], target = 13
Output: false
```

<strong>Constraints:</strong>

- `m == matrix.length`
- `n == matrix[i].length`
- `1 <= m, n <= 100`
- `-104 <= matrix[i][j], target <= 104`

출처: LeetCode, https://leetcode.com/problems/search-a-2d-matrix
