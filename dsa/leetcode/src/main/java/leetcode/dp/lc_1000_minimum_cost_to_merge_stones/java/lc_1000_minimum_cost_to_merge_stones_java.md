<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #1000 — Minimum Cost to Merge Stones

### *Dynamic Programming · Array, Dynamic Programming, Prefix Sum*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1000** | 🔴 Hard | Array, Dynamic Programming, Prefix Sum | [`Solution1000_MinimumCostToMergeStones_Approach1.java`](./Solution1000_MinimumCostToMergeStones_Approach1.java) · [`Solution1000_MinimumCostToMergeStones_Approach2.java`](./Solution1000_MinimumCostToMergeStones_Approach2.java) · [`Solution1000_MinimumCostToMergeStones_Approach3.java`](./Solution1000_MinimumCostToMergeStones_Approach3.java) | [Open Problem](https://leetcode.com/problems/minimum-cost-to-merge-stones/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

There are `n` piles of `stones` arranged in a row. The `i^th` pile has `stones[i]` stones.

A move consists of merging exactly `k` **consecutive** piles into one pile, and the cost of this move is equal to the total number of stones in these `k` piles.

Return _the minimum cost to merge all piles of stones into one pile_. If it is impossible, return `-1`.

**Example 1:**
    
    
    **Input:** stones = [3,2,4,1], k = 2
    **Output:** 20
    **Explanation:** We start with [3, 2, 4, 1].
    We merge [3, 2] for a cost of 5, and we are left with [5, 4, 1].
    We merge [4, 1] for a cost of 5, and we are left with [5, 5].
    We merge [5, 5] for a cost of 10, and we are left with [10].
    The total cost was 20, and this is the minimum possible.
    

**Example 2:**
    
    
    **Input:** stones = [3,2,4,1], k = 3
    **Output:** -1
    **Explanation:** After any merge operation, there are 2 piles left, and we can't merge anymore.  So the task is impossible.
    

**Example 3:**
    
    
    **Input:** stones = [3,5,1,2,6], k = 3
    **Output:** 25
    **Explanation:** We start with [3, 5, 1, 2, 6].
    We merge [5, 1, 2] for a cost of 8, and we are left with [3, 8, 6].
    We merge [3, 8, 6] for a cost of 17, and we are left with [17].
    The total cost was 25, and this is the minimum possible.
    

**Constraints:**

  * `n == stones.length`
  * `1 <= n <= 30`
  * `1 <= stones[i] <= 100`
  * `2 <= k <= 30`

---

## ☕ Java Solutions

### 💡 Approach 1: DP | Memo | Easy & Intuitive Solution — [`Solution1000_MinimumCostToMergeStones_Approach1.java`](./Solution1000_MinimumCostToMergeStones_Approach1.java)

#### 📝 Explanation

**# Intuition**
The key observation is that merging exactly `k` consecutive piles reduces the total number of piles by `k - 1`.

Therefore, to merge `n` piles into exactly one pile, we must have:

`(n - 1) % (k - 1) == 0`

For the DP, we consider an interval `[i, j]` and find the minimum cost to merge it into the required number of piles. Since the piles are merged consecutively, we can split the interval at valid positions and combine the results.

A prefix sum is used to calculate the sum of any interval in `O(1)` time.

**# Approach**
1. First check whether it is possible to merge all piles into one. If not, return `-1`.
2. Build a prefix sum array to quickly calculate interval sums.
3. Use memoization where `dp[i][j]` represents the minimum cost to merge the interval `[i, j]`.
4. Try every valid split:
   - The split position increases by `k - 1`, because each merge reduces the number of piles by `k - 1`.
5. Take the minimum cost among all valid splits.
6. If the interval can be merged into exactly one pile, add the sum of that interval to the cost.
7. Return the result for the complete interval `[0, n - 1]`.

**# Complexity**
- Time complexity: `O(n³ / (k - 1))`, which is `O(n³)` in the worst case.
- Space complexity: `O(n²)`

**Companies**

|  **DE Shaw** |  **Amazon** |  **Google** |  **Microsoft** |
|---|---|---|---|

**# Code**

