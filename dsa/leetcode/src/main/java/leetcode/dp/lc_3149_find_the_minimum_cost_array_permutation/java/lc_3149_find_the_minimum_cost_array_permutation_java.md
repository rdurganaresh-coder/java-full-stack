<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #3149 — Find the Minimum Cost Array Permutation

### *Dynamic Programming · Array, Dynamic Programming, Bit Manipulation, Bitmask*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3149** | 🔴 Hard | Array, Dynamic Programming, Bit Manipulation, Bitmask | [`Solution3149_FindTheMinimumCostArrayPermutation_Approach1.java`](./Solution3149_FindTheMinimumCostArrayPermutation_Approach1.java) · [`Solution3149_FindTheMinimumCostArrayPermutation_Approach2.java`](./Solution3149_FindTheMinimumCostArrayPermutation_Approach2.java) | [Open Problem](https://leetcode.com/problems/find-the-minimum-cost-array-permutation/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an array `nums` which is a permutation of `[0, 1, 2, ..., n - 1]`. The **score** of any permutation of `[0, 1, 2, ..., n - 1]` named `perm` is defined as:

`score(perm) = |perm[0] - nums[perm[1]]| + |perm[1] - nums[perm[2]]| + ... + |perm[n - 1] - nums[perm[0]]|`

Return the permutation `perm` which has the **minimum** possible score. If _multiple_ permutations exist with this score, return the one that is lexicographically smallest among them.

**Example 1:**

**Input:** nums = [1,0,2]

**Output:** [0,1,2]

**Explanation:**

**![](./images/lc_3149_find_the_minimum_cost_array_permutation_img1.gif)**

The lexicographically smallest permutation with minimum cost is `[0,1,2]`. The cost of this permutation is `|0 - 0| + |1 - 2| + |2 - 1| = 2`.

**Example 2:**

**Input:** nums = [0,2,1]

**Output:** [0,2,1]

**Explanation:**

**![](./images/lc_3149_find_the_minimum_cost_array_permutation_img2.gif)**

The lexicographically smallest permutation with minimum cost is `[0,2,1]`. The cost of this permutation is `|0 - 1| + |2 - 2| + |1 - 0| = 2`.

**Constraints:**

  * `2 <= n == nums.length <= 14`
  * `nums` is a permutation of `[0, 1, 2, ..., n - 1]`.

---

## ☕ Java Solutions

### 💡 Approach 1: Leetcode 3149 (backtracking) — [`Solution3149_FindTheMinimumCostArrayPermutation_Approach1.java`](./Solution3149_FindTheMinimumCostArrayPermutation_Approach1.java)

#### 📝 Explanation

**Intuition**

We’re trying every possible order of visiting indices, adding the cost step by step, and the moment a partial order already costs more than the best we’ve seen, we stop early.

**Approach**

- We need a permutation of indices that forms a cycle with minimum cost
Cost = sum of |prevIndex − nums[currIndex]| + last-to-first cost.

- Use backtracking (DFS) to try all permutations starting from 0
(fixing start ensures lexicographically smallest result).

- Maintain:

      visited[] → which indices are used

      temp[] → current permutation

      sum → cost so far

- Pruning: if sum ≥ currentMin, stop exploring that path (avoids TLE).

- When permutation is complete, close the cycle, update answer if cost is smaller.

**Complexity**

- Time complexity:
O(n!)

- Space complexity:
O(n)

