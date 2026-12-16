<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #1547 — Minimum Cost to Cut a Stick

### *Dynamic Programming · Array, Dynamic Programming, Sorting*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1547** | 🔴 Hard | Array, Dynamic Programming, Sorting | [`Solution1547_MinimumCostToCutAStick_Approach1.java`](./Solution1547_MinimumCostToCutAStick_Approach1.java) · [`Solution1547_MinimumCostToCutAStick_Approach2.java`](./Solution1547_MinimumCostToCutAStick_Approach2.java) | [Open Problem](https://leetcode.com/problems/minimum-cost-to-cut-a-stick/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given a wooden stick of length `n` units. The stick is labelled from `0` to `n`. For example, a stick of length **6** is labelled as follows:

![](./images/lc_1547_minimum_cost_to_cut_a_stick_img1.jpg)

Given an integer array `cuts` where `cuts[i]` denotes a position you should perform a cut at.

You should perform the cuts in order, you can change the order of the cuts as you wish.

The cost of one cut is the length of the stick to be cut, the total cost is the sum of costs of all cuts. When you cut a stick, it will be split into two smaller sticks (i.e. the sum of their lengths is the length of the stick before the cut). Please refer to the first example for a better explanation.

Return _the minimum total cost_ of the cuts.

**Example 1:**

![](./images/lc_1547_minimum_cost_to_cut_a_stick_img2.jpg)
    
    
    **Input:** n = 7, cuts = [1,3,4,5]
    **Output:** 16
    **Explanation:** Using cuts order = [1, 3, 4, 5] as in the input leads to the following scenario:
    ![](./images/lc_1547_minimum_cost_to_cut_a_stick_img3.jpg)
    The first cut is done to a rod of length 7 so the cost is 7. The second cut is done to a rod of length 6 (i.e. the second part of the first cut), the third is done to a rod of length 4 and the last cut is to a rod of length 3. The total cost is 7 + 6 + 4 + 3 = 20.
    Rearranging the cuts to be [3, 5, 1, 4] for example will lead to a scenario with total cost = 16 (as shown in the example photo 7 + 4 + 3 + 2 = 16).

**Example 2:**
    
    
    **Input:** n = 9, cuts = [5,6,1,4,2]
    **Output:** 22
    **Explanation:** If you try the given cuts ordering the cost will be 25.
    There are many orderings with total cost <= 25, for example, the order [4, 6, 5, 2, 1] has total cost = 22 which is the minimum possible.
    

**Constraints:**

  * `2 <= n <= 10^6`
  * `1 <= cuts.length <= min(n - 1, 100)`
  * `1 <= cuts[i] <= n - 1`
  * All the integers in `cuts` array are **distinct**.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution1547_MinimumCostToCutAStick_Approach1.java`](./Solution1547_MinimumCostToCutAStick_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Intuition**

Similar problems:
- [312. Burst Balloons](https://leetcode.com/problems/burst-balloons/)
- [1000. Minimum Cost to Merge Stones](https://leetcode.com/problems/minimum-cost-to-merge-stones/)
- [1039. Minimum Score Triangulation of Polygon](https://leetcode.com/problems/minimum-score-triangulation-of-polygon/)
\t- Check out ["with picture" solution](https://leetcode.com/problems/minimum-score-triangulation-of-polygon/discuss/286753/C%2B%2B-with-picture), and also - how the heck that problem is "Medium"??

To make it simpler, we add two sentinel values to `cuts` - left and right edges of the stick. Then, we sort the cuts so we can easily identify all cuts between two points. DFS can help us find the most efficient sequence of cuts. To avoid recomputation, we memoise the best answer for stick between `cuts[i]` and `cuts[j]` in `dp[i][j]`.

In the following example, you can see the first cut at points `1` (or `4`) results in total cost of `13` (`5 + 0 + 8`). If we first cut at point `2` (or `3`), the cost will be `12` (`5 + 2 + 5`).

**Top-Down DP**

**C++**

**Bottom-Up DP**

After you figure out top-down DP, it\'s easy to convert it to bottom-up solution.  The only trick here is to move `i` backward. This ensures that smaller cuts are processed before calculating min cost for the larger ones. It happens this way naturally in the recursive solution.

**Java**

**Complexity Analysis**
- Time: O(n ^ 3), where n is the number of cuts. It takes O(n) to calculate each case, and we have O(n ^ 2) distinct cases.
- Memory: O(n ^ 2) for memoisation/tabulation.

_Explanation source: [original post](https://leetcode.com/problems/minimum-cost-to-cut-a-stick/solutions/780880/)_

```java
import java.util.*;

public class Solution1547_MinimumCostToCutAStick_Approach1 {
    int[][] memo;
    int newCuts[];
    private int cost(int left, int right) {
        if (memo[left][right] != -1) {
            return memo[left][right];
        }
        if (right - left == 1) {
            return 0;
        }
        int ans = Integer.MAX_VALUE;
        for (int mid = left + 1; mid < right; mid++) {
            int cost = cost(left, mid) + cost(mid, right) + newCuts[right] - newCuts[left];
            ans = Math.min(ans, cost);
        }
        memo[left][right] = ans;
        return ans;
    }
    public int minCost(int n, int[] cuts) {
        int m = cuts.length;
        newCuts = new int[m + 2];
        System.arraycopy(cuts, 0, newCuts, 1, m);
        newCuts[m + 1] = n;
        Arrays.sort(newCuts);
        
        memo = new int[m + 2][m + 2];
        for (int r = 0; r < m + 2; ++r) {
            Arrays.fill(memo[r], -1);
        }
        
        return cost(0, newCuts.length - 1);
    }    
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution1547_MinimumCostToCutAStick_Approach2.java`](./Solution1547_MinimumCostToCutAStick_Approach2.java)

```java
import java.util.*;

public class Solution1547_MinimumCostToCutAStick_Approach2 {
    public int minCost(int n, int[] cuts) {
        int m = cuts.length;
        int[] newCuts = new int[m + 2];
        System.arraycopy(cuts, 0, newCuts, 1, m);
        newCuts[m + 1] = n;
        Arrays.sort(newCuts);
        
        int[][] dp = new int[m + 2][m + 2];
        
        for (int diff = 2; diff < m + 2; ++diff) {
            for (int left = 0; left < m + 2 - diff; ++left) {
                int right = left + diff;
                int ans = Integer.MAX_VALUE;
                for (int mid = left + 1; mid < right; ++mid) {
                    ans = Math.min(ans, dp[left][mid] + dp[mid][right] + newCuts[right] - newCuts[left]);
                }
                dp[left][right] = ans;
            }
        } 
        
        return dp[0][m + 1];
    }    
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1547_MinimumCostToCutAStick_Approach1Test.java`](../../../../../../test/java/leetcode/dp/lc_1547_minimum_cost_to_cut_a_stick/java/Solution1547_MinimumCostToCutAStick_Approach1Test.java)
- [`Solution1547_MinimumCostToCutAStick_Approach2Test.java`](../../../../../../test/java/leetcode/dp/lc_1547_minimum_cost_to_cut_a_stick/java/Solution1547_MinimumCostToCutAStick_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
