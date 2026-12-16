<a id="top"></a>

[← Back to Backtracking](../../README.md)

<div align="center">

# 🧩 #52 — N-Queens II

### *Backtracking · Backtracking, Algorithm X*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#52** | 🔴 Hard | Backtracking, Algorithm X | [`Solution0052_NQueensIi.java`](./Solution0052_NQueensIi.java) | [Open Problem](https://leetcode.com/problems/n-queens-ii/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

The **n-queens** puzzle is the problem of placing `n` queens on an `n x n` chessboard such that no two queens attack each other.

Given an integer `n`, return _the number of distinct solutions to the**n-queens puzzle**_.

**Example 1:**

![](./images/lc_0052_n_queens_ii_img1.jpg)
    
    
    **Input:** n = 4
    **Output:** 2
    **Explanation:** There are two distinct solutions to the 4-queens puzzle as shown.
    

**Example 2:**
    
    
    **Input:** n = 1
    **Output:** 1
    

**Constraints:**

  * `1 <= n <= 9`

---

## ☕ Java Solutions

### 💡 Approach 1: NeetCode Optimal Java — [`Solution0052_NQueensIi.java`](./Solution0052_NQueensIi.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Rules For N-Queens in a chess Board :-**
1. Every Row should Have 1 queen

2. Every Column should have 1 quuen
3. No 2 queens can attack each other

**Problem Statement:** The n-queens is the problem of placing n queens on n \xD7 n chessboard such that no two queens can attack each other. Given an integer n, return all distinct solutions to the n -queens puzzle. Each solution contains a distinct boards configuration of the queen\u2019s placement, where \u2018Q\u2019 and \u2018.\u2019 indicate queen and empty space respectively.

**Intuition:** Using the concept of Backtracking, we will place Queen at different positions of the chessboard and find the right arrangement where all the n queens can be placed on the n*n grid.

**Approach:**

**Ist position:** This is the position where we can see no possible arrangement is found where all queens can be placed since, at the 3rd column, the Queen will be killed at all possible positions of row.

**2nd position:** One of the correct possible arrangements is found. So we will store it as our answer.

**3rd position:** One of the correct possible arrangements is found. So we will store it as our answer.

**4th position:** This is the position where we can see no possible arrangement is found where all queens can be placed since, at the 4th column, the Queen will be killed at all possible positions of row.

ANALYSIS :-
* **Time Complexity:** Exponential in nature, since we are trying out all ways. To be precise it goes as O(N! * N) nearly.

* **Space Complexity:** O(N^2)

This Problem is Almost Similar to N-Queens what extra we have to done over here is, Instead of printing the position we have to **count** the no. of ways in which Queens can be arranged on N-By-N chess

ANALYSIS :-
* **Time Complexity:** O(N! * N)

* **Space Complexity:** O(N^2)

_Explanation source: [original post](https://leetcode.com/problems/n-queens-ii/solutions/2111857/)_

```java
import java.util.*;

public class Solution0052_NQueensIi {
    int count = 0;

    public int totalNQueens(int n) {
        Set<Integer> colSet = new HashSet<>();
        Set<Integer> posDiagSet = new HashSet<>(); // (r + c)
        Set<Integer> negDiagSet = new HashSet<>(); // (r - c)
        backtrack(0, n, colSet, posDiagSet, negDiagSet);
        return count;
    }

    private void backtrack(
            int row,
            int n,
            Set<Integer> colSet,
            Set<Integer> posDiagSet,
            Set<Integer> negDiagSet) {
        if (row == n) {
            count += 1;
            return;
        }

        for (int col = 0; col < n; col++) {
            if (colSet.contains(col)
                    || posDiagSet.contains(row + col)
                    || negDiagSet.contains(row - col)) {
                continue;
            }
            colSet.add(col);
            posDiagSet.add(row + col);
            negDiagSet.add(row - col);
            backtrack(row + 1, n, colSet, posDiagSet, negDiagSet);
            colSet.remove(col);
            posDiagSet.remove(row + col);
            negDiagSet.remove(row - col);
        }
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0052_NQueensIiTest.java`](../../../../../../test/java/leetcode/backtracking/lc_0052_n_queens_ii/java/Solution0052_NQueensIiTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