_Explanation source: [original post](https://leetcode.com/problems/find-the-minimum-cost-array-permutation/solutions/7452465/)_

```java
import java.util.*;

public class Solution3149_FindTheMinimumCostArrayPermutation_Approach1 {
    int n;
    int minsum = Integer.MAX_VALUE;
    int[] result;

    public int[] findPermutation(int[] nums) {
        n = nums.length;
        boolean[] visited = new boolean[n];
        int[] temp = new int[n];

        temp[0] = 0;     
        visited[0] = true;

        backtrack(nums, visited, temp, 1, 0);
        return result;       
    }

    private void backtrack(int[] nums, boolean[] visited, int[] temp, int idx, int sum) {

        if (sum >= minsum) return;

        if (idx == n) {
            sum += Math.abs(temp[n - 1] - nums[temp[0]]); 
            if (sum < minsum) {
                minsum = sum;
                result = temp.clone();
            }
            return;
        }

        for (int i = 0; i < n; i++) {
            if (!visited[i]) {
                visited[i] = true;
                temp[idx] = i;

                int cost = Math.abs(temp[idx - 1] - nums[temp[idx]]);
                backtrack(nums, visited, temp, idx + 1, sum + cost);

                visited[i] = false;
            }
        }
    }
}
```

### 💡 Approach 2: 67ms Beats 100% (WITH PROOF) | Clean Bottom-Up DP | O(n*n*2^n) — [`Solution3149_FindTheMinimumCostArrayPermutation_Approach2.java`](./Solution3149_FindTheMinimumCostArrayPermutation_Approach2.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
We can traverse through all possible states and figure out the best score.
We use $dp[prevIndex][bitmask]$ to track the min score, and we store each state's best path with $path[prevIndex][bitmask]$.
Then at the end, we can traverse back through the best path and return it as an array.

The transition is $dp[i][mask] = min(dp[j][mask $^$ (1 << i)] + abs(i - nums[j]))$ for all $i$ and all $j$
The base state is $dp[i][1 << i] = abs(i - nums[0])$ for all $i$.

**The Comments Will Guide You.**

**Complexity**

- Time complexity: $$O(n * n * 2^n)$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: $$O(n * 2 ^ n)$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/find-the-minimum-cost-array-permutation/solutions/7286516/)_

```java
import java.util.*;

public class Solution3149_FindTheMinimumCostArrayPermutation_Approach2 {
    public int[] findPermutation(int[] nums) {
        int n = nums.length - 1, m = 1 << n; //pretend like the permutation is 1-indexed cuz 0's pos is fixed
        int[][] dp = new int[n][m]; //store best value
        int[][] path = new int[n][m]; //store best index

        //fill up dp array with INF, and initialize base case as dp[i][1 << i] = score(i + 1, nums[0])
        for(int i = 0; i < n; i++) {
            Arrays.fill(dp[i], Integer.MAX_VALUE);
            dp[i][1 << i] = Math.abs(i + 1 - nums[0]);
            path[i][1 << i] = -1;
        }

        //traverse all states dp[prevIndex][bitmask]
        for(int i = 1; i < m; i++) {
            for(int j = 0; j < n; j++) {
                int filter = 1 << j;
                if((filter & i) == 0) continue;
                for(int k = 0; k < n; k++) {
                    if(j == k || (i & (1 << k)) == 0) continue;
                    int val = dp[k][i ^ filter] + Math.abs(j + 1 - nums[k + 1]);
                    if(val < dp[j][i]) { //track the best value and it's path
                        dp[j][i] = val;
                        path[j][i] = k;
                    }
                }
            }
        }

        //loop through dp[i][full_mask] and find the best path
        int min = Integer.MAX_VALUE, index = -1, mask = m - 1;
        for(int i = 0; i < n; i++) {
            int val = dp[i][mask] + nums[i + 1]; //add the final score(nums[i], 0), as the last element loops back to 0
            if(val < min) {
                min = val;
                index = i;
            }
        }
        
        //go through the best path and make it into an array
        int[] ans = new int[n + 1];
        for(int i = 0; i < n; i++) {
            ans[i + 1] = index + 1;
            int filter = 1 << index;
            index = path[index][mask];
            mask ^= filter;
        }
        return ans;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3149_FindTheMinimumCostArrayPermutation_Approach1Test.java`](../../../../../../test/java/leetcode/dp/lc_3149_find_the_minimum_cost_array_permutation/java/Solution3149_FindTheMinimumCostArrayPermutation_Approach1Test.java)
- [`Solution3149_FindTheMinimumCostArrayPermutation_Approach2Test.java`](../../../../../../test/java/leetcode/dp/lc_3149_find_the_minimum_cost_array_permutation/java/Solution3149_FindTheMinimumCostArrayPermutation_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
