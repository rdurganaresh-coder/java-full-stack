<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #1467 — Probability of a Two Boxes Having The Same Number of Distinct Balls

### *Dynamic Programming · Array, Math, Dynamic Programming, Backtracking, Combinatorics, Probability and Statistics*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1467** | 🔴 Hard | Array, Math, Dynamic Programming, Backtracking, Combinatorics, Probability and Statistics | [`Solution1467_ProbabilityOfATwoBoxesHavingTheSameNumberOfDistinctBalls_Approach1.java`](./Solution1467_ProbabilityOfATwoBoxesHavingTheSameNumberOfDistinctBalls_Approach1.java) · [`Solution1467_ProbabilityOfATwoBoxesHavingTheSameNumberOfDistinctBalls_Approach2.java`](./Solution1467_ProbabilityOfATwoBoxesHavingTheSameNumberOfDistinctBalls_Approach2.java) | [Open Problem](https://leetcode.com/problems/probability-of-a-two-boxes-having-the-same-number-of-distinct-balls/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given `2n` balls of `k` distinct colors. You will be given an integer array `balls` of size `k` where `balls[i]` is the number of balls of color `i`.

All the balls will be **shuffled uniformly at random** , then we will distribute the first `n` balls to the first box and the remaining `n` balls to the other box (Please read the explanation of the second example carefully).

Please note that the two boxes are considered different. For example, if we have two balls of colors `a` and `b`, and two boxes `[]` and `()`, then the distribution `[a] (b)` is considered different than the distribution `[b] (a) `(Please read the explanation of the first example carefully).

Return _the probability_ that the two boxes have the same number of distinct balls. Answers within `10^-5` of the actual value will be accepted as correct.

**Example 1:**
    
    
    **Input:** balls = [1,1]
    **Output:** 1.00000
    **Explanation:** Only 2 ways to divide the balls equally:
    - A ball of color 1 to box 1 and a ball of color 2 to box 2
    - A ball of color 2 to box 1 and a ball of color 1 to box 2
    In both ways, the number of distinct colors in each box is equal. The probability is 2/2 = 1
    

**Example 2:**
    
    
    **Input:** balls = [2,1,1]
    **Output:** 0.66667
    **Explanation:** We have the set of balls [1, 1, 2, 3]
    This set of balls will be shuffled randomly and we may have one of the 12 distinct shuffles with equal probability (i.e. 1/12):
    [1,1 / 2,3], [1,1 / 3,2], [1,2 / 1,3], [1,2 / 3,1], [1,3 / 1,2], [1,3 / 2,1], [2,1 / 1,3], [2,1 / 3,1], [2,3 / 1,1], [3,1 / 1,2], [3,1 / 2,1], [3,2 / 1,1]
    After that, we add the first two balls to the first box and the second two balls to the second box.
    We can see that 8 of these 12 possible random distributions have the same number of distinct colors of balls in each box.
    Probability is 8/12 = 0.66667
    

**Example 3:**
    
    
    **Input:** balls = [1,2,1,2]
    **Output:** 0.60000
    **Explanation:** The set of balls is [1, 2, 2, 3, 4, 4]. It is hard to display all the 180 possible random shuffles of this set but it is easy to check that 108 of them will have the same number of distinct colors in each box.
    Probability = 108 / 180 = 0.6
    

**Constraints:**

  * `1 <= balls.length <= 8`
  * `1 <= balls[i] <= 6`
  * `sum(balls)` is even.

---

## ☕ Java Solutions

### 💡 Approach 1: probability-of-a-two-boxes-having-the-same-number-of-distinct-balls — [`Solution1467_ProbabilityOfATwoBoxesHavingTheSameNumberOfDistinctBalls_Approach1.java`](./Solution1467_ProbabilityOfATwoBoxesHavingTheSameNumberOfDistinctBalls_Approach1.java)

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

