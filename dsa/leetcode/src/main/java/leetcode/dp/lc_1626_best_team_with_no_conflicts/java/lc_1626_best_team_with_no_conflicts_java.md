<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #1626 — Best Team With No Conflicts

### *Dynamic Programming · Array, Dynamic Programming, Sorting, Longest Increasing Subsequence*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1626** | 🟡 Medium | Array, Dynamic Programming, Sorting, Longest Increasing Subsequence | [`Solution1626_BestTeamWithNoConflicts.java`](./Solution1626_BestTeamWithNoConflicts.java) | [Open Problem](https://leetcode.com/problems/best-team-with-no-conflicts/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are the manager of a basketball team. For the upcoming tournament, you want to choose the team with the highest overall score. The score of the team is the **sum** of scores of all the players in the team.

However, the basketball team is not allowed to have **conflicts**. A **conflict** exists if a younger player has a **strictly higher** score than an older player. A conflict does **not** occur between players of the same age.

Given two lists, `scores` and `ages`, where each `scores[i]` and `ages[i]` represents the score and age of the `i^th` player, respectively, return _the highest overall score of all possible basketball teams_.

**Example 1:**
    
    
    **Input:** scores = [1,3,5,10,15], ages = [1,2,3,4,5]
    **Output:** 34
    **Explanation:** You can choose all the players.
    

**Example 2:**
    
    
    **Input:** scores = [4,5,6,5], ages = [2,1,2,1]
    **Output:** 16
    **Explanation:** It is best to choose the last 3 players. Notice that you are allowed to choose multiple people of the same age.
    

**Example 3:**
    
    
    **Input:** scores = [1,2,3,5], ages = [8,9,10,1]
    **Output:** 6
    **Explanation:** It is best to choose the first 3 players. 
    

**Constraints:**

  * `1 <= scores.length, ages.length <= 1000`
  * `scores.length == ages.length`
  * `1 <= scores[i] <= 10^6`
  * `1 <= ages[i] <= 1000`

---

## ☕ Java Solutions

### 💡 Approach 1: NeetCode Optimal Java — [`Solution1626_BestTeamWithNoConflicts.java`](./Solution1626_BestTeamWithNoConflicts.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Intuition of this Problem**

This problem is same as longest increasing subsequence and we can solve this problem using dynamic programming.
<!-- Describe your first thoughts on how to solve this problem. -->
**NOTE - PLEASE READ APPROACH FIRST THEN SEE THE CODE. YOU WILL DEFINITELY UNDERSTAND THE CODE LINE BY LINE AFTER SEEING THE APPROACH.**

**Approach for this Problem**

1. Create a pair array of size n where n is the size of scores and ages arrays.
2. Store each player\'s score and age as a pair in the above array.
3. Sort the pair array in increasing order of age.
4. Initialize an array dp of size n and set dp[i] to be the score of player i for all 0 <= i < n.
5. Initialize a variable ans to store the maximum overall score.
6. Loop through the pair array from index i = 0 to i = n - 1.
7. For each i, loop through j from 0 to i - 1.
8. If the score of player j is less than or equal to the score of player i, update dp[i] to be the maximum of dp[i] and dp[j] + score[i].
9. Set ans to be the maximum of ans and dp[i].
10. Return ans as the result.
<!-- Describe your approach to solving the problem. -->

**Time Complexity and Space Complexity**

- Time complexity: **O(n^2)**
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: **O(n)** // using extra space of size n
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/best-team-with-no-conflicts/solutions/3120787/)_

```java
import java.util.*;

public class Solution1626_BestTeamWithNoConflicts {
    public int bestTeamScore(int[] scores, int[] ages) {
        int[][] pairs = new int[scores.length][scores.length];
        for (int i = 0; i < scores.length; i++) {
            pairs[i] = new int[] { scores[i], ages[i] };
        }
        Arrays.sort(pairs, (a, b) -> a[0] == b[0] ? a[1] - b[1] : a[0] - b[0]);
        int[] dp = new int[pairs.length];
        for (int i = 0; i < pairs.length; i++) {
            dp[i] = pairs[i][0];
        }

        for (int i = 0; i < pairs.length; i++) {
            int maxScore = pairs[i][0];
            int maxAge = pairs[i][1];
            for (int j = 0; j < i; j++) {
                int score = pairs[j][0];
                int age = pairs[j][1];
                if (maxAge >= age) {
                    dp[i] = Math.max(dp[i], maxScore + dp[j]);
                }
            }
        }

        return Arrays.stream(dp).max().getAsInt();
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1626_BestTeamWithNoConflictsTest.java`](../../../../../../test/java/leetcode/dp/lc_1626_best_team_with_no_conflicts/java/Solution1626_BestTeamWithNoConflictsTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
