<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #1981 — Minimize the Difference Between Target and Chosen Elements

### *Dynamic Programming · Array, Dynamic Programming, Matrix*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1981** | 🟡 Medium | Array, Dynamic Programming, Matrix | [`Solution1981_MinimizeTheDifferenceBetweenTargetAndChosenElements.java`](./Solution1981_MinimizeTheDifferenceBetweenTargetAndChosenElements.java) | [Open Problem](https://leetcode.com/problems/minimize-the-difference-between-target-and-chosen-elements/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an `m x n` integer matrix `mat` and an integer `target`.

Choose one integer from **each row** in the matrix such that the **absolute difference** between `target` and the **sum** of the chosen elements is **minimized**.

Return _the**minimum absolute difference**_.

The **absolute difference** between two numbers `a` and `b` is the absolute value of `a - b`.

**Example 1:**

![](./images/lc_1981_minimize_the_difference_between_target_and_chosen_elements_img1.png)
    
    
    **Input:** mat = [[1,2,3],[4,5,6],[7,8,9]], target = 13
    **Output:** 0
    **Explanation:** One possible choice is to:
    - Choose 1 from the first row.
    - Choose 5 from the second row.
    - Choose 7 from the third row.
    The sum of the chosen elements is 13, which equals the target, so the absolute difference is 0.
    

**Example 2:**

![](./images/lc_1981_minimize_the_difference_between_target_and_chosen_elements_img2.png)
    
    
    **Input:** mat = [[1],[2],[3]], target = 100
    **Output:** 94
    **Explanation:** The best possible choice is to:
    - Choose 1 from the first row.
    - Choose 2 from the second row.
    - Choose 3 from the third row.
    The sum of the chosen elements is 6, and the absolute difference is 94.
    

**Example 3:**

![](./images/lc_1981_minimize_the_difference_between_target_and_chosen_elements_img3.png)
    
    
    **Input:** mat = [[1,2,9,8,7]], target = 6
    **Output:** 1
    **Explanation:** The best choice is to choose 7 from the first row.
    The absolute difference is 1.
    

**Constraints:**

  * `m == mat.length`
  * `n == mat[i].length`
  * `1 <= m, n <= 70`
  * `1 <= mat[i][j] <= 70`
  * `1 <= target <= 800`

---

## ☕ Java Solutions

### 💡 Approach 1: 🚀 Backtracking + Memoization (DP) | Optimized Row-wise Selection — [`Solution1981_MinimizeTheDifferenceBetweenTargetAndChosenElements.java`](./Solution1981_MinimizeTheDifferenceBetweenTargetAndChosenElements.java)

#### 📝 Explanation

**Approach**

1. Start from row 0 with sum = 0
2. For each row:
Try picking every element in that row
Move to the next row
3. When all rows are processed:
Update the minimum difference |sum - target|
4. Use a dp[row][sum] array:
If already visited → skip (pruning repeated work)
<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity: O(rows × maxSum × cols)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:
                    O(rows × maxSum) for DP table
                    O(rows) recursion stack
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/minimize-the-difference-between-target-and-chosen-elements/solutions/7655576/)_

```java
import java.util.*;

public class Solution1981_MinimizeTheDifferenceBetweenTargetAndChosenElements {
    int min=Integer.MAX_VALUE;
    boolean[][] dp;
    public int minimizeTheDifference(int[][] mat, int target) {
        int maxSum = 0;
        for (int i = 0; i < mat.length; i++) {
            int max = 0;
            for (int j = 0; j < mat[0].length; j++) {
                max = Math.max(max, mat[i][j]);
            }
            maxSum += max;
        }
        dp = new boolean[mat.length][maxSum];
        backtrack(mat,0,0,target);
        return min;
    }
    public void backtrack(int[][] mat,int r,int sum,int t)
    {
        if(r==mat.length)
        {
            int res = Math.abs(sum-t);
            min = Math.min(min,res);
            return;
        }
        if(dp[r][sum])
            return;
        dp[r][sum] = true;
        for(int c=0;c<mat[0].length;c++)
        {
            backtrack(mat,r+1,sum+mat[r][c],t);
        }
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1981_MinimizeTheDifferenceBetweenTargetAndChosenElementsTest.java`](../../../../../../test/java/leetcode/dp/lc_1981_minimize_the_difference_between_target_and_chosen_elements/java/Solution1981_MinimizeTheDifferenceBetweenTargetAndChosenElementsTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
