<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #1349 — Maximum Students Taking Exam

### *Dynamic Programming · Array, Dynamic Programming, Bit Manipulation, Matrix, Bitmask, Maximum Flow, Maximum Matching, Bipartite Graph, Edmonds–Karp Algorithm, MPM Algorithm, Push-Relabel Algorithm, Minimum Cut, Matching (Graph), Flow Network, Dinic's Algorithm*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1349** | 🔴 Hard | Array, Dynamic Programming, Bit Manipulation, Matrix, Bitmask, Maximum Flow, Maximum Matching, Bipartite Graph, Edmonds–Karp Algorithm, MPM Algorithm, Push-Relabel Algorithm, Minimum Cut, Matching (Graph), Flow Network, Dinic's Algorithm | [`Solution1349_MaximumStudentsTakingExam_Approach1.java`](./Solution1349_MaximumStudentsTakingExam_Approach1.java) · [`Solution1349_MaximumStudentsTakingExam_Approach2.java`](./Solution1349_MaximumStudentsTakingExam_Approach2.java) | [Open Problem](https://leetcode.com/problems/maximum-students-taking-exam/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given a `m * n` matrix `seats` that represent seats distributions in a classroom. If a seat is broken, it is denoted by `'#'` character otherwise it is denoted by a `'.'` character.

Students can see the answers of those sitting next to the left, right, upper left and upper right, but he cannot see the answers of the student sitting directly in front or behind him. Return the **maximum** number of students that can take the exam together without any cheating being possible.

Students must be placed in seats in good condition.

**Example 1:**

![](./images/lc_1349_maximum_students_taking_exam_img1.png)
    
    
    **Input:** seats = [["#",".","#","#",".","#"],
                    [".","#","#","#","#","."],
                    ["#",".","#","#",".","#"]]
    **Output:** 4
    **Explanation:** Teacher can place 4 students in available seats so they don't cheat on the exam. 
    

**Example 2:**
    
    
    **Input:** seats = [[".","#"],
                    ["#","#"],
                    ["#","."],
                    ["#","#"],
                    [".","#"]]
    **Output:** 3
    **Explanation:** Place all students in available seats. 
    
    

**Example 3:**
    
    
    **Input:** seats = [["#",".","**.** ",".","#"],
                    ["**.** ","#","**.** ","#","**.** "],
                    ["**.** ",".","#",".","**.** "],
                    ["**.** ","#","**.** ","#","**.** "],
                    ["#",".","**.** ",".","#"]]
    **Output:** 10
    **Explanation:** Place students in available seats in column 1, 3 and 5.
    

**Constraints:**

  * `seats` contains only characters `'.' and``'#'.`
  * `m == seats.length`
  * `n == seats[i].length`
  * `1 <= m <= 8`
  * `1 <= n <= 8`

---

## ☕ Java Solutions

### 💡 Approach 1: Dynamic Programming with Bitmasking (State Compression) — [`Solution1349_MaximumStudentsTakingExam_Approach1.java`](./Solution1349_MaximumStudentsTakingExam_Approach1.java)

#### 📝 Explanation

**Intuition**

Since `m, n <= 8`, we can represent each row's seating arrangement using an `n`-bit mask.

- `1` → student sits here
- `0` → empty

For example:
`10100` means students are sitting in columns `0` and `2`.

There are only `2^n <= 256` possible masks, so we can try all of them.

For a mask to be valid:

1. It cannot place a student on a broken seat.
2. It cannot have two adjacent students in the same row.

For two consecutive rows, students also cannot be diagonally adjacent.

**Approach**

Let `dp[mask]` be the maximum number of students we can place in all processed rows when the previous row uses `mask`.

For every row:

1. Try every possible `curr_mask`.
2. Reject it if:
   - `curr_mask & broken != 0`
   - `curr_mask & (curr_mask >> 1) != 0`
3. Check every valid `prev_mask` from the previous row.

Two rows are compatible if:

