<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #813 — Largest Sum of Averages

### *Dynamic Programming · Array, Dynamic Programming, Prefix Sum*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#813** | 🟡 Medium | Array, Dynamic Programming, Prefix Sum | [`Solution0813_LargestSumOfAverages_Approach1.java`](./Solution0813_LargestSumOfAverages_Approach1.java) · [`Solution0813_LargestSumOfAverages_Approach2.java`](./Solution0813_LargestSumOfAverages_Approach2.java) · [`Solution0813_LargestSumOfAverages_Approach3.java`](./Solution0813_LargestSumOfAverages_Approach3.java) | [Open Problem](https://leetcode.com/problems/largest-sum-of-averages/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an integer array `nums` and an integer `k`. You can partition the array into **at most** `k` non-empty adjacent subarrays. The **score** of a partition is the sum of the averages of each subarray.

Note that the partition must use every integer in `nums`, and that the score is not necessarily an integer.

Return _the maximum**score** you can achieve of all the possible partitions_. Answers within `10^-6` of the actual answer will be accepted.

**Example 1:**
    
    
    **Input:** nums = [9,1,2,3,9], k = 3
    **Output:** 20.00000
    **Explanation:** 
    The best choice is to partition nums into [9], [1, 2, 3], [9]. The answer is 9 + (1 + 2 + 3) / 3 + 9 = 20.
    We could have also partitioned nums into [9, 1], [2], [3, 9], for example.
    That partition would lead to a score of 5 + 2 + 6 = 13, which is worse.
    

**Example 2:**
    
    
    **Input:** nums = [1,2,3,4,5,6,7], k = 4
    **Output:** 20.50000
    

**Constraints:**

  * `1 <= nums.length <= 100`
  * `1 <= nums[i] <= 10^4`
  * `1 <= k <= nums.length`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution0813_LargestSumOfAverages_Approach1.java`](./Solution0813_LargestSumOfAverages_Approach1.java)

```java
import java.util.*;

public class Solution0813_LargestSumOfAverages_Approach1 {
    public double largestSumOfAverages(int[] A, int K) {
        int N = A.length;
        double[] P = new double[N+1];
        for (int i = 0; i < N; ++i)
            P[i+1] = P[i] + A[i];

        double[] dp = new double[N];
        for (int i = 0; i < N; ++i)
            dp[i] = (P[N] - P[i]) / (N - i);

        for (int k = 0; k < K-1; ++k)
            for (int i = 0; i < N; ++i)
                for (int j = i+1; j < N; ++j)
                    dp[i] = Math.max(dp[i], (P[j]-P[i]) / (j-i) + dp[j]);

        return dp[0];
    }
}
```

### 💡 Approach 2: EASIEST SOLUTION FOR THIS PROBLEM!!!(SIMPLE MEMOIZATION) — [`Solution0813_LargestSumOfAverages_Approach2.java`](./Solution0813_LargestSumOfAverages_Approach2.java)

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

_Explanation source: [original post](https://leetcode.com/problems/largest-sum-of-averages/solutions/8351574/)_

```java
import java.util.*;

public class Solution0813_LargestSumOfAverages_Approach2 {
    public double largestSumOfAverages(int[] nums, int k) {
        int n = nums.length;
        double dp[][]=new double[n][k+1];
        for(int i=0;i<n;i++)
        {
            Arrays.fill(dp[i],-1);
        }
        return recur(nums,0,k,dp);
    }
    static double recur(int nums[],int idx,int k,double dp[][])
    {
        int n = nums.length;
        if(idx==n)return 0;
        if(dp[idx][k]!=-1)return dp[idx][k];
        if(k==1)
        {
            double sum=0;
            for(int i=idx;i<n;i++)
            {
                sum+=nums[i];
            }
            return dp[idx][k]=sum/(n-idx);
        }
        double ans = 0.0;
        double sum = 0.0;
            for(int j=idx;j<=n-k;j++)
            {
                sum+=nums[j];
                double avg = sum/(j-idx+1);
                ans = Math.max(ans,avg+recur(nums,j+1,k-1,dp));
            }
        return dp[idx][k]=ans;
    }
}
```

### 💡 Approach 3: Easy solution using Recursion all possible ways with memoization (DP) || JAVA  — [`Solution0813_LargestSumOfAverages_Approach3.java`](./Solution0813_LargestSumOfAverages_Approach3.java)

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

_Explanation source: [original post](https://leetcode.com/problems/largest-sum-of-averages/solutions/7130211/)_

```java
import java.util.*;

public class Solution0813_LargestSumOfAverages_Approach3 {
    double[][] memo;
    double[] prefix;
    int n;

    public double largestSumOfAverages(int[] nums, int k) {
        n = nums.length;
        memo = new double[n][k + 1];
        for (int i = 0; i < n; i++) {
            Arrays.fill(memo[i], -1.0);
        }

        // 0-based prefix
        prefix = new double[n];
        prefix[0] = nums[0];
        for (int i = 1; i < n; i++) {
            prefix[i] = prefix[i - 1] + nums[i];
        }

        return dfs(0, k, nums);
    }

    private double dfs(int i, int k, int[] nums) {
        if (memo[i][k] >= 0) return memo[i][k];
        if (k == 1) { // only one group left: take avg of rest
            double sum = prefix[n - 1] - (i > 0 ? prefix[i - 1] : 0);
            return sum / (n - i);
        }

        double ans = 0;
        for (int j = i; j < n; j++) {
            double sum = prefix[j] - (i > 0 ? prefix[i - 1] : 0);
            double avg = sum / (j - i + 1);

            if (j + 1 < n) { // leave space for remaining groups
                ans = Math.max(ans, avg + dfs(j + 1, k - 1, nums));
            }
        }

        return memo[i][k] = ans;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0813_LargestSumOfAverages_Approach1Test.java`](../../../../../../test/java/leetcode/dp/lc_0813_largest_sum_of_averages/java/Solution0813_LargestSumOfAverages_Approach1Test.java)
- [`Solution0813_LargestSumOfAverages_Approach2Test.java`](../../../../../../test/java/leetcode/dp/lc_0813_largest_sum_of_averages/java/Solution0813_LargestSumOfAverages_Approach2Test.java)
- [`Solution0813_LargestSumOfAverages_Approach3Test.java`](../../../../../../test/java/leetcode/dp/lc_0813_largest_sum_of_averages/java/Solution0813_LargestSumOfAverages_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
