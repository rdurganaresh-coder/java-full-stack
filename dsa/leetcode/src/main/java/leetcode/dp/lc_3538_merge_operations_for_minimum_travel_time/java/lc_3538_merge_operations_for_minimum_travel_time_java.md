<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #3538 — Merge Operations for Minimum Travel Time

### *Dynamic Programming · Array, Dynamic Programming, Prefix Sum*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3538** | 🔴 Hard | Array, Dynamic Programming, Prefix Sum | [`Solution3538_MergeOperationsForMinimumTravelTime_Approach1.java`](./Solution3538_MergeOperationsForMinimumTravelTime_Approach1.java) · [`Solution3538_MergeOperationsForMinimumTravelTime_Approach2.java`](./Solution3538_MergeOperationsForMinimumTravelTime_Approach2.java) · [`Solution3538_MergeOperationsForMinimumTravelTime_Approach3.java`](./Solution3538_MergeOperationsForMinimumTravelTime_Approach3.java) | [Open Problem](https://leetcode.com/problems/merge-operations-for-minimum-travel-time/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a straight road of length `l` km, an integer `n`, an integer `k`**,** and **two** integer arrays, `position` and `time`, each of length `n`.

The array `position` lists the positions (in km) of signs in **strictly** increasing order (with `position[0] = 0` and `position[n - 1] = l`).

Each `time[i]` represents the time (in minutes) required to travel 1 km between `position[i]` and `position[i + 1]`.

You **must** perform **exactly** `k` merge operations. In one merge, you can choose any **two** adjacent signs at indices `i` and `i + 1` (with `i > 0` and `i + 1 < n`) and:

  * Update the sign at index `i + 1` so that its time becomes `time[i] + time[i + 1]`.
  * Remove the sign at index `i`.



Return the **minimum** **total** **travel time** (in minutes) to travel from 0 to `l` after **exactly** `k` merges.

**Example 1:**

**Input:** l = 10, n = 4, k = 1, position = [0,3,8,10], time = [5,8,3,6]

**Output:** 62

**Explanation:**

  * Merge the signs at indices 1 and 2. Remove the sign at index 1, and change the time at index 2 to `8 + 3 = 11`.

  * After the merge: 
    * `position` array: `[0, 8, 10]`
    * `time` array: `[5, 11, 6]`
    *   * Segment | Distance (km) | Time per km (min) | Segment Travel Time (min)  
---|---|---|---  
0 → 8 | 8 | 5 | 8 × 5 = 40  
8 → 10 | 2 | 11 | 2 × 11 = 22  
  * Total Travel Time: `40 + 22 = 62`, which is the minimum possible time after exactly 1 merge.



**Example 2:**

**Input:** l = 5, n = 5, k = 1, position = [0,1,2,3,5], time = [8,3,9,3,3]

**Output:** 34

**Explanation:**

  * Merge the signs at indices 1 and 2. Remove the sign at index 1, and change the time at index 2 to `3 + 9 = 12`.
  * After the merge: 
    * `position` array: `[0, 2, 3, 5]`
    * `time` array: `[8, 12, 3, 3]`
    *   * Segment | Distance (km) | Time per km (min) | Segment Travel Time (min)  
---|---|---|---  
0 → 2 | 2 | 8 | 2 × 8 = 16  
2 → 3 | 1 | 12 | 1 × 12 = 12  
3 → 5 | 2 | 3 | 2 × 3 = 6  
  * Total Travel Time: `16 + 12 + 6 = 34`**,** which is the minimum possible time after exactly 1 merge.



**Constraints:**

  * `1 <= l <= 10^5`
  * `2 <= n <= min(l + 1, 50)`
  * `0 <= k <= min(n - 2, 10)`
  * `position.length == n`
  * `position[0] = 0` and `position[n - 1] = l`
  * `position` is sorted in strictly increasing order.
  * `time.length == n`
  * `1 <= time[i] <= 100​`
  * `1 <= sum(time) <= 100`​​​​​​

