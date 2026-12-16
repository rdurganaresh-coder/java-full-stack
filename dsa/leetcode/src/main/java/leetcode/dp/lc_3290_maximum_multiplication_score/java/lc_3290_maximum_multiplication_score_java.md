<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #3290 — Maximum Multiplication Score

### *Dynamic Programming · Array, Dynamic Programming*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3290** | 🟡 Medium | Array, Dynamic Programming | [`Solution3290_MaximumMultiplicationScore.java`](./Solution3290_MaximumMultiplicationScore.java) | [Open Problem](https://leetcode.com/problems/maximum-multiplication-score/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an integer array `a` of size 4 and another integer array `b` of size **at least** 4.

You need to choose 4 indices `i_0`, `i_1`, `i_2`, and `i_3` from the array `b` such that `i_0 < i_1 < i_2 < i_3`. Your score will be equal to the value `a[0] * b[i_0] + a[1] * b[i_1] + a[2] * b[i_2] + a[3] * b[i_3]`.

Return the **maximum** score you can achieve.

**Example 1:**

**Input:** a = [3,2,5,6], b = [2,-6,4,-5,-3,2,-7]

**Output:** 26

**Explanation:**  
We can choose the indices 0, 1, 2, and 5. The score will be `3 * 2 + 2 * (-6) + 5 * 4 + 6 * 2 = 26`.

**Example 2:**

**Input:** a = [-1,4,5,-2], b = [-5,-1,-3,-2,-4]

**Output:** -1

**Explanation:**  
We can choose the indices 0, 1, 3, and 4. The score will be `(-1) * (-5) + 4 * (-1) + 5 * (-2) + (-2) * (-4) = -1`.

**Constraints:**

  * `a.length == 4`
  * `4 <= b.length <= 10^5`
  * `-10^5 <= a[i], b[i] <= 10^5`

---

## ☕ Java Solutions

### 💡 Approach 1: Easiest Java Solution!!! — [`Solution3290_MaximumMultiplicationScore.java`](./Solution3290_MaximumMultiplicationScore.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/maximum-multiplication-score/solutions/8466633/)_

```java
import java.util.*;

public class Solution3290_MaximumMultiplicationScore {
    long dp[][];
    public long maxScore(int[] a, int[] b) {
        dp = new long[4][b.length];
        for(int i=0;i<4;i++)
            Arrays.fill(dp[i],-1);
        return recur(a,b,0,0);
    }
    public long recur(int a[],int b[],int idx1,int idx2)
    {
          if(idx1==a.length)return 0;
          if(idx2>=b.length)return (long)-1e12;
          if(dp[idx1][idx2]!=-1)return dp[idx1][idx2];
          long pick = (long)a[idx1]*b[idx2]+recur(a,b,idx1+1,idx2+1);
          long nopick = recur(a,b,idx1,idx2+1);

          return dp[idx1][idx2]=Math.max(pick,nopick);
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3290_MaximumMultiplicationScoreTest.java`](../../../../../../test/java/leetcode/dp/lc_3290_maximum_multiplication_score/java/Solution3290_MaximumMultiplicationScoreTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
