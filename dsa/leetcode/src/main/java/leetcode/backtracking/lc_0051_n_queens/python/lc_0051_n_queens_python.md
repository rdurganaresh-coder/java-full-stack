[← Back to Backtracking](../../README.md)

# 🧩 #51 — N-Queens (Python)

## 📖 Problem Statement

The **n-queens** puzzle is the problem of placing `n` queens on an `n x n` chessboard such that no two queens attack each other.

Given an integer `n`, return _all distinct solutions to the**n-queens puzzle**_. You may return the answer in **any order**.

Each solution contains a distinct board configuration of the n-queens' placement, where `'Q'` and `'.'` both indicate a queen and an empty space, respectively.

**Example 1:**

![](../java/images/lc_0051_n_queens_img1.jpg)
    
    
    **Input:** n = 4
    **Output:** [[".Q..","...Q","Q...","..Q."],["..Q.","Q...","...Q",".Q.."]]
    **Explanation:** There exist two distinct solutions to the 4-queens puzzle as shown above
    

**Example 2:**
    
    
    **Input:** n = 1
    **Output:** [["Q"]]
    

**Constraints:**

  * `1 <= n <= 9`

---

## 🐍 Python Solutions

**Python tests:** [`Solution0051_NQueens_Approach1_test.py`](../../../../../../test/python/backtracking/lc_0051_n_queens/Solution0051_NQueens_Approach1_test.py) · [`Solution0051_NQueens_Approach2_test.py`](../../../../../../test/python/backtracking/lc_0051_n_queens/Solution0051_NQueens_Approach2_test.py)

### 🐍 Python 1: 🛠🧭 General Approach for all Backtracking Questions — [`Solution0051_NQueens_Approach1.py`](./Solution0051_NQueens_Approach1.py)

#### 📝 Explanation

Inspired by **https://leetcode.com/u/issac3/**

**General Approach to Backtracking Problems in Java**

> # With this approach you can solve any Backtracking question
- Backtracking is a foundational technique in algorithm design where we incrementally build a solution and backtrack when a constraint is violated or a goal is met. Problems like generating subsets, permutations, or combinations often follow a common recursive template.
- Below are some of the most common LeetCode backtracking problems, along with intuitive explanations and links to the problem pages.

---

**1. 🔢 Subsets**

https://leetcode.com/problems/subsets?envType=problem-list-v2&envId=backtracking

**Description**

- Generate all possible subsets (the power set) of a given list of distinct integers. At each step, choose to include or exclude the current element, exploring both paths recursively.

**Backtracking Idea**

- Track the current subset and start index. For each index, either include the number or move on without it.

**2. ♻ Subsets II (With Duplicates)**

https://leetcode.com/problems/subsets-ii/description/?envType=problem-list-v2&envId=backtracking
**Description**

- Same as Subsets, but the input array may have duplicates. You must avoid duplicate subsets in the result.

**Backtracking Idea**

- Sort the array. While looping, skip elements that are the same as the previous one at the same recursive depth.

**3. 🔁 Permutations**

https://leetcode.com/problems/permutations/description/?envType=problem-list-v2&envId=backtracking
**Description**

- Return all possible permutations of the given distinct integers. Each number must be used once in every permutation.

**Backtracking Idea**

- Track used elements and build permutations by choosing every unused number at each level.

**4. 🌀 Permutations II (With Duplicates)**

https://leetcode.com/problems/permutations-ii/description/
**Description**

- Return all unique permutations for a list of numbers that may contain duplicates.

**Backtracking Idea**

- Sort the input. Use a boolean array to mark used elements. Skip duplicates unless the previous duplicate has already been used in the current branch.

**5. ➕ Combination Sum**

https://leetcode.com/problems/combination-sum/description/
**Description**

- Given a list of positive integers (no duplicates) and a target number, find all unique combinations that sum to the target. You can use the same number multiple times.

**Backtracking Idea**

- At each step, choose the current number and recurse with updated target. Keep the index unchanged to reuse numbers.

**6. ➖ Combination Sum II (Single Use, With Duplicates)**

https://leetcode.com/problems/combination-sum/description/
**Description**

- Similar to Combination Sum, but numbers can only be used once, and duplicates in input may exist. Avoid duplicate combinations in output.

**Backtracking Idea**

- Sort the array. Skip duplicates at the same recursive level. Increment the index to avoid reusing the same number.

**7.🎯Combination Sum III**

https://leetcode.com/problems/combination-sum-iii/description/
**Description**

