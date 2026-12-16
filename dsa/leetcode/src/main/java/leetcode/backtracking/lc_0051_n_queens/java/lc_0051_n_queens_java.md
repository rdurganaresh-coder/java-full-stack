<a id="top"></a>

[← Back to Backtracking](../../README.md)

<div align="center">

# 🧩 #51 — N-Queens

### *Backtracking · Array, Backtracking, Algorithm X*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#51** | 🔴 Hard | Array, Backtracking, Algorithm X | [`Solution0051_NQueens_Approach1.java`](./Solution0051_NQueens_Approach1.java) · [`Solution0051_NQueens_Approach2.java`](./Solution0051_NQueens_Approach2.java) | [Open Problem](https://leetcode.com/problems/n-queens/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

The **n-queens** puzzle is the problem of placing `n` queens on an `n x n` chessboard such that no two queens attack each other.

Given an integer `n`, return _all distinct solutions to the**n-queens puzzle**_. You may return the answer in **any order**.

Each solution contains a distinct board configuration of the n-queens' placement, where `'Q'` and `'.'` both indicate a queen and an empty space, respectively.

**Example 1:**

![](./images/lc_0051_n_queens_img1.jpg)
    
    
    **Input:** n = 4
    **Output:** [[".Q..","...Q","Q...","..Q."],["..Q.","Q...","...Q",".Q.."]]
    **Explanation:** There exist two distinct solutions to the 4-queens puzzle as shown above
    

**Example 2:**
    
    
    **Input:** n = 1
    **Output:** [["Q"]]
    

**Constraints:**

  * `1 <= n <= 9`

---

## ☕ Java Solutions

### 💡 Approach 1: 🛠🧭 General Approach for all Backtracking Questions — [`Solution0051_NQueens_Approach1.java`](./Solution0051_NQueens_Approach1.java)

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

```java
import java.util.*;

public class Solution0051_NQueens_Approach1 {
    List<List<Integer>> res=new ArrayList<>();
    public List<List<Integer>> subsets(int[] nums) {
        List<Integer> list=new ArrayList<>();
        generate(list,nums,0);
        return res;
    }
    public void generate(List<Integer> list,int[] nums,int index){
        if(index==nums.length){
            res.add(new ArrayList<>(list));
            return;
        }
        list.add(nums[index]);
        generate(list,nums,index+1);
        list.remove(list.size()-1);
        generate(list,nums,index+1);
    }
}
```

### 💡 Approach 2: NeetCode Optimal Java — [`Solution0051_NQueens_Approach2.java`](./Solution0051_NQueens_Approach2.java)

```java
import java.util.*;

// Solution 1:
public class Solution0051_NQueens_Approach2 {

    public List<List<String>> solveNQueens(int n) {
        List<List<String>> ans = new ArrayList<List<String>>();
        boolean[][] board = new boolean[n][n];
        queens(board, 0, ans);
        return ans;
    }

    public void queens(boolean[][] board, int row, List<List<String>> ans2) {
        //base case
        if (row == board.length) {
            ArrayList<String> ans = new ArrayList<String>();
            createAnswer(board, ans);
            ans2.add(ans);
            return;
        }
        for (int col = 0; col < board.length; col++) {
            if (isSafe(board, row, col)) {
                board[row][col] = true;
                queens(board, row + 1, ans2);
                board[row][col] = false;
            }
        }
    }

    public void createAnswer(boolean[][] board, ArrayList<String> ans) {
        for (int i = 0; i < board.length; i++) {
            StringBuilder str = new StringBuilder();
            for (int j = 0; j < board[0].length; j++) {
                if (board[i][j]) {
                    str.append("Q");
                } else str.append(".");
            }
            ans.add(str.toString());
        }
    }

    public boolean isSafe(boolean[][] board, int row, int col) {
        for (int i = 0; i < row; i++) {
            if (board[i][col]) {
                return false;
            }
        }
        int maxLeft = Math.min(row, col);
        for (int i = 1; i <= maxLeft; i++) {
            if (board[row - i][col - i]) {
                return false;
            }
        }
        int maxRight = Math.min(row, board.length - 1 - col);
        for (int i = 1; i <= maxRight; i++) {
            if (board[row - i][col + i]) return false;
        }
        return true;
    }
}



// Solution 2:
/*
 * This solution uses 3 hashsets to check whether the current queen has conflicts with previous
 * columns and two diagonals, avoiding the use of 2D boolean array and the isSafe checking function.
 * 
 */
class Solution {
    public List<List<String>> solveNQueens(int n) {
        List<List<String>> result = new ArrayList<>();
        List<String> cur = new ArrayList<>();
        if (n <= 0) {
            return result;
        }
        Set<Integer> leftSet = new HashSet<>(); // diag \ row - col
        Set<Integer> rightSet = new HashSet<>(); // diag / row + col
        Set<Integer> colSet = new HashSet<>(); // column | col
        dfs(n, result, cur, leftSet, rightSet, colSet);
        return result;
    }

    private void dfs(int n, List<List<String>> result, List<String> cur, Set<Integer> leftSet,
            Set<Integer> rightSet, Set<Integer> colSet) {
        if (cur.size() == n) {
            result.add(new ArrayList(cur));
            return;
        }
        int row = cur.size();
        // i is column index
        for (int i = 0; i < n; i++) {
            if (leftSet.contains(row - i) || rightSet.contains(row + i) || colSet.contains(i)) {
                continue;
            }
            // current col index is added to the solution list cur
            cur.add(convert(n, i));
            leftSet.add(row - i);
            rightSet.add(row + i);
            colSet.add(i);
            // go to dfs next level
            dfs(n, result, cur, leftSet, rightSet, colSet);
            // backtracking
            cur.remove(cur.size() - 1);
            leftSet.remove(row - i);
            rightSet.remove(row + i);
            colSet.remove(i);

        }
    }

    private String convert(int n, int col) {
        StringBuilder res = new StringBuilder();
        for (int i = 0; i < n; i++) {
            if (i == col) {
                res.append("Q");
            } else {
                res.append(".");
            }
        }
        return res.toString();
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0051_NQueens_Approach1Test.java`](../../../../../../test/java/leetcode/backtracking/lc_0051_n_queens/java/Solution0051_NQueens_Approach1Test.java)
- [`Solution0051_NQueens_Approach2Test.java`](../../../../../../test/java/leetcode/backtracking/lc_0051_n_queens/java/Solution0051_NQueens_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
