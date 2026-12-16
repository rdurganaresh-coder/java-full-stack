<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #2770 — Maximum Number of Jumps to Reach the Last Index

### *Dynamic Programming · Array, Dynamic Programming*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2770** | 🟡 Medium | Array, Dynamic Programming | [`Solution2770_MaximumNumberOfJumpsToReachTheLastIndex_Approach1.java`](./Solution2770_MaximumNumberOfJumpsToReachTheLastIndex_Approach1.java) · [`Solution2770_MaximumNumberOfJumpsToReachTheLastIndex_Approach2.java`](./Solution2770_MaximumNumberOfJumpsToReachTheLastIndex_Approach2.java) · [`Solution2770_MaximumNumberOfJumpsToReachTheLastIndex_Approach3.java`](./Solution2770_MaximumNumberOfJumpsToReachTheLastIndex_Approach3.java) | [Open Problem](https://leetcode.com/problems/maximum-number-of-jumps-to-reach-the-last-index/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a **0-indexed** array `nums` of `n` integers and an integer `target`.

You are initially positioned at index `0`. In one step, you can jump from index `i` to any index `j` such that:

  * `0 <= i < j < n`
  * `-target <= nums[j] - nums[i] <= target`



Return _the**maximum number of jumps** you can make to reach index_ `n - 1`.

If there is no way to reach index `n - 1`, return `-1`.

**Example 1:**
    
    
    **Input:** nums = [1,3,6,4,1,2], target = 2
    **Output:** 3
    **Explanation:** To go from index 0 to index n - 1 with the maximum number of jumps, you can perform the following jumping sequence:
    - Jump from index 0 to index 1. 
    - Jump from index 1 to index 3.
    - Jump from index 3 to index 5.
    It can be proven that there is no other jumping sequence that goes from 0 to n - 1 with more than 3 jumps. Hence, the answer is 3. 

**Example 2:**
    
    
    **Input:** nums = [1,3,6,4,1,2], target = 3
    **Output:** 5
    **Explanation:** To go from index 0 to index n - 1 with the maximum number of jumps, you can perform the following jumping sequence:
    - Jump from index 0 to index 1.
    - Jump from index 1 to index 2.
    - Jump from index 2 to index 3.
    - Jump from index 3 to index 4.
    - Jump from index 4 to index 5.
    It can be proven that there is no other jumping sequence that goes from 0 to n - 1 with more than 5 jumps. Hence, the answer is 5. 

**Example 3:**
    
    
    **Input:** nums = [1,3,6,4,1,2], target = 0
    **Output:** -1
    **Explanation:** It can be proven that there is no jumping sequence that goes from 0 to n - 1. Hence, the answer is -1. 
    

**Constraints:**

  * `2 <= nums.length == n <= 1000`
  * `-10^9 <= nums[i] <= 10^9`
  * `0 <= target <= 2 * 10^9`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution2770_MaximumNumberOfJumpsToReachTheLastIndex_Approach1.java`](./Solution2770_MaximumNumberOfJumpsToReachTheLastIndex_Approach1.java)

```java
import java.util.*;

public class Solution2770_MaximumNumberOfJumpsToReachTheLastIndex_Approach1 {

    public int maximumJumps(int[] nums, int target) {
        int n = nums.length;
        int[] memo = new int[n];
        Arrays.fill(memo, Integer.MIN_VALUE);

        int ans = dfs(0, nums, target, memo);
        return ans < 0 ? -1 : ans;
    }