---

## ☕ Java Solutions

### 💡 Approach 1: 100% beat || 3D DP Recurion + memorization || Partition DP || O((k.n)^2) || Explained — [`Solution3538_MergeOperationsForMinimumTravelTime_Approach1.java`](./Solution3538_MergeOperationsForMinimumTravelTime_Approach1.java)

#### 📝 Explanation

**🧠 Intuition & Thought Process Based on Your Code**

1. **Prefix Sum for Future Rate Queries**
   precompute:

   This lets you get the combined rate over any interval `[last..i]` in O(1):

2. **Traversing from Start to End & Partitioning**

   * We begin at index `i = 0` with all `k` merges available.
   * Each DP state `dp[k][i][last]` gives the min travel time from `i` to `n-1`, having done `k_used = initialK - k` merges so far, with the current rate accumulation starting at `last`.

3. **Limiting Unnecessary Computation with `till`**

   * Jumping from `i` to `j` consumes `(j - i - 1)` merges.
   * You cannot exceed available `k` merges, so `j - i - 1 <= k` ⇒ `j <= i + k + 1`.
   * This shrinks the inner loop and avoids invalid states.

4. **Concrete Example with Tabulation**

For input:

| Segment | i | last | k | Dist | Rate | Cost |
| ------- | - | ---- | - | ---- | ---- | ---- |
| 0→2     | 0 | 1    | 1 | 2    | 8    | 16   |
| 2→3     | 2 | 3    | 1 | 1    | 12   | 12   |
| 3→5     | 3 | 4    | 1 | 2    | 3    | 6    |

**⏱️**Time & Space Complexity**

* **Time:** O(n · k · n · k) = O((n·k)²).
* **Space:** O(k·n²) for `dp[k+1][n][n+1]` + O(n) for `prefix`.

---

**📄 Java Code**

