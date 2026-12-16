<a id="top"></a>

[← Back to Matrices & Grids](../../README.md)

<div align="center">

# 🧩 #782 — Transform to Chessboard

### *Matrices & Grids · Array, Math, Bit Manipulation, Matrix*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#782** | 🔴 Hard | Array, Math, Bit Manipulation, Matrix | [`Solution0782_TransformToChessboard.java`](./Solution0782_TransformToChessboard.java) | [Open Problem](https://leetcode.com/problems/transform-to-chessboard/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an `n x n` binary grid `board`. In each move, you can swap any two rows with each other, or any two columns with each other.

Return _the minimum number of moves to transform the board into a**chessboard board**_. If the task is impossible, return `-1`.

A **chessboard board** is a board where no `0`'s and no `1`'s are 4-directionally adjacent.

**Example 1:**

![](./images/lc_0782_transform_to_chessboard_img1.jpg)
    
    
    **Input:** board = [[0,1,1,0],[0,1,1,0],[1,0,0,1],[1,0,0,1]]
    **Output:** 2
    **Explanation:** One potential sequence of moves is shown.
    The first move swaps the first and second column.
    The second move swaps the second and third row.
    

**Example 2:**

![](./images/lc_0782_transform_to_chessboard_img2.jpg)
    
    
    **Input:** board = [[0,1],[1,0]]
    **Output:** 0
    **Explanation:** Also note that the board with 0 in the top left corner, is also a valid chessboard.
    

**Example 3:**

![](./images/lc_0782_transform_to_chessboard_img3.jpg)
    
    
    **Input:** board = [[1,0],[1,0]]
    **Output:** -1
    **Explanation:** No matter what sequence of moves you make, you cannot end with a valid chessboard.
    

**Constraints:**

  * `n == board.length`
  * `n == board[i].length`
  * `2 <= n <= 30`
  * `board[i][j]` is either `0` or `1`.

---

## ☕ Java Solutions

### 💡 Approach 1: Java | O(n²) | XOR Validation + Greedy Swap Counting  — [`Solution0782_TransformToChessboard.java`](./Solution0782_TransformToChessboard.java)

#### 📝 Explanation

**Intuition**

Since we can only swap entire rows or entire columns, the internal pattern of a row or column never changes.

This means every row must be either:

* exactly the same as the first row, or
* its complete inverse.

The same idea applies to every column.

The first task is to verify whether the board satisfies this property. If it doesn't, no amount of swapping can produce a valid chessboard.

Once the board is confirmed to be valid, we only need to determine the minimum number of row and column swaps required to arrange them into an alternating pattern.

---

**Approach**

**Step 1: Check if the board is valid**

For every cell, verify:

If the expression becomes `1` for any cell, return `-1`.

This guarantees that every row and every column is either identical to the first one or its inverse.

---

**Step 2: Count the number of `1`s**

A valid chessboard must have a balanced number of `0`s and `1`s.

So the first row and first column must contain either:

* `n / 2` ones, or
* `(n + 1) / 2` ones.

Otherwise, forming a chessboard is impossible.

---

**Step 3: Count rows and columns already in the correct parity**

We compare each row and column with the expected alternating pattern.

If a row (or column) already matches the expected parity, we count it.

---

**Step 4: Compute the minimum swaps**

* If `n` is even, both alternating patterns are valid:

Choose the one requiring fewer swaps.

* If `n` is odd, only one pattern is possible because one value must appear more frequently.

Finally, every swap fixes two misplaced rows (or columns), so the answer is:

---

**Dry Run**

Input:

* Validity check passes.
* First row has 2 ones ✓
* First column has 2 ones ✓
* Required row swaps = 1
* Required column swaps = 1

Total moves:

Answer:

---

**Complexity**

* **Time Complexity:** `O(n²)`

  * One traversal validates the board and another counts the required values.

* **Space Complexity:** `O(1)`

  * Only a few integer variables are used.

---

_Explanation source: [original post](https://leetcode.com/problems/transform-to-chessboard/solutions/8400519/)_

```java
import java.util.*;

public class Solution0782_TransformToChessboard {
    public int movesToChessboard(int[][] board) {
        int n = board.length;

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if ((board[0][0] ^ board[i][0] ^ board[0][j] ^ board[i][j]) == 1) {
                    return -1;
                }
            }
        }

        int rowOnes = 0;
        int colOnes = 0;
        int rowMatches = 0;
        int colMatches = 0;

        for (int i = 0; i < n; i++) {
            rowOnes += board[0][i];
            colOnes += board[i][0];

            if (board[i][0] == (i & 1)) {
                rowMatches++;
            }

            if (board[0][i] == (i & 1)) {
                colMatches++;
            }
        }

        if (rowOnes != n / 2 && rowOnes != (n + 1) / 2) {
            return -1;
        }

        if (colOnes != n / 2 && colOnes != (n + 1) / 2) {
            return -1;
        }

        if ((n & 1) == 0) {
            rowMatches = Math.min(rowMatches, n - rowMatches);
            colMatches = Math.min(colMatches, n - colMatches);
        } else {
            if ((rowMatches & 1) == 1) {
                rowMatches = n - rowMatches;
            }

            if ((colMatches & 1) == 1) {
                colMatches = n - colMatches;
            }
        }

        return (rowMatches + colMatches) / 2;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0782_TransformToChessboardTest.java`](../../../../../../test/java/leetcode/matrix/lc_0782_transform_to_chessboard/java/Solution0782_TransformToChessboardTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
