<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #2809 — Minimum Time to Make Array Sum At Most x

### *Dynamic Programming · Array, Dynamic Programming, Sorting*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2809** | 🔴 Hard | Array, Dynamic Programming, Sorting | [`Solution2809_MinimumTimeToMakeArraySumAtMostX.java`](./Solution2809_MinimumTimeToMakeArraySumAtMostX.java) | [Open Problem](https://leetcode.com/problems/minimum-time-to-make-array-sum-at-most-x/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given two **0-indexed** integer arrays `nums1` and `nums2` of equal length. Every second, for all indices `0 <= i < nums1.length`, value of `nums1[i]` is incremented by `nums2[i]`. **After** this is done, you can do the following operation:

  * Choose an index `0 <= i < nums1.length` and make `nums1[i] = 0`.



You are also given an integer `x`.

Return _the**minimum** time in which you can make the sum of all elements of _`nums1` _to be**less than or equal** to _`x`, _or_`-1` _if this is not possible._

**Example 1:**
    
    
    **Input:** nums1 = [1,2,3], nums2 = [1,2,3], x = 4
    **Output:** 3
    **Explanation:** 
    For the 1st second, we apply the operation on i = 0. Therefore nums1 = [0,2+2,3+3] = [0,4,6]. 
    For the 2nd second, we apply the operation on i = 1. Therefore nums1 = [0+1,0,6+3] = [1,0,9]. 
    For the 3rd second, we apply the operation on i = 2. Therefore nums1 = [1+1,0+2,0] = [2,2,0]. 
    Now sum of nums1 = 4. It can be shown that these operations are optimal, so we return 3.
    
    

**Example 2:**
    
    
    **Input:** nums1 = [1,2,3], nums2 = [3,3,3], x = 4
    **Output:** -1
    **Explanation:** It can be shown that the sum of nums1 will always be greater than x, no matter which operations are performed.
    

**Constraints:**

  * `1 <= nums1.length <= 10^3`
  * `1 <= nums1[i] <= 10^3`
  * `0 <= nums2[i] <= 10^3`
  * `nums1.length == nums2.length`
  * `0 <= x <= 10^6`

---

## ☕ Java Solutions

### 💡 Approach 1: DP with pictures | Top Down — [`Solution2809_MinimumTimeToMakeArraySumAtMostX.java`](./Solution2809_MinimumTimeToMakeArraySumAtMostX.java)

#### 📝 Explanation

**Intuition**

1. It doesn't make sense to mark `ith` row `0` twice as second operation will cancel the power of first

Instead you could have only selected 2nd and change would be same

Therefore, at max total number of operation we could have is `n` (where `n` is total size of nums1). If we can't solve this problem in `n` operation, means return `-1`.

2. Imagine we have given below matrix

I ask you to select just 2 cols such that sum of these 2 cols is max, how would you do it? Few options would be :-

... so on

**Idea**: If i were to tell you that I have marked two such col in this matrix, now you just need to select the order?

You would mark like below to make sure, you capture/remove large sum?

equivalent to

NOT LIKE

means? you will choose i1 last as `2`>`1`. In other words, if we have to select `2` col and i would select that column last whose `b[i]` is largest.

Therefore, you would want to **sort these array on basis of b[i]** in ascending order. Considering if you were at ith index and want to pick current column, you would choose it as if this is the last column you were choosing in given time.

**Approach**

`solve(i, op)`: give me largest sum that we can scrap with `op` number of operation with `i` index.

`solve(i, op)`:
1. `solve(i-1, op)` // skip current index
                    OR
2. `solve(i-1, op-1) + a + b*op` //select ith row  at `op` operation

**NOTE**: `op` operation is done at `sec` time. In other words, i would perform 2nd operation at 2nd time.

_Explanation source: [original post](https://leetcode.com/problems/minimum-time-to-make-array-sum-at-most-x/solutions/6897976/)_

```java
import java.util.*;

public class Solution2809_MinimumTimeToMakeArraySumAtMostX {

    Integer[][] dp;

    public int minimumTime(List<Integer> nums1, List<Integer> nums2, int x) {
        
        int n = nums1.size();
        List<int[]> nums = new ArrayList<>();
        
        int sa = 0;
        int sb = 0;


        for(int i=0;i<n;i++) {
            nums.add(new int[]{nums1.get(i), nums2.get(i)});
            sa += nums1.get(i);
            sb += nums2.get(i);
        }

        if(sa<=x) return 0;

        Collections.sort(nums, (int[] a, int[] b) -> a[1]-b[1]);

        dp = new Integer[n][n+1];
        for(int sec=1;sec<=n;sec++) {
            if(sa + sec*sb - solve(nums, n-1, sec) <= x) return sec;
        }

        return -1;

    }

    private int solve(List<int[]> nums, int i, int j) {

        // till ith index, we have to remove j cols

        if(j==0) return 0;
        if(i==-1) return 0;

        if(dp[i][j]!=null) return dp[i][j];
        
        // don't remove jth col
        int ans = solve(nums, i-1, j);

        // remove current
        ans = Math.max(ans, solve(nums, i-1, j-1) + nums.get(i)[0] + nums.get(i)[1]*j);

        dp[i][j] = ans;
        return ans;
    }



}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2809_MinimumTimeToMakeArraySumAtMostXTest.java`](../../../../../../test/java/leetcode/dp/lc_2809_minimum_time_to_make_array_sum_at_most_x/java/Solution2809_MinimumTimeToMakeArraySumAtMostXTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