_Explanation source: [original post](https://leetcode.com/problems/merge-operations-for-minimum-travel-time/solutions/6712444/)_

```java
import java.util.*;

public class Solution3538_MergeOperationsForMinimumTravelTime_Approach1 {
     static public int minTravelTime(int l, int n, int k, int[] positions, int[] times) {
        int[] prefix = new int[n];
        prefix[0] = times[0];
        for (int idx = 1; idx < n - 1; idx++)
            prefix[idx] = prefix[idx - 1] + times[idx];
        Integer[][][] dp = new Integer[k + 1][n][n + 1];
        return (int) solve(k, 0, 0, n, positions, prefix, dp);
    }

    static private int solve(int k, int i, int last, int n, int[] positions, int[] prefix, Integer[][][] dp) {
        if (i == n - 1) {
            if (k == 0) return 0;
            return 10000000;
        }

        if (dp[k][i][last] != null) return dp[k][i][last];

        int rate = prefix[i] - (last > 0 ? prefix[last - 1] : 0), ans = 10000000;
        int till = Math.min(n - 1, i + k + 1);
        for (int j = i + 1; j <= till; j++) {
            int dist = positions[j] - positions[i];
            int temp = dist * rate + solve(k - (j - i - 1), j, i + 1, n, positions, prefix, dp);
            ans = Math.min(ans, temp);
        }
        return dp[k][i][last] = ans;
    }
}
```

### 💡 Approach 2: ⭐️4D-DP solution(without prefix) with Explanation and Diagram✅|| CPP | Java | Python — [`Solution3538_MergeOperationsForMinimumTravelTime_Approach2.java`](./Solution3538_MergeOperationsForMinimumTravelTime_Approach2.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
It is Observable that previous choices will definetly affect the current choice, So DP is the key to divide the main problem into Subproblem.
**Approach**

<!-- Describe your approach to solving the problem. -->
we can select the index $$i$$ such that $$0<i<(n-1)$$.

We will traverse each index $$i$$ and do the pick not pick based on the value of $$k$$. At each $$i$$ we will also calculate the extra minutes used by simply finding the distance between $$i$$ and $$(i-1)$$ position and multiplying it with the time.

Now the main part comes to play, i.e. $$Time$$.How can we calculate the time based on previous choices of the operation. So in the DP part we maintain 2 states for time, one state for previous time and other for next time. See the figure:

So each index $$i$$ can be associated with 2 times. At each index we have a choice of using the operation(if $$k>0$$) or simply add the minutes without performing the operation.

If we apply the operation then the following changes take place:

If we dont apply operation, then following will be the state updation:

**Summary of States(4-D)**

1. Index $$i$$:  As we iterate we need to store the index and corresponding answer for it.
2. $$k$$: At each index we need to know wether it is possible to perform an operation or not.
[**NOTE:** In the base case we should check if we have performed exactly $$k$$ operation or not.]
3. $$pt$$: $$pt$$ deontes $$previous$$ $$time$$. It represents the time on the left side of each index.
4. $$nt$$: $$nt$$ deontes $$next$$ $$time$$  i.e. the time on the right side of the index $$i$$.

Now value of $$n$$ ranges from $$[2,50]$$ and also if we are allowed to perform n-2 operation then the $$'next$$  $$time'$$ will be equal to the summation of summation of time vector, and it is given that $$sum(time)$$ is upperbounded by 100. So for $$pt$$ and $$nt$$  we will need vectors of size minimum $$100$$.

**Time complexity**

<!-- Add your time complexity here, e.g. $$O(n)$$ -->
$$O(n*k*101*101) = O(n*k*1e4)$$
- n*k can go uptill 500 (50 * 10) so overall time complexity can go upto $$O(5*1e6)$$ + some recursive stack overhead.

**Space complexity**

<!-- Add your space complexity here, e.g. $$O(n)$$ -->
$$O(n*k*1e4)$$

_Explanation source: [original post](https://leetcode.com/problems/merge-operations-for-minimum-travel-time/solutions/6713350/)_

```java
import java.util.*;

public class Solution3538_MergeOperationsForMinimumTravelTime_Approach2 {
    int[][][][] dp;

    public int sol(List<Integer> p, List<Integer> t, int i, int k, int pt, int nt) {
        int n = p.size();
        if (i >= n) {
            if (k != 0)
                return (int) 1e8;
            else
                return 0;
        }
        if (dp[i][k][pt][nt] != -1)
            return dp[i][k][pt][nt];

        int ans = ((p.get(i) - p.get(i - 1)) * pt) + sol(p, t, i + 1, k, nt, t.get(i + 1));
        if (k > 0 && i < n - 1) {
            int tans = ((p.get(i) - p.get(i - 1)) * pt) + sol(p, t, i + 1, k - 1, pt, t.get(i + 1) + nt);
            ans = Math.min(ans, tans);
        }
        return dp[i][k][pt][nt] = ans;
    }
    public int minTravelTime(int l, int n, int k, int[] pArr, int[] tArr) 
    {
        List<Integer> p = new ArrayList<>();
        for (int x : pArr) p.add(x);
        List<Integer> t = new ArrayList<>();
        for (int x : tArr) t.add(x);
        dp = new int[n + 1][k + 1][101][101];
        for (int[][][] a : dp)
            for (int[][] b : a)
                for (int[] c : b)
                    Arrays.fill(c, -1);
        t.add(t.get(t.size() - 1));
        return sol(p, t, 1, k, t.get(0), t.get(1));
    }
}
```

### 💡 Approach 3: 2D DP - Detailed Explanation - Python/Java/C++ — [`Solution3538_MergeOperationsForMinimumTravelTime_Approach3.java`](./Solution3538_MergeOperationsForMinimumTravelTime_Approach3.java)

#### 📝 Explanation

**Intuition**

The key idea is that each merge operation allows combining adjacent segments to potentially reduce the travel time. Since merging can change the cost structure between positions, we need a dynamic programming (DP) approach to explore all possible merges and transitions efficiently. By considering how many merges have been used and the current state of the road, we can find the minimum travel time after exactly k merges.

**Approach**

1. **Precompute** the prefix sum of time, called $pref\_t$, to quickly calculate the total time between two positions
2. **Define** a DP table $dp[i][m]$ where:
- $i$ is the current position index
- $m$ is the number of merges used so far
- $dp[i][m]$ is a dictionary mapping accumulated time per km to the minimum total travel time to reach position i using m merges
3. **Start** from position $1$:
- For each position $i$, number of merges $m$, and accumulated time $accum$, we try moving to every next position $j > i$
- The number of merges used to go from $i$ to $j$ is $j - i - 1$ (we merge the signs between $i$ and $j$).
If the total merges $m + (j - i - 1)$ do not exceed $k$, update the DP state for position $j$
4. **Finally**, among all DP states at position $n - 1$ with exactly $k$ merges, choose the minimum total travel time

**Complexity**

- **Time complexity**: $O(n^2 \times k)$
- **Space complexity**: $O(n^2 \times k)$

_Explanation source: [original post](https://leetcode.com/problems/merge-operations-for-minimum-travel-time/solutions/6712454/)_

```java
import java.util.*;

public class Solution3538_MergeOperationsForMinimumTravelTime_Approach3 {
    public int minTravelTime(int l, int n, int k, int[] position, int[] time) {
        long[] pref_t = new long[n];
        pref_t[0] = time[0];
        for (int i = 1; i < n; i++) {
            pref_t[i] = pref_t[i - 1] + time[i];
        }

        List<Map<Integer, Long>>[] dp = new List[n];
        for (int i = 0; i < n; i++) {
            dp[i] = new ArrayList<>();
            for (int m = 0; m <= k; m++) {
                dp[i].add(new HashMap<>());
            }
        }
        dp[0].get(0).put(time[0], 0L);

        for (int i = 0; i < n; i++) {
            for (int m = 0; m <= k; m++) {
                for (Map.Entry<Integer, Long> e : dp[i].get(m).entrySet()) {
                    int accum = e.getKey();
                    long time_t = e.getValue();
                    for (int j = i + 1; j < n; j++) {
                        int rem = j - i - 1;
                        if (m + rem > k) continue;
                        long seg_time = (long)(position[j] - position[i]) * accum;
                        long new_time = time_t + seg_time;
                        int new_acc = (int)(pref_t[j] - pref_t[i]);
                        int rd = m + rem;
                        Long curr = dp[j].get(rd).get(new_acc);
                        if (curr == null || new_time < curr) {
                            dp[j].get(rd).put(new_acc, new_time);
                        }
                    }
                }
            }
        }

        long res = Long.MAX_VALUE;
        for (long time_t : dp[n - 1].get(k).values()) {
            res = Math.min(res, time_t);
        }
        return (int)res;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3538_MergeOperationsForMinimumTravelTime_Approach1Test.java`](../../../../../../test/java/leetcode/dp/lc_3538_merge_operations_for_minimum_travel_time/java/Solution3538_MergeOperationsForMinimumTravelTime_Approach1Test.java)
- [`Solution3538_MergeOperationsForMinimumTravelTime_Approach2Test.java`](../../../../../../test/java/leetcode/dp/lc_3538_merge_operations_for_minimum_travel_time/java/Solution3538_MergeOperationsForMinimumTravelTime_Approach2Test.java)
- [`Solution3538_MergeOperationsForMinimumTravelTime_Approach3Test.java`](../../../../../../test/java/leetcode/dp/lc_3538_merge_operations_for_minimum_travel_time/java/Solution3538_MergeOperationsForMinimumTravelTime_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