    private int dfs(int i, int[] nums, int target, int[] memo) {
        int n = nums.length;
        if (i == n - 1) {
            return 0;
        }
        if (memo[i] != Integer.MIN_VALUE) {
            return memo[i];
        }
        int res = Integer.MIN_VALUE;
        for (int j = i + 1; j < n; j++) {
            if (Math.abs(nums[i] - nums[j]) <= target) {
                res = Math.max(res, dfs(j, nums, target, memo) + 1);
            }
        }
        return memo[i] = res;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution2770_MaximumNumberOfJumpsToReachTheLastIndex_Approach2.java`](./Solution2770_MaximumNumberOfJumpsToReachTheLastIndex_Approach2.java)

```java
import java.util.*;

public class Solution2770_MaximumNumberOfJumpsToReachTheLastIndex_Approach2 {

    public int maximumJumps(int[] nums, int target) {
        int n = nums.length;
        int[] dp = new int[n];
        Arrays.fill(dp, Integer.MIN_VALUE);
        dp[0] = 0;

        for (int i = 1; i < n; i++) {
            for (int j = 0; j < i; j++) {
                if (Math.abs(nums[j] - nums[i]) <= target) {
                    dp[i] = Math.max(dp[i], dp[j] + 1);
                }
            }
        }

        return dp[n - 1] < 0 ? -1 : dp[n - 1];
    }
}
```

### 💡 Approach 3: 🔥 Top-Down + Bottom-Up DP Solution | Easy Explanation 🚀 — [`Solution2770_MaximumNumberOfJumpsToReachTheLastIndex_Approach3.java`](./Solution2770_MaximumNumberOfJumpsToReachTheLastIndex_Approach3.java)

#### 📝 Explanation

**Intuition**

- We need to find the maximum number of jumps to reach the last index.
From any index i, we can jump to index j only if:

- So for every position, we try all possible valid next jumps and choose the path that gives the maximum number of jumps.

- Since the same states can be visited multiple times, we use memoization (Top-Down DP) to store already computed answers and avoid repeated calculations.

**Approach**

Use a DP array to store the maximum jumps needed to reach each index.
1. Start from the first index because it is already reachable.
1. For every index, check all previous indices.
1. If the jump condition is valid and the previous index is reachable, update the current index with the maximum jumps possible.
1. Finally, return the value stored at the last index

**Complexity**

- Time complexity:O(n^2)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:O(n)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/maximum-number-of-jumps-to-reach-the-last-index/solutions/8181633/)_

```java
import java.util.*;

public class Solution2770_MaximumNumberOfJumpsToReachTheLastIndex_Approach3 {
    public int maximumJumps(int[] nums, int target) {

        int n = nums.length;

        // dp[i] stores maximum jumps to reach index i
        int[] dp = new int[n];

        // Mark all indices unreachable
        Arrays.fill(dp, -1);

        // Starting index needs 0 jumps
        dp[0] = 0;

        for(int i = 1; i < n; i++) {

            // Check all previous indices
            for(int j = 0; j < i; j++) {

                // Valid jump and previous index reachable
                if(Math.abs(nums[i] - nums[j]) <= target && dp[j] != -1) {

                    // Update maximum jumps
                    dp[i] = Math.max(dp[i], dp[j] + 1);
                }
            }
        }

        return dp[n - 1];
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2770_MaximumNumberOfJumpsToReachTheLastIndex_Approach1Test.java`](../../../../../../test/java/leetcode/dp/lc_2770_maximum_number_of_jumps_to_reach_the_last_index/java/Solution2770_MaximumNumberOfJumpsToReachTheLastIndex_Approach1Test.java)
- [`Solution2770_MaximumNumberOfJumpsToReachTheLastIndex_Approach2Test.java`](../../../../../../test/java/leetcode/dp/lc_2770_maximum_number_of_jumps_to_reach_the_last_index/java/Solution2770_MaximumNumberOfJumpsToReachTheLastIndex_Approach2Test.java)
- [`Solution2770_MaximumNumberOfJumpsToReachTheLastIndex_Approach3Test.java`](../../../../../../test/java/leetcode/dp/lc_2770_maximum_number_of_jumps_to_reach_the_last_index/java/Solution2770_MaximumNumberOfJumpsToReachTheLastIndex_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
