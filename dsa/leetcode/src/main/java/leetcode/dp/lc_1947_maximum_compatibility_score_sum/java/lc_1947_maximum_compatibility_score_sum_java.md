<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #1947 — Maximum Compatibility Score Sum

### *Dynamic Programming · Array, Dynamic Programming, Backtracking, Bit Manipulation, Bitmask, Hungarian Algorithm, Bipartite Graph, Successive Shortest Path Algorithm, Matching (Graph), Perfect Matching, Minimum-Cost Flow, Flow Network*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1947** | 🟡 Medium | Array, Dynamic Programming, Backtracking, Bit Manipulation, Bitmask, Hungarian Algorithm, Bipartite Graph, Successive Shortest Path Algorithm, Matching (Graph), Perfect Matching, Minimum-Cost Flow, Flow Network | [`Solution1947_MaximumCompatibilityScoreSum.java`](./Solution1947_MaximumCompatibilityScoreSum.java) | [Open Problem](https://leetcode.com/problems/maximum-compatibility-score-sum/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

There is a survey that consists of `n` questions where each question's answer is either `0` (no) or `1` (yes).

The survey was given to `m` students numbered from `0` to `m - 1` and `m` mentors numbered from `0` to `m - 1`. The answers of the students are represented by a 2D integer array `students` where `students[i]` is an integer array that contains the answers of the `i^th` student (**0-indexed**). The answers of the mentors are represented by a 2D integer array `mentors` where `mentors[j]` is an integer array that contains the answers of the `j^th` mentor (**0-indexed**).

Each student will be assigned to **one** mentor, and each mentor will have **one** student assigned to them. The **compatibility score** of a student-mentor pair is the number of answers that are the same for both the student and the mentor.

  * For example, if the student's answers were `[1, _0_ , _1_]` and the mentor's answers were `[0, _0_ , _1_]`, then their compatibility score is 2 because only the second and the third answers are the same.



You are tasked with finding the optimal student-mentor pairings to **maximize** the**sum of the compatibility scores**.

Given `students` and `mentors`, return _the**maximum compatibility score sum** that can be achieved._

**Example 1:**
    
    
    **Input:** students = [[1,1,0],[1,0,1],[0,0,1]], mentors = [[1,0,0],[0,0,1],[1,1,0]]
    **Output:** 8
    **Explanation:** We assign students to mentors in the following way:
    - student 0 to mentor 2 with a compatibility score of 3.
    - student 1 to mentor 0 with a compatibility score of 2.
    - student 2 to mentor 1 with a compatibility score of 3.
    The compatibility score sum is 3 + 2 + 3 = 8.
    

**Example 2:**
    
    
    **Input:** students = [[0,0],[0,0],[0,0]], mentors = [[1,1],[1,1],[1,1]]
    **Output:** 0
    **Explanation:** The compatibility score of any student-mentor pair is 0.
    

**Constraints:**

  * `m == students.length == mentors.length`
  * `n == students[i].length == mentors[j].length`
  * `1 <= m, n <= 8`
  * `students[i][k]` is either `0` or `1`.
  * `mentors[j][k]` is either `0` or `1`.

---

## ☕ Java Solutions

### 💡 Approach 1: Java - Bitmask DP, Easy to Read — [`Solution1947_MaximumCompatibilityScoreSum.java`](./Solution1947_MaximumCompatibilityScoreSum.java)

#### 📝 Explanation

**Complexity**

- Time complexity:
`O(n*m*2^m)`

- Space complexity:
`O(2^m)`

_Explanation source: [original post](https://leetcode.com/problems/maximum-compatibility-score-sum/solutions/7475650/)_

```java
import java.util.*;

public class Solution1947_MaximumCompatibilityScoreSum {
    int n; // n questions
    int m; // m students/m mentors
    int[] dp;
    int[][] students;
    int[][] mentors;

    int solve(int mask) {
        int index = Integer.bitCount(mask);
        if (index == m) 
            // we already assigned a mentor to each student
            return 0;
        if (dp[mask] != -1) 
            return dp[mask];
        
        int maxScore = Integer.MIN_VALUE;
        for (int i = 0; i < m; i++) {
            if (((mask >> i) & 1) == 0) {
                // unvisited
                int score = 0;
                for (int j = 0; j < n; j++) {
                    if (students[index][j] == mentors[i][j])
                        score++;
                }
                int newMask = mask | (1 << i); // mark as visited
                score += solve(newMask);
                maxScore = Math.max(score, maxScore);
            }
        }

        return dp[mask] = maxScore;
    }

    public int maxCompatibilitySum(int[][] students, int[][] mentors) {
        n = students[0].length;
        m = students.length;    
        // our goal is to assign a mentor to each student.
        dp = new int[(1 << m)];
        Arrays.fill(dp, -1);
        this.students = students;
        this.mentors = mentors;
        return solve(0);        
   }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1947_MaximumCompatibilityScoreSumTest.java`](../../../../../../test/java/leetcode/dp/lc_1947_maximum_compatibility_score_sum/java/Solution1947_MaximumCompatibilityScoreSumTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
