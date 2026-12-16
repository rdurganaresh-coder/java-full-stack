<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #1755 — Closest Subsequence Sum

### *Dynamic Programming · Array, Two Pointers, Dynamic Programming, Bit Manipulation, Meet in the Middle, Sorting, Bitmask*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1755** | 🔴 Hard | Array, Two Pointers, Dynamic Programming, Bit Manipulation, Meet in the Middle, Sorting, Bitmask | [`Solution1755_ClosestSubsequenceSum.java`](./Solution1755_ClosestSubsequenceSum.java) | [Open Problem](https://leetcode.com/problems/closest-subsequence-sum/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an integer array `nums` and an integer `goal`.

You want to choose a subsequence of `nums` such that the sum of its elements is the closest possible to `goal`. That is, if the sum of the subsequence's elements is `sum`, then you want to **minimize the absolute difference** `abs(sum - goal)`.

Return _the**minimum** possible value of_ `abs(sum - goal)`.

Note that a subsequence of an array is an array formed by removing some elements **(possibly all or none)** of the original array.

**Example 1:**
    
    
    **Input:** nums = [5,-7,3,5], goal = 6
    **Output:** 0
    **Explanation:** Choose the whole array as a subsequence, with a sum of 6.
    This is equal to the goal, so the absolute difference is 0.
    

**Example 2:**
    
    
    **Input:** nums = [7,-9,15,-2], goal = -5
    **Output:** 1
    **Explanation:** Choose the subsequence [7,-9,-2], with a sum of -4.
    The absolute difference is abs(-4 - (-5)) = abs(1) = 1, which is the minimum.
    

**Example 3:**
    
    
    **Input:** nums = [1,2,3], goal = -7
    **Output:** 7
    

**Constraints:**

  * `1 <= nums.length <= 40`
  * `-10^7 <= nums[i] <= 10^7`
  * `-10^9 <= goal <= 10^9`

---

## ☕ Java Solutions

### 💡 Approach 1: Meet-in-the-Middle Solution | Subsequence Sum Closest to Goal — [`Solution1755_ClosestSubsequenceSum.java`](./Solution1755_ClosestSubsequenceSum.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity: O(N∗2^(N/2))

<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O(2^(n/2))
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/closest-subsequence-sum/solutions/7520687/)_

```java
import java.util.*;

public class Solution1755_ClosestSubsequenceSum {
    public int minAbsDifference(int[] nums, int goal) {
        int n = nums.length;
        int[] a = Arrays.copyOfRange(nums,0,n/2);
        int[] b = Arrays.copyOfRange(nums,n/2,n);

        List<Integer> s1 = new ArrayList<>();
        List<Integer> s2 = new ArrayList<>();
        subset(a,s1,0,0);
        subset(b,s2,0,0);

        Collections.sort(s2);
        int ans = Integer.MAX_VALUE;
        for(int el : s1){
            int target = goal - el;

            int idx = lowerbound(target,s2);
            if(idx < s2.size()){
                ans = Math.min(ans,Math.abs(target-s2.get(idx)));
            }
            if(idx > 0){
                ans = Math.min(ans,Math.abs(target-s2.get(idx-1)));
            }
            if(ans == 0){
                return 0;
            }
        }
        return ans;
    }
    public int lowerbound(int el , List<Integer> ll){
        int st = 0;
        int end = ll.size()-1;
        int res = ll.size();
        while(st <= end){
            int mid = st+(end-st)/2;
            if(ll.get(mid) >= el){
                res = mid;
                end = mid-1;
            }
            else{
                st = mid+1;
            }
        }
        return res;
    }
    public void subset(int[] arr, List<Integer> ll, int idx, int sum){
        if(idx >= arr.length){
            ll.add(sum);
            return;
        }
        subset(arr,ll,idx+1,sum);
        subset(arr,ll,idx+1,sum+arr[idx]);
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1755_ClosestSubsequenceSumTest.java`](../../../../../../test/java/leetcode/dp/lc_1755_closest_subsequence_sum/java/Solution1755_ClosestSubsequenceSumTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
