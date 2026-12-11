# 130. Surrounded Regions

- 플랫폼: LeetCode
- 난이도: Medium
- 문제: https://leetcode.com/problems/surrounded-regions

## 문제 설명

You are given an `m x n` matrix `board` containing <strong>letters</strong> `'X'` and `'O'`, <strong>capture regions</strong> that are <strong>surrounded</strong>:

- <strong>Connect</strong>: A cell is connected to adjacent cells horizontally or vertically.
- <strong>Region</strong>: To form a region <strong>connect every</strong> `'O'` cell.
- <strong>Surround</strong>: A region is surrounded if none of the `'O'` cells in that region are on the edge of the board. Such regions are <strong>completely enclosed</strong> by `'X'` cells.

To capture a <strong>surrounded region</strong>, replace all `'O'`s with `'X'`s <strong>in-place</strong> within the original board. You do not need to return anything.

<strong>Example 1:</strong>

<strong>Input:</strong> board = \[\["X","X","X","X"\],\["X","O","O","X"\],\["X","X","O","X"\],\["X","O","X","X"\]\]

<strong>Output:</strong> \[\["X","X","X","X"\],\["X","X","X","X"\],\["X","X","X","X"\],\["X","O","X","X"\]\]

<strong>Explanation:</strong>

![](https://assets.leetcode.com/uploads/2021/02/19/xogrid.jpg)

In the above diagram, the bottom region is not captured because it is on the edge of the board and cannot be surrounded.

<strong>Example 2:</strong>

<strong>Input:</strong> board = \[\["X"\]\]

<strong>Output:</strong> \[\["X"\]\]

<strong>Constraints:</strong>

- `m == board.length`
- `n == board[i].length`
- `1 <= m, n <= 200`
- `board[i][j]` is `'X'` or `'O'`.

출처: LeetCode, https://leetcode.com/problems/surrounded-regions
