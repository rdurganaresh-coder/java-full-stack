<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #3332 — Maximum Points Tourist Can Earn

### *Dynamic Programming · Array, Dynamic Programming, Matrix*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3332** | 🟡 Medium | Array, Dynamic Programming, Matrix | [`Solution3332_MaximumPointsTouristCanEarn_Approach1.java`](./Solution3332_MaximumPointsTouristCanEarn_Approach1.java) · [`Solution3332_MaximumPointsTouristCanEarn_Approach2.java`](./Solution3332_MaximumPointsTouristCanEarn_Approach2.java) · [`Solution3332_MaximumPointsTouristCanEarn_Approach3.java`](./Solution3332_MaximumPointsTouristCanEarn_Approach3.java) | [Open Problem](https://leetcode.com/problems/maximum-points-tourist-can-earn/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given two integers, `n` and `k`, along with two 2D integer arrays, `stayScore` and `travelScore`.

A tourist is visiting a country with `n` cities, where each city is **directly** connected to every other city. The tourist's journey consists of **exactly** `k` **0-indexed** days, and they can choose **any** city as their starting point.

Each day, the tourist has two choices:

  * **Stay in the current city** : If the tourist stays in their current city `curr` during day `i`, they will earn `stayScore[i][curr]` points.
  * **Move to another city** : If the tourist moves from their current city `curr` to city `dest`, they will earn `travelScore[curr][dest]` points.



Return the **maximum** possible points the tourist can earn.

**Example 1:**

**Input:** n = 2, k = 1, stayScore = [[2,3]], travelScore = [[0,2],[1,0]]

**Output:** 3

**Explanation:**

The tourist earns the maximum number of points by starting in city 1 and staying in that city.

**Example 2:**

**Input:** n = 3, k = 2, stayScore = [[3,4,2],[2,1,2]], travelScore = [[0,2,1],[2,0,4],[3,2,0]]

**Output:** 8

**Explanation:**

The tourist earns the maximum number of points by starting in city 1, staying in that city on day 0, and traveling to city 2 on day 1.

**Constraints:**

  * `1 <= n <= 200`
  * `1 <= k <= 200`
  * `n == travelScore.length == travelScore[i].length == stayScore[i].length`
  * `k == stayScore.length`
  * `1 <= stayScore[i][j] <= 100`
  * `0 <= travelScore[i][j] <= 100`
  * `travelScore[i][i] == 0`

---

## ☕ Java Solutions

### 💡 Approach 1: Python3 || 8 lines, dp  || T/S: 99% / 84% — [`Solution3332_MaximumPointsTouristCanEarn_Approach1.java`](./Solution3332_MaximumPointsTouristCanEarn_Approach1.java)

#### 📝 Explanation

Here's the intuition:

We iterate backwards through time with a pseudo 2D dp. Because the potential states of *day* - 1 depend only upon the the states of *day*, we only need two 1D arrays to execute the dp, which we reuse for each iteration.

From there, the logic just follows the problem description.

[https://leetcode.com/problems/maximum-points-tourist-can-earn/submissions/1457657830/](https://leetcode.com/problems/maximum-points-tourist-can-earn/submissions/1457657830/)

I could be wrong, but I think that time complexity is *O*(*K* * *N* ^2) and space complexity is *O*(*N*), in which *N* ~ `n` and *K* ~ `k`.

_Explanation source: [original post](https://leetcode.com/problems/maximum-points-tourist-can-earn/solutions/6063692/)_

```java
import java.util.*;

public class Solution3332_MaximumPointsTouristCanEarn_Approach1 {
    public int maxScore(int n, int k, int[][] stayScore, int[][] travelScore) {
        int[] curr = new int[n];
        int[] prev = new int[n];

        for (int day = k - 1; day >= 0; day--) {
            for (int city = 0; city < n; city++) {
                int move = 0;
                for (int i = 0; i < n; i++) {
                    move = Math.max(move, prev[i] + travelScore[city][i]);}

                int stay = Math.max(curr[city], prev[city] + stayScore[day][city]);
                curr[city] = Math.max(move, stay);}

            int[] temp = prev;
            prev = curr;
            curr = temp;}

        int maxScore = 0;
        for (int score : prev) {
            maxScore = Math.max(maxScore, score);}

        return maxScore;}
}
```

### 💡 Approach 2: DP — [`Solution3332_MaximumPointsTouristCanEarn_Approach2.java`](./Solution3332_MaximumPointsTouristCanEarn_Approach2.java)

```java
import java.util.*;

public class Solution3332_MaximumPointsTouristCanEarn_Approach2 {
    public int maxScore(int n, int k, int[][] stayScore, int[][] travelScore) {
        int[] dp = new int[n];
        while (k-- > 0) {
            int[] currentDP = dp.clone();
            for (int i = 0; i < n; i++) {
                currentDP[i] += stayScore[k][i];
                for (int j = 0; j < n; j++) {
                    currentDP[i] = Math.max(currentDP[i], dp[j] + travelScore[i][j]);
                }
            }
            dp = currentDP;
        }
        return Arrays.stream(dp).max().getAsInt();
    }

}
```

### 💡 Approach 3: Memo O(k*n) — [`Solution3332_MaximumPointsTouristCanEarn_Approach3.java`](./Solution3332_MaximumPointsTouristCanEarn_Approach3.java)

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

_Explanation source: [original post](https://leetcode.com/problems/maximum-points-tourist-can-earn/solutions/7167709/)_

```java
import java.util.*;

import java.util.Arrays;

public class Solution3332_MaximumPointsTouristCanEarn_Approach3 {
    static int[][] dp = new int[201][200];
    static int n, m;

    public int maxScore(int a, int k, int[][] stayScore, int[][] travelScore) {
        n = a;
        m = k;
        for (int i = 0; i <= k; i++) {
            Arrays.fill(dp[i], 0, n, -1);
        }
        int ans = 0;
        for (int i = 0; i < n; i++) {
            ans = Math.max(ans, f(0, i, stayScore, travelScore));
        }
        return ans;
    }

    int f(int k, int curr, int[][] stay, int[][] travel){
        if(k == m)return 0;
        if(dp[k][curr] != -1)return dp[k][curr];
        int ans = f(k+1,curr,stay,travel)+stay[k][curr];
        for (int i = 0; i < n; i++) {
            ans = Math.max(ans, f(k+1, i, stay, travel)+travel[curr][i]);
        }
        dp[k][curr] = ans;
        return ans;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3332_MaximumPointsTouristCanEarn_Approach1Test.java`](../../../../../../test/java/leetcode/dp/lc_3332_maximum_points_tourist_can_earn/java/Solution3332_MaximumPointsTouristCanEarn_Approach1Test.java)
- [`Solution3332_MaximumPointsTouristCanEarn_Approach2Test.java`](../../../../../../test/java/leetcode/dp/lc_3332_maximum_points_tourist_can_earn/java/Solution3332_MaximumPointsTouristCanEarn_Approach2Test.java)
- [`Solution3332_MaximumPointsTouristCanEarn_Approach3Test.java`](../../../../../../test/java/leetcode/dp/lc_3332_maximum_points_tourist_can_earn/java/Solution3332_MaximumPointsTouristCanEarn_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