- Find all valid combinations of *k distinct numbers (1 to 9)* that sum up to a given target n`. Each number can be used at most once.

**Backtracking Idea**

- Start from 1 and try all numbers up to 9. Track the current path and total sum. Stop exploring further if:
1. the sum exceeds n, or
2. the path has more than k numbers.

When the path contains exactly k numbers and sums to n, add it to the result.

**8.🚀 Combination Sum IV (DP is being used in this question)**

https://leetcode.com/problems/combination-sum-iv/
🔢 Problem Type: DP + Memoization (Top-Down)
**🧠 Intuition**

We are given a set of numbers, and we can reuse them unlimited times to form sequences whose sum equals the target.
But unlike Combination Sum I/II, here order matters, so [1,2] and [2,1] are different.

**Approach: Backtracking + Memoization**

We use recursion to try each number and explore all combinations that lead to the target.
To avoid recomputation, we memoize results using a dp[] array where dp[sum] stores the number of ways to reach target from sum.

**9.🧩 Palindrome Partitioning**

https://leetcode.com/problems/palindrome-partitioning/
**Description**

- Partition a string such that every substring in the partition is a palindrome. Return all possible palindrome partitions.
**Backtracking Idea**

1. Try all partitions from the current index. Only proceed when the substring is a palindrome. Backtrack once all splits are explored.

**10.⚙ Generate Parentheses**

https://leetcode.com/problems/generate-parentheses/
**Description**

- Given n pairs of parentheses, write a function to generate all combinations of well-formed parentheses.

**🔍 Intuition**

- We want to generate all valid combinations of n pairs of parentheses.
Key constraint:
- A closing ) cannot appear before its corresponding opening (.

**🔄 Approach (Backtracking)**

We use a recursive backtracking approach that maintains:

- open: how many '(' we can still use
- close: how many ')' we can still use

At every step:
- We can add '(' if open > 0
- We can add ')' if close > open (to maintain validity)

**These are a few other standard backtracking questions.**

**11. 👑 N-Queens I**

https://leetcode.com/problems/n-queens/
The N-Queens problem is a commonly asked backtracking question and a true test of your recursive thinking. It’s not just about generating combinations—it's about placing things in a grid while satisfying constraints.

**🔍 Problem Summary**

You are asked to place n queens on an n x n chessboard such that no two queens attack each other. Queens can attack vertically, horizontally, and diagonally. Your goal is to return all possible valid board configurations.

**🧠 Intuition**

The idea is simple:
- place one queen in each row, trying every column, and backtrack if it causes conflicts. If you reach the end (i.e., all rows are filled safely), you’ve found a valid configuration.

**Let's Keep it Simple**

I will try to make you understand in the easiest way possible
1. The question wants us to indentify all the possible positions of queen on a n x n board.
2. we just have to place the queen and when there is no place left anymore for the queen, return the board.
3. It's obvious that you have to make a function to check whether queen can we placed at a particular position or not(board[i][j]).
4. By safe, I mean that we have to check that no queen can attack one another.
5. This will be simple as we just have to check the 8 neighbours.
6. *Although is our approach we are going row wise so since the row below the curr row are not yet filled there is no point in checking below neighbours of a particular position.*

> # Now you have a clear picture of why backtracking is being used here as we have to return all possible combinations of placement of queen onto the board, hence backtracking.

**⚖ Let's Implement**

1. Just create an n x n matrix
2. fill in wiht '.' indicating empty position.
3. call out generate function(refer code).
4. we have made a row pointer in our generate function which tracks wheter we are inside the board range or not.
5. if(ouside) just return the board.
6. Now just a use a for loop to iterate over the current row's columns

7. If we've placed queens in all rows (row == n), we convert the current char[][] board to a list of strings and store it in res.
8. Otherwise, for each column in the current row, we check if it's safe to place a queen.
9. If it's safe, we place it, recurse to the next row, and then backtrack by removing the queen.
**10. That's it ✅, Let's Code.**

_Explanation source: [original post](https://leetcode.com/problems/n-queens/solutions/7036086/)_

```python
class Solution0051_NQueens_Approach1:
    def solveNQueens(self, n: int) -> List[List[str]]:
        res = []
        board = [["." for _ in range(n)] for _ in range(n)]

        def backtrack(row):
            if row == n:
                res.append(["".join(r) for r in board])
                return
            for col in range(n):
                if isSafe(row, col):
                    board[row][col] = 'Q'
                    backtrack(row + 1)
                    board[row][col] = '.'

        def isSafe(row, col):
            for i in range(row):
                if board[i][col] == 'Q':
                    return False
            for i in range(1, min(row, col) + 1):
                if board[row - i][col - i] == 'Q':
                    return False
            for i in range(1, min(row, n - 1 - col) + 1):
                if board[row - i][col + i] == 'Q':
                    return False
            return True

        backtrack(0)
        return res
```

### 🐍 Python 2: NeetCode Python — [`Solution0051_NQueens_Approach2.py`](./Solution0051_NQueens_Approach2.py)

```python
class Solution0051_NQueens_Approach2:
    def solveNQueens(self, n: int) -> List[List[str]]:
        col = set()
        posDiag = set()  # (r + c)
        negDiag = set()  # (r - c)

        res = []
        board = [["."] * n for i in range(n)]

        def backtrack(r):
            if r == n:
                copy = ["".join(row) for row in board]
                res.append(copy)
                return

            for c in range(n):
                if c in col or (r + c) in posDiag or (r - c) in negDiag:
                    continue

                col.add(c)
                posDiag.add(r + c)
                negDiag.add(r - c)
                board[r][c] = "Q"

                backtrack(r + 1)

                col.remove(c)
                posDiag.remove(r + c)
                negDiag.remove(r - c)
                board[r][c] = "."

        backtrack(0)
        return res
```
