<a id="top"></a>

[← Back to Strings](../../README.md)

<div align="center">

# 🧩 #2120 — Execution of All Suffix Instructions Staying in a Grid

### *Strings · String, Simulation*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2120** | 🟡 Medium | String, Simulation | [`Solution2120_ExecutionOfAllSuffixInstructionsStayingInAGrid.java`](./Solution2120_ExecutionOfAllSuffixInstructionsStayingInAGrid.java) | [Open Problem](https://leetcode.com/problems/execution-of-all-suffix-instructions-staying-in-a-grid/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

There is an `n x n` grid, with the top-left cell at `(0, 0)` and the bottom-right cell at `(n - 1, n - 1)`. You are given the integer `n` and an integer array `startPos` where `startPos = [start_row, start_col]` indicates that a robot is initially at cell `(start_row, start_col)`.

You are also given a **0-indexed** string `s` of length `m` where `s[i]` is the `i^th` instruction for the robot: `'L'` (move left), `'R'` (move right), `'U'` (move up), and `'D'` (move down).

The robot can begin executing from any `i^th` instruction in `s`. It executes the instructions one by one towards the end of `s` but it stops if either of these conditions is met:

  * The next instruction will move the robot off the grid.
  * There are no more instructions left to execute.



Return _an array_ `answer` _of length_ `m` _where_ `answer[i]` _is**the number of instructions** the robot can execute if the robot **begins executing from** the_ `i^th` _instruction in_ `s`.

**Example 1:**

![](./images/lc_2120_execution_of_all_suffix_instructions_staying_in_a_grid_img1.png)
    
    
    **Input:** n = 3, startPos = [0,1], s = "RRDDLU"
    **Output:** [1,5,4,3,1,0]
    **Explanation:** Starting from startPos and beginning execution from the i^th instruction:
    - 0^th: "_**R**_ RDDLU". Only one instruction "R" can be executed before it moves off the grid.
    - 1^st:  "_**RDDLU**_ ". All five instructions can be executed while it stays in the grid and ends at (1, 1).
    - 2^nd:   "_**DDLU**_ ". All four instructions can be executed while it stays in the grid and ends at (1, 0).
    - 3^rd:    "_**DLU**_ ". All three instructions can be executed while it stays in the grid and ends at (0, 0).
    - 4^th:     "_**L**_ U". Only one instruction "L" can be executed before it moves off the grid.
    - 5^th:      "U". If moving up, it would move off the grid.
    

**Example 2:**

![](./images/lc_2120_execution_of_all_suffix_instructions_staying_in_a_grid_img2.png)
    
    
    **Input:** n = 2, startPos = [1,1], s = "LURD"
    **Output:** [4,1,0,0]
    **Explanation:**
    - 0^th: "_**LURD**_ ".
    - 1^st:  "_**U**_ RD".
    - 2^nd:   "RD".
    - 3^rd:    "D".
    

**Example 3:**

![](./images/lc_2120_execution_of_all_suffix_instructions_staying_in_a_grid_img3.png)
    
    
    **Input:** n = 1, startPos = [0,0], s = "LRUD"
    **Output:** [0,0,0,0]
    **Explanation:** No matter which instruction the robot begins execution from, it would move off the grid.
    

**Constraints:**

  * `m == s.length`
  * `1 <= n, m <= 500`
  * `startPos.length == 2`
  * `0 <= start_row, start_col < n`
  * `s` consists of `'L'`, `'R'`, `'U'`, and `'D'`.

---

## ☕ Java Solutions

### 💡 Approach 1: ⚡ Easy Solution⚡ Beats 99 % 🔥🔥🔥 — [`Solution2120_ExecutionOfAllSuffixInstructionsStayingInAGrid.java`](./Solution2120_ExecutionOfAllSuffixInstructionsStayingInAGrid.java)

#### 📝 Explanation

Intuition
We are given a starting position and a string of movement instructions.
For each index i in the instruction string, we must simulate executing the instructions from i to the end, starting always from the same initial position.

So the core idea:

👉 For every suffix s[i…end], simulate moves until you step out of the grid.

Approach
1.Let len be the length of the instruction string.

2.Create a result array of size len.

3.For each index i from 0 to len - 1:

Reset position to the original starting point.

Simulate instructions from j = i to the end:

Update row/col based on 'U', 'D', 'L', 'R'.

If the position goes outside the grid, stop.

Otherwise, count the move.

4.Store the total valid moves for this starting index into result[i].

Complexity
Time complexity: O(n*n)

Space complexity: O(1)

_Explanation source: [original post](https://leetcode.com/problems/execution-of-all-suffix-instructions-staying-in-a-grid/solutions/7377194/)_

```java
import java.util.*;

public class Solution2120_ExecutionOfAllSuffixInstructionsStayingInAGrid {
    public int[] executeInstructions(int n, int[] pos, String s) {
        int len=s.length();
        int result[]=new int[len];
        int row=pos[0];
        int col=pos[1];
        int count=0;
        for(int i=0;i<len;i++){
            row=pos[0];
            col=pos[1];
            count=0;;
            for(int j=i;j<len;j++){
                char ch=s.charAt(j);
                if(ch=='U')row--;
                else if(ch=='D')row++;
                else if(ch=='L')col--;
                else col++;
                if(row<0||col<0||row>=n||col>=n)break;
                count++;
            }
            result[i]=count;
        }
        return result;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2120_ExecutionOfAllSuffixInstructionsStayingInAGridTest.java`](../../../../../../test/java/leetcode/strings/lc_2120_execution_of_all_suffix_instructions_staying_in_a_grid/java/Solution2120_ExecutionOfAllSuffixInstructionsStayingInAGridTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
