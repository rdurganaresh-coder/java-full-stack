<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #1959 — Minimum Total Space Wasted With K Resizing Operations

### *Dynamic Programming · Array, Dynamic Programming, Prefix Sum*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1959** | 🟡 Medium | Array, Dynamic Programming, Prefix Sum | [`Solution1959_MinimumTotalSpaceWastedWithKResizingOperations_Approach1.java`](./Solution1959_MinimumTotalSpaceWastedWithKResizingOperations_Approach1.java) · [`Solution1959_MinimumTotalSpaceWastedWithKResizingOperations_Approach2.java`](./Solution1959_MinimumTotalSpaceWastedWithKResizingOperations_Approach2.java) | [Open Problem](https://leetcode.com/problems/minimum-total-space-wasted-with-k-resizing-operations/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are currently designing a dynamic array. You are given a **0-indexed** integer array `nums`, where `nums[i]` is the number of elements that will be in the array at time `i`. In addition, you are given an integer `k`, the **maximum** number of times you can **resize** the array (to**any** size).

The size of the array at time `t`, `size_t`, must be at least `nums[t]` because there needs to be enough space in the array to hold all the elements. The **space wasted** at time `t` is defined as `size_t - nums[t]`, and the **total** space wasted is the **sum** of the space wasted across every time `t` where `0 <= t < nums.length`.

Return _the**minimum** **total space wasted** if you can resize the array at most_ `k` _times_.

**Note:** The array can have **any size** at the start and does**not** count towards the number of resizing operations.

**Example 1:**
    
    
    **Input:** nums = [10,20], k = 0
    **Output:** 10
    **Explanation:** size = [20,20].
    We can set the initial size to be 20.
    The total wasted space is (20 - 10) + (20 - 20) = 10.
    

**Example 2:**
    
    
    **Input:** nums = [10,20,30], k = 1
    **Output:** 10
    **Explanation:** size = [20,20,30].
    We can set the initial size to be 20 and resize to 30 at time 2. 
    The total wasted space is (20 - 10) + (20 - 20) + (30 - 30) = 10.
    

**Example 3:**
    
    
    **Input:** nums = [10,20,15,30,20], k = 2
    **Output:** 15
    **Explanation:** size = [10,20,20,30,30].
    We can set the initial size to 10, resize to 20 at time 1, and resize to 30 at time 3.
    The total wasted space is (10 - 10) + (20 - 20) + (20 - 15) + (30 - 30) + (30 - 20) = 15.
    

**Constraints:**

  * `1 <= nums.length <= 200`
  * `1 <= nums[i] <= 10^6`
  * `0 <= k <= nums.length - 1`

---

## ☕ Java Solutions

### 💡 Approach 1: 🚀 Dynamic Programming | Java — [`Solution1959_MinimumTotalSpaceWastedWithKResizingOperations_Approach1.java`](./Solution1959_MinimumTotalSpaceWastedWithKResizingOperations_Approach1.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
The problem can be framed as partitioning an array into at most `k+1` contiguous segments.

Since you can resize the array `k` times (and the initial size is "free"), you have `k+1` "slots" to set a fixed capacity. Within each segment, the capacity must be at least the maximum value in that range to avoid overflow.

1. The **"Lid" Concept**: Imagine the array as a histogram. For each segment you create, you are placing a flat "lid" over the bars. To fit all bars, the lid must be as high as the tallest bar in that segment.
2. Calculating Waste: In any segment `[i,j]`, the total space used is `max(nums[i...j])X length`. The wasted space is:

$$Waste(i,j) = (maxHeight * segmentLength) - \sum_{t=i}^{j} nums[t] $$

3. Optimal Substructure: The best way to partition the array from index `idx` with `k` resizes depends on picking an optimal first segment `[idx,i]` and then solving the same problem for the remaining array `[i+1,n]` with `k-1` resizes.

**Approach**

<!-- Describe your approach to solving the problem. -->
The solution uses Bottom-Up Dynamic Programming with the state `dp[idx][kLeft]`, representing the minimum waste for the suffix starting at `idx` with `kLeft` resized remaining.
1. Base Case: When we reach the end of the array `idx==n` the waste is `0`.
2. Transitions: At each index idx, we try every possible end-point `i` for the current segment:
    1. Keep track of the maxValue and cumulativeSum for the range  `[idx,i]`.
    2. Calculate cost: `Current Segment Waste + dp[i+1][kLeft-1]`.