_Explanation source: [original post](https://leetcode.com/problems/minimum-cost-to-merge-stones/solutions/8556671/)_

```java
import java.util.*;

public class Solution1000_MinimumCostToMergeStones_Approach1 {

    int[][] dp;
    int[] prefix;
    int k;

    int INF = Integer.MAX_VALUE / 2;

    public int mergeStones(int[] stones, int k) {

        int n = stones.length;

        // Check if it is possible to end with one pile
        if ((n - 1) % (k - 1) != 0) {
            return -1;
        }

        this.k = k;

        // Prefix sum
        prefix = new int[n + 1];

        for (int i = 0; i < n; i++) {
            prefix[i + 1] = prefix[i] + stones[i];
        }

        // Memoization table
        dp = new int[n][n];

        for (int[] row : dp) {
            Arrays.fill(row, -1);
        }

        return helper(0, n - 1);
    }

    private int helper(int i, int j) {

        // One pile needs no cost
        if (i == j) {
            return 0;
        }

        // Already calculated
        if (dp[i][j] != -1) {
            return dp[i][j];
        }

        int ans = INF;

        // Try every valid split
        for (int mid = i; mid < j; mid += k - 1) {

            int left = helper(i, mid);
            int right = helper(mid + 1, j);

            ans = Math.min(ans, left + right);
        }

        // Can this interval become exactly one pile?
        if ((j - i) % (k - 1) == 0) {

            int sum = prefix[j + 1] - prefix[i];

            ans += sum;
        }

        return dp[i][j] = ans;
    }
}
```

### 💡 Approach 2: 🚀 K-way Partitioning: Vectorized Interval Optimization 💰 || Java || Easy Explanation || Beats 100% — [`Solution1000_MinimumCostToMergeStones_Approach2.java`](./Solution1000_MinimumCostToMergeStones_Approach2.java)

#### 📝 Explanation

**Intuition**

In high-performance algorithm design, the goal is often to move away from generic templates and toward a solution that mirrors the physical constraints of the problem. For the Minimum Cost to Merge Stones, we treat the piles as a discrete signal that must be collapsed through a specific parity.

**Approach**

**1. The Physical Constraint: Parity Check ⛓️**

The first step in any optimization is defining the feasibility boundary. To merge n piles into 1 using k-sized steps, the system must satisfy the following parity:
(n−1)(modk−1)==0
If this condition isn't met, the state space cannot converge to a single pile, and the cost is infinite.

**2. The Strategy: Signal Integration & State Pruning 🔨**

We solve this by mapping the problem to a K-way Partitioning Manifold:

- **Vectorized Signal Integration:** We treat the stones as a field and use np.cumsum to create an Integral Image. This allows us to calculate the merge cost for any window [i,j] in O(1) time, eliminating manual accumulation loops.
- **Active Set Pruning (3D Memoization):** By introducing a third parameter (p) representing the target number of piles, we prune the search space. The solver only evaluates paths that are mathematically capable of reaching the K-merge target.

**Complexity**

- Time complexity:
$$O(nlogn)$$

- Space complexity:
$$O(n)
$$

_Explanation source: [original post](https://leetcode.com/problems/minimum-cost-to-merge-stones/solutions/8384549/)_

```java
import java.util.*;

public class Solution1000_MinimumCostToMergeStones_Approach2 {
    int n;
    int[][] dp;
    public int mergeStones(int[] stones, int k) {
        n = stones.length;
        if((n-1) % (k-1) != 0){
            return -1;
        }

        int[] pre = new int[n];
        pre[0] = stones[0];
        for(int i = 1; i<n; i++){
            pre[i] = pre[i-1]+stones[i];
        }

        dp = new int[n][n];
        for(int[] a : dp){
            Arrays.fill(a,-1);
        }
        return helper(stones,k,0,n-1, pre);
    }
    public int helper(int[] stones, int k, int i, int j, int[] pre){
        if(i == j){
            return 0;
        }

        if(dp[i][j] != -1){
            return dp[i][j];
        } 

        int ans = Integer.MAX_VALUE;
        for(int a = i; a<j; a+=(k-1)){
            int left = helper(stones,k,i,a,pre);
            int right = helper(stones,k,a+1,j,pre);
            ans = Math.min(ans,left+right);
        }

        if((j-i) % (k-1) == 0){
            ans += pre[j]-(i == 0 ? 0 : pre[i-1]);
        }
        return dp[i][j] = ans;
    }
}
```

### 💡 Approach 3: DP: Intervals N-K — [`Solution1000_MinimumCostToMergeStones_Approach3.java`](./Solution1000_MinimumCostToMergeStones_Approach3.java)

#### 📝 Explanation

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

_Explanation source: [original post](https://leetcode.com/problems/minimum-cost-to-merge-stones/solutions/7789881/)_

```java
import java.util.*;

*/

public class Solution1000_MinimumCostToMergeStones_Approach3 {
    public int mergeStones(int[] stones, int k) {
        int n = stones.length;
        if ((n - 1) % (k - 1) != 0) return -1;

        // prefixSum[i] = sum of stones[0: i - 1]
        int[] prefixSum = buildPrefixSum(stones);

        int[][] dp = new int[n][n];
        for (int i = n - 1; i >= 0; i--) {
            // induction rule
            for (int j = i + k - 1; j < n; j++) {
                // step 1: try splitting [i: j] into 2 non-empty halves and do k-way merge separately
                // initialize dp[i][j] as picking p = i
                dp[i][j] = dp[i][i] + dp[i + 1][j];
                for (int p = i + (k - 1); p < j; p += k - 1) {
                    dp[i][j] = Math.min(
                        dp[i][j], dp[i][p] + dp[p + 1][j]
                    );
                }

                // step 2: merge the remaining stones after the individually merged 2 halves, if possible
                if ((j - i) % (k - 1) == 0) 
                    dp[i][j] += prefixSum[j + 1] - prefixSum[i];
            }
        }

        return dp[0][n - 1];
    }

    private int[] buildPrefixSum(int[] arr) {
        int[] prefixSum = new int[arr.length + 1];
        for (int i = 0; i < arr.length; i++) {
            prefixSum[i + 1] = prefixSum[i] + arr[i];
        }

        return prefixSum;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1000_MinimumCostToMergeStones_Approach1Test.java`](../../../../../../test/java/leetcode/dp/lc_1000_minimum_cost_to_merge_stones/java/Solution1000_MinimumCostToMergeStones_Approach1Test.java)
- [`Solution1000_MinimumCostToMergeStones_Approach2Test.java`](../../../../../../test/java/leetcode/dp/lc_1000_minimum_cost_to_merge_stones/java/Solution1000_MinimumCostToMergeStones_Approach2Test.java)
- [`Solution1000_MinimumCostToMergeStones_Approach3Test.java`](../../../../../../test/java/leetcode/dp/lc_1000_minimum_cost_to_merge_stones/java/Solution1000_MinimumCostToMergeStones_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
