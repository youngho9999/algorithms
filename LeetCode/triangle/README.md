# 120. Triangle

- 플랫폼: LeetCode
- 난이도: Medium
- 문제: https://leetcode.com/problems/triangle

## 문제 설명

Given a `triangle` array, return <em>the minimum path sum from top to bottom</em>.

For each step, you may move to an adjacent number of the row below. More formally, if you are on index `i` on the current row, you may move to either index `i` or index `i + 1` on the next row.

<strong>Example 1:</strong>

```
Input: triangle = [[2],[3,4],[6,5,7],[4,1,8,3]]
Output: 11
Explanation: The triangle looks like:
   2
  3 4
 6 5 7
4 1 8 3
The minimum path sum from top to bottom is 2 + 3 + 5 + 1 = 11 (underlined above).
```

<strong>Example 2:</strong>

```
Input: triangle = [[-10]]
Output: -10
```

<strong>Constraints:</strong>

- `1 <= triangle.length <= 200`
- `triangle[0].length == 1`
- `triangle[i].length == triangle[i - 1].length + 1`
- `-104 <= triangle[i][j] <= 104`

<strong>Follow up:</strong> Could you do this using only `O(n)` extra space, where `n` is the total number of rows in the triangle?

출처: LeetCode, https://leetcode.com/problems/triangle
