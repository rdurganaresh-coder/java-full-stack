<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #2140 — Solving Questions With Brainpower

### *Dynamic Programming · Array, Dynamic Programming*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2140** | 🟡 Medium | Array, Dynamic Programming | [`Solution2140_SolvingQuestionsWithBrainpower_Approach1.java`](./Solution2140_SolvingQuestionsWithBrainpower_Approach1.java) · [`Solution2140_SolvingQuestionsWithBrainpower_Approach2.java`](./Solution2140_SolvingQuestionsWithBrainpower_Approach2.java) · [`Solution2140_SolvingQuestionsWithBrainpower_Approach3.java`](./Solution2140_SolvingQuestionsWithBrainpower_Approach3.java) | [Open Problem](https://leetcode.com/problems/solving-questions-with-brainpower/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a **0-indexed** 2D integer array `questions` where `questions[i] = [points_i, brainpower_i]`.

The array describes the questions of an exam, where you have to process the questions **in order** (i.e., starting from question `0`) and make a decision whether to **solve** or **skip** each question. Solving question `i` will **earn** you `points_i` points but you will be **unable** to solve each of the next `brainpower_i` questions. If you skip question `i`, you get to make the decision on the next question.

  * For example, given `questions = [[3, 2], [4, 3], [4, 4], [2, 5]]`: 
    * If question `0` is solved, you will earn `3` points but you will be unable to solve questions `1` and `2`.
    * If instead, question `0` is skipped and question `1` is solved, you will earn `4` points but you will be unable to solve questions `2` and `3`.



Return _the**maximum** points you can earn for the exam_.

**Example 1:**
    
    
    **Input:** questions = [[3,2],[4,3],[4,4],[2,5]]
    **Output:** 5
    **Explanation:** The maximum points can be earned by solving questions 0 and 3.
    - Solve question 0: Earn 3 points, will be unable to solve the next 2 questions
    - Unable to solve questions 1 and 2
    - Solve question 3: Earn 2 points
    Total points earned: 3 + 2 = 5. There is no other way to earn 5 or more points.
    

**Example 2:**
    
    
    **Input:** questions = [[1,1],[2,2],[3,3],[4,4],[5,5]]
    **Output:** 7
    **Explanation:** The maximum points can be earned by solving questions 1 and 4.
    - Skip question 0
    - Solve question 1: Earn 2 points, will be unable to solve the next 2 questions
    - Unable to solve questions 2 and 3
    - Solve question 4: Earn 5 points
    Total points earned: 2 + 5 = 7. There is no other way to earn 7 or more points.
    

**Constraints:**

  * `1 <= questions.length <= 10^5`
  * `questions[i].length == 2`
  * `1 <= points_i, brainpower_i <= 10^5`

---

## ☕ Java Solutions

### 💡 Approach 1: ✅DP Approach 🔥| Visualization ✨| Math | Python | C++ | Java ✨ — [`Solution2140_SolvingQuestionsWithBrainpower_Approach1.java`](./Solution2140_SolvingQuestionsWithBrainpower_Approach1.java)

#### 📝 Explanation

**Approach**

**Complexity**

- Time complexity:  $$O(n)$$

- Space complexity: $$O(n)$$