The first checks the upper-left diagonal, and the second checks the upper-right diagonal.

If they are compatible:

Since each row only depends on the previous row, we only need one DP array.

**Complexity**

There are `2^n` masks, and for each current mask we may check all previous masks.

- **Time:** `O(m * 4^n)`
- **Space:** `O(2^n)`

With `n <= 8`, this is easily fast enough.

_Explanation source: [original post](https://leetcode.com/problems/maximum-students-taking-exam/solutions/8498337/)_

```java
import java.util.*;

public class Solution1349_MaximumStudentsTakingExam_Approach1 {
    public int maxStudents(char[][] seats) {
        int m = seats.length;
        int n = seats[0].length;

        int[] broken = new int[m];

        for (int r = 0; r < m; r++) {
            for (int c = 0; c < n; c++) {
                if (seats[r][c] == '#') {
                    broken[r] |= 1 << c;
                }
            }
        }

        int[] dp = new int[1 << n];
        Arrays.fill(dp, -1);
        dp[0] = 0;

        for (int r = 0; r < m; r++) {
            int[] nextDp = new int[1 << n];
            Arrays.fill(nextDp, -1);

            for (int curr = 0; curr < (1 << n); curr++) {
                if ((curr & broken[r]) != 0)
                    continue;

                if ((curr & (curr >> 1)) != 0)
                    continue;

                int students = Integer.bitCount(curr);

                for (int prev = 0; prev < (1 << n); prev++) {
                    if (dp[prev] == -1)
                        continue;

                    if ((curr & (prev >> 1)) != 0)
                        continue;

                    if ((curr & (prev << 1)) != 0)
                        continue;

                    nextDp[curr] = Math.max(
                        nextDp[curr],
                        dp[prev] + students
                    );
                }
            }

            dp = nextDp;
        }

        int answer = 0;

        for (int value : dp) {
            answer = Math.max(answer, value);
        }

        return answer;
    }
}
```

### 💡 Approach 2: 1349. Maximum Students Taking Exam solution in java, 📈 1ms solution, Beats 99% — [`Solution1349_MaximumStudentsTakingExam_Approach2.java`](./Solution1349_MaximumStudentsTakingExam_Approach2.java)

```java
import java.util.*;

public class Solution1349_MaximumStudentsTakingExam_Approach2 {
    private Integer[][] f;
    private int n;
    private int[] ss;

    public int maxStudents(char[][] seats) {
        int m = seats.length;
        n = seats[0].length;
        ss = new int[m];
        f = new Integer[1 << n][m];
        for (int i = 0; i < m; ++i) {
            for (int j = 0; j < n; ++j) {
                if (seats[i][j] == '.') 
                    ss[i] |= 1 << j;
            }
        }
        return dfs(ss[0], 0);
    }

    private int dfs(int seat, int i) {
        if (f[seat][i] != null) 
            return f[seat][i];
        int ans = 0;
        for (int mask = 0; mask < 1 << n; ++mask) {
            if ((seat | mask) != seat || (mask & (mask << 1)) != 0) 
                continue;
            int cnt = Integer.bitCount(mask);
            if (i == ss.length - 1) 
                ans = Math.max(ans, cnt);
            else {
                int nxt = ss[i + 1];
                nxt &= ~(mask << 1);
                nxt &= ~(mask >> 1);
                ans = Math.max(ans, cnt + dfs(nxt, i + 1));
            }
        }
        return f[seat][i] = ans;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1349_MaximumStudentsTakingExam_Approach1Test.java`](../../../../../../test/java/leetcode/dp/lc_1349_maximum_students_taking_exam/java/Solution1349_MaximumStudentsTakingExam_Approach1Test.java)
- [`Solution1349_MaximumStudentsTakingExam_Approach2Test.java`](../../../../../../test/java/leetcode/dp/lc_1349_maximum_students_taking_exam/java/Solution1349_MaximumStudentsTakingExam_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