3. Final Result : The answer is stored in `dp[0][k]`.

**Complexity**

- Time complexity: $$O(n^2.k)$$
We have `n X k` states in our DP table. For each state, we iterate up to `n`times to find the optimal split point.
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: $$O(n.k)$$
To store the 2D DP table of size `(n+1) X (k+1)`
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/minimum-total-space-wasted-with-k-resizing-operations/solutions/8089186/)_

```java
import java.util.*;

public class Solution1959_MinimumTotalSpaceWastedWithKResizingOperations_Approach1 {
    public int INF = Integer.MAX_VALUE;
	
	public int minSpaceWastedKResizing(int[] nums, int k) {
		int[][] dp = new int[nums.length+1][k+1];
        for(int i=0;i<nums.length;i++) Arrays.fill(dp[i],-1);
        
        for(int i=0;i<=k;i++)dp[nums.length][i]=0;

        for(int idx=nums.length-1;idx>=0;idx--){
            for(int kLeft=0;kLeft<=k;kLeft++){
            
                int maxValue = nums[idx];
                int cummulativeSum = 0;
                int minCost= Integer.MAX_VALUE;
                for(int i=idx;i<nums.length;i++){
                    
                    cummulativeSum+=nums[i];maxValue= Math.max(maxValue,nums[i]);
                    
                    //split at currIdx
                    int remainingArrayCost = INF;
                    if(kLeft-1>=0)
                        remainingArrayCost = dp[i+1][kLeft-1];
                    
                    int splitCost = remainingArrayCost==INF?INF:(i-idx+1)*maxValue - cummulativeSum + remainingArrayCost;
                    minCost = Math.min(minCost,splitCost);
                    
                    // consider the whole segment
                    if(i==nums.length-1){
                        minCost = Math.min(minCost,(i-idx+1)*maxValue - cummulativeSum);
                    }
                    
                }
                dp[idx][kLeft]=minCost;
            }
        }
        return dp[0][k];
    }
}
```

### 💡 Approach 2: ☕ Java solution — [`Solution1959_MinimumTotalSpaceWastedWithKResizingOperations_Approach2.java`](./Solution1959_MinimumTotalSpaceWastedWithKResizingOperations_Approach2.java)

```java
import java.util.*;

public class Solution1959_MinimumTotalSpaceWastedWithKResizingOperations_Approach2 {
    private static final int INF = 1_000_000_000;
    private int[][] memo;
    
    public int minSpaceWastedKResizing(int[] nums, int k) {
        int n = nums.length;
        memo = new int[n][k + 1];
        
        for (int[] row : memo) {
            Arrays.fill(row, -1);
        }
        
        return dp(0, k, nums);
    }
    
    private int dp(int i, int k, int[] nums) {
        int n = nums.length;
        
        if (i == n) return 0;
        if (k < 0) return INF;
        if (memo[i][k] != -1) return memo[i][k];
        
        int max = nums[i];
        int sum = 0;
        int minWaste = INF;
        
        for (int j = i; j < n; j++) {
            max = Math.max(max, nums[j]);
            sum += nums[j];
            int currentWaste = max * (j - i + 1) - sum;
            
            if (currentWaste >= minWaste) continue;
            
            int nextWaste = dp(j + 1, k - 1, nums);
            if (nextWaste < INF - currentWaste) { 
                minWaste = Math.min(minWaste, currentWaste + nextWaste);
            }
            
            if (minWaste == 0) break;
        }
        
        return memo[i][k] = minWaste;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1959_MinimumTotalSpaceWastedWithKResizingOperations_Approach1Test.java`](../../../../../../test/java/leetcode/dp/lc_1959_minimum_total_space_wasted_with_k_resizing_operations/java/Solution1959_MinimumTotalSpaceWastedWithKResizingOperations_Approach1Test.java)
- [`Solution1959_MinimumTotalSpaceWastedWithKResizingOperations_Approach2Test.java`](../../../../../../test/java/leetcode/dp/lc_1959_minimum_total_space_wasted_with_k_resizing_operations/java/Solution1959_MinimumTotalSpaceWastedWithKResizingOperations_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