_Explanation source: [original post](https://leetcode.com/problems/solving-questions-with-brainpower/solutions/6602513/)_

```java
import java.util.*;

public class Solution2140_SolvingQuestionsWithBrainpower_Approach1 {
    public long mostPoints(int[][] questions) {
        long[] dp = new long[questions.length];
        for (int i = questions.length - 1; i >= 0; i--) {
            int index = i + questions[i][1] + 1;
            if (index < questions.length) {
                dp[i] = dp[index] + questions[i][0];
            } else {
                dp[i] = questions[i][0];
            }
            if (i < questions.length - 1) {
                dp[i] = Math.max(dp[i + 1], dp[i]);
            }
        }
        return dp[0];
    }
}
```

### 💡 Approach 2: 🔥BEATS 💯 % 🎯 |✨SUPER EASY BEGINNERS 👏| JAVA | C | C++ | PYTHON| JAVASCRIPT | DART  — [`Solution2140_SolvingQuestionsWithBrainpower_Approach2.java`](./Solution2140_SolvingQuestionsWithBrainpower_Approach2.java)

#### 📝 Explanation

-----

-----

**Intuition**

The problem requires us to determine the maximum points we can earn while adhering to the constraints of brainpower usage. Since each question either contributes points or allows us to skip, this is a typical **dynamic programming** problem where the **optimal substructure** property holds.

We need to decide at each step whether to take the current question (and skip the next few due to brainpower usage) or to skip it and move to the next question.

---

**Approach**

- Define an array **dp**, where `dp[i]` stores the maximum points we can earn starting from question `i`.
- Traverse the **questions array** in reverse order (bottom-up DP).
- For each question at index `i`:
  - Option 1: **Take** the current question and move to the next allowed question (`i + brainpower + 1`).
  - Option 2: **Skip** the current question and move to `i + 1`.
  - Store the **maximum** of these two choices in `dp[i]`.
- The final result will be stored in `dp[0]`, representing the maximum points from the beginning.

---

**Complexity Analysis**

- **Time Complexity:** \(O(n)\), since we iterate through the questions array once.
- **Space Complexity:** \(O(n)\), for storing results in the **dp array** (can be optimized to \(O(1)\) with a rolling variable approach).

----

-----

 {:style='width:250px'}

_Explanation source: [original post](https://leetcode.com/problems/solving-questions-with-brainpower/solutions/6602738/)_

```java
import java.util.*;

public class Solution2140_SolvingQuestionsWithBrainpower_Approach2 {
    public long mostPoints(int[][] questions) {
        int n = questions.length;
        long[] dp = new long[n + 1];

        for (int i = n - 1; i >= 0; i--) {
            int points = questions[i][0];
            int brainpower = questions[i][1];
            int next = i + brainpower + 1;

            long take = points + (next < n ? dp[next] : 0);
            long skip = dp[i + 1];

            dp[i] = Math.max(take, skip);
        }

        return dp[0];
    }
}
```

### 💡 Approach 3: ✔Optimized DP Solution | Detailed Explanation |  Java | C++ | Python — [`Solution2140_SolvingQuestionsWithBrainpower_Approach3.java`](./Solution2140_SolvingQuestionsWithBrainpower_Approach3.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
Simple Intuition Take or Dont take.

**Suggestion**

Modified  198. ***House Robber***
check out my 0ms 100% Beats sol(https://leetcode.com/problems/house-robber/solutions/6601574/simple-1d-dp-solution-0ms-100-beats-java-fstz/)
**Approach**

<!-- Describe your approach to solving the problem. -->

Approach, if you decided to pick the curr question, then you have to skip next curr's brainpower questions.
else move to next question.
**Complexity**

- Time complexity:O(N)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:O(N)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/solving-questions-with-brainpower/solutions/6601586/)_

```java
import java.util.*;

public class Solution2140_SolvingQuestionsWithBrainpower_Approach3 {
    private long rec(int i,int[][] questions,long[] dp,int n)
    {
        if(i>=n) return 0;
        if(dp[i]!=-1) return dp[i];

        long take = questions[i][0] + rec(i+questions[i][1]+1,questions,dp,n);
        long dont = rec(i+1,questions,dp,n);

        return dp[i] = Math.max(take,dont);

    }
    public long mostPoints(int[][] questions) {
        int n = questions.length;
        long[] dp = new long[n];
        Arrays.fill(dp,-1);
        return rec(0,questions,dp,n);
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2140_SolvingQuestionsWithBrainpower_Approach1Test.java`](../../../../../../test/java/leetcode/dp/lc_2140_solving_questions_with_brainpower/java/Solution2140_SolvingQuestionsWithBrainpower_Approach1Test.java)
- [`Solution2140_SolvingQuestionsWithBrainpower_Approach2Test.java`](../../../../../../test/java/leetcode/dp/lc_2140_solving_questions_with_brainpower/java/Solution2140_SolvingQuestionsWithBrainpower_Approach2Test.java)
- [`Solution2140_SolvingQuestionsWithBrainpower_Approach3Test.java`](../../../../../../test/java/leetcode/dp/lc_2140_solving_questions_with_brainpower/java/Solution2140_SolvingQuestionsWithBrainpower_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