_Explanation source: [original post](https://leetcode.com/problems/probability-of-a-two-boxes-having-the-same-number-of-distinct-balls/solutions/7119286/)_

```java
import java.util.*;

public class Solution1467_ProbabilityOfATwoBoxesHavingTheSameNumberOfDistinctBalls_Approach1 {
    double valid = 0, total = 0;

    public double getProbability(int[] balls) {
        dfs(balls, 0, 0, 0, 0, 0, 1.0);
        return valid / total;
    }

    private void dfs(int[] balls, int idx,
                     int c1, int c2,
                     int n1, int n2,
                     double ways) {

        if (idx == balls.length) {
            if (n1 == n2) {
                total += ways;
                if (c1 == c2) valid += ways;
            }
            return;
        }

        int cnt = balls[idx];
        for (int i = 0; i <= cnt; i++) {
            int j = cnt - i;

            int nc1 = c1 + (i > 0 ? 1 : 0);
            int nc2 = c2 + (j > 0 ? 1 : 0);
            int nn1 = n1 + i, nn2 = n2 + j;

            // Use combinations safely in double
            double comb = combination(cnt, i);
            dfs(balls, idx + 1, nc1, nc2, nn1, nn2, ways * comb);
        }
    }

    // nCr using doubles (safe enough for n ≤ 48)
    private double combination(int n, int k) {
        if (k == 0 || k == n) return 1.0;
        if (k > n - k) k = n - k;
        double res = 1.0;
        for (int i = 1; i <= k; i++) {
            res *= (n - i + 1);
            res /= i;
        }
        return res;
    }
}
```

### 💡 Approach 2: Probability of a Two Boxes Having The Same Number of Distinct Balls- JAVA — [`Solution1467_ProbabilityOfATwoBoxesHavingTheSameNumberOfDistinctBalls_Approach2.java`](./Solution1467_ProbabilityOfATwoBoxesHavingTheSameNumberOfDistinctBalls_Approach2.java)

#### 📝 Explanation

**Intuition**

- We are given colored balls: balls[i] = count of balls of color i
- We must split them into two boxes of equal size (N/2 balls each) uniformly at random.
- We want the probability that the **number of distinct colors** in both boxes is equal.

Each ball is indistinguishable within its color, so outcomes are not `“C(2n, n)”`, but weighted by per-color choices:

where x_i = how many balls of color i go into Box A.

- The denominator (total ways) is the sum of these products over all valid splits.
- The numerator (valid ways) is the subset where Box A and Box B have the same number of distinct colors.

**Approach**

- **Precompute binomial coefficients** C[n][k] up to the maximum ball count.
- Use **DFS with memoization**:
  - Parameters: i (color index), j (remaining to put in Box A), diff (difference distinctA - distinctB).
  - For each color, try all possible splits x (0 … balls[i]), update diff, multiply ways by C[balls[i]][x].
  - At the end, if exactly n balls placed (j == 0) and diff == 0, count as valid.
- Compute denominator similarly, but without tracking diff.

**Complexity**

**Time complexity:** At most **∏(balls[i] + 1)** states explored, but pruned by n. With constraints (N ≤ 30), feasible.

**Space complexity:**
- **O(m * n * (2m+1))** for the valid DP.
- **O(m * n)** for the total DP.

With small m (colors ≤ 8) and N ≤ 30, this fits easily.

_Explanation source: [original post](https://leetcode.com/problems/probability-of-a-two-boxes-having-the-same-number-of-distinct-balls/solutions/7104549/)_

```java
import java.util.*;

import java.util.Arrays;

public class Solution1467_ProbabilityOfATwoBoxesHavingTheSameNumberOfDistinctBalls_Approach2 {
    private int n;                 // Half the total balls
    private long[][] c;            // Binomial coefficients C[n][k]
    private int[] balls;           // Input: counts per color
    private int m;                 // Number of colors
    private long[][][] dp;         // Memo: valid counts [color][remainInA][diffOffset]
    private long[][] dpTotal;      // Memo: total counts [color][remainInA]

    public double getProbability(int[] balls) {
        // Store input
        this.balls = balls;
        // Number of colors
        m = balls.length;

        // Compute total number of balls and max per-color for binomial precompute bound
        int total = 0;
        int mx = 0;
        for (int x : balls) {
            total += x;
            mx = Math.max(mx, x);
        }

        // Half (problem guarantees even total)
        n = total / 2;

        // Precompute binomials up to max(mx, 2n) since we will need C[bi][x] and potentially C[2n][n]
        int max = Math.max(mx, 2 * n);
        precomputeBinomials(max);

        // DP for valid distributions: dimensions [m+1][n+1][2*m+1], initialize to -1
        dp = new long[m + 1][n + 1][2 * m + 1];
        for (int i = 0; i <= m; i++) {
            for (int j = 0; j <= n; j++) {
                Arrays.fill(dp[i][j], -1L);
            }
        }

        // DP for total distributions (ignores distinct-diff), initialize to -1
        dpTotal = new long[m + 1][n + 1];
        for (int i = 0; i <= m; i++) {
            Arrays.fill(dpTotal[i], -1L);
        }

        // Numerator: valid ways (distinct counts equal)
        long valid = dfsValid(0, n, 0);
        // Denominator: total ways (all per-color splits that place exactly n balls into box A)
        long totalWays = dfsTotal(0, n);

        // Return probability as double
        return valid / (double) totalWays;
    }

    // Precompute C[n][k] using Pascal's triangle
    private void precomputeBinomials(int max) {
        c = new long[max + 1][max + 1];
        for (int i = 0; i <= max; i++) {
            c[i][0] = 1L;                // C(i,0) = 1
            for (int j = 1; j <= i; j++) {
                // C(i,j) = C(i-1,j-1) + C(i-1,j)
                c[i][j] = c[i - 1][j - 1] + c[i - 1][j];
            }
        }
    }

    // Count valid ways where #distinct(BoxA) == #distinct(BoxB)
    // i     : current color index
    // j     : remaining balls to put into Box A
    // diff  : distinctA - distinctB so far (range [-m, m])
    private long dfsValid(int i, int j, int diff) {
        // If all colors processed, valid iff exactly n placed and distinct counts equal
        if (i == m) return (j == 0 && diff == 0) ? 1L : 0L;
        // If overpicked, invalid
        if (j < 0) return 0L;

        // Shift diff to non-negative index
        int diffIndex = diff + m;
        // Memo hit
        if (dp[i][j][diffIndex] != -1L) return dp[i][j][diffIndex];

        long ans = 0L;
        int countColor = balls[i];

        // Try assigning x balls of this color to Box A (0..countColor), not exceeding j
        int maxX = Math.min(countColor, j);
        for (int x = 0; x <= maxX; x++) {
            int toB = countColor - x;      // Balls of this color going to Box B
            int newDiff = diff;
            // Update distinct difference:
            // If x==countColor → color only in A → distinctA++
            if (x == countColor) newDiff += 1;
            // If x==0         → color only in B → distinctB++
            else if (x == 0)    newDiff -= 1;
            // Else color appears in both → distinctA and distinctB both +1, diff unchanged

            // Ways for this choice: choose x balls of this color to go to A
            long waysHere = c[countColor][x];

            // Accumulate valid counts downstream
            ans += waysHere * dfsValid(i + 1, j - x, newDiff);
        }

        // Cache and return
        dp[i][j][diffIndex] = ans;
        return ans;
    }

    // Count total ways to place exactly j balls into Box A from colors i..m-1
    // (ignores distinct counts entirely)
    private long dfsTotal(int i, int j) {
        // If all colors processed, valid iff exactly n placed
        if (i == m) return (j == 0) ? 1L : 0L;
        // Overpicked
        if (j < 0) return 0L;

        // Memo hit
        if (dpTotal[i][j] != -1L) return dpTotal[i][j];

        long ans = 0L;
        int countColor = balls[i];

        // Try all splits x of this color into A (0..countColor), staying within j
        int maxX = Math.min(countColor, j);
        for (int x = 0; x <= maxX; x++) {
            long waysHere = c[countColor][x];       // ways to choose x of this color
            ans += waysHere * dfsTotal(i + 1, j - x); // multiply by ways of remaining colors
        }

        // Cache and return
        dpTotal[i][j] = ans;
        return ans;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1467_ProbabilityOfATwoBoxesHavingTheSameNumberOfDistinctBalls_Approach1Test.java`](../../../../../../test/java/leetcode/dp/lc_1467_probability_of_a_two_boxes_having_the_same_number_of_distinct/java/Solution1467_ProbabilityOfATwoBoxesHavingTheSameNumberOfDistinctBalls_Approach1Test.java)
- [`Solution1467_ProbabilityOfATwoBoxesHavingTheSameNumberOfDistinctBalls_Approach2Test.java`](../../../../../../test/java/leetcode/dp/lc_1467_probability_of_a_two_boxes_having_the_same_number_of_distinct/java/Solution1467_ProbabilityOfATwoBoxesHavingTheSameNumberOfDistinctBalls_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
