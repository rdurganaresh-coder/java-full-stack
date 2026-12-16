<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #1911 — Maximum Alternating Subsequence Sum

### *Dynamic Programming · Array, Dynamic Programming*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1911** | 🟡 Medium | Array, Dynamic Programming | [`Solution1911_MaximumAlternatingSubsequenceSum.java`](./Solution1911_MaximumAlternatingSubsequenceSum.java) | [Open Problem](https://leetcode.com/problems/maximum-alternating-subsequence-sum/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

The **alternating sum** of a **0-indexed** array is defined as the **sum** of the elements at **even** indices **minus** the **sum** of the elements at **odd** indices.

  * For example, the alternating sum of `[4,2,5,3]` is `(4 + 5) - (2 + 3) = 4`.



Given an array `nums`, return _the**maximum alternating sum** of any subsequence of _`nums` _(after**reindexing** the elements of the subsequence)_.




A **subsequence** of an array is a new array generated from the original array by deleting some elements (possibly none) without changing the remaining elements' relative order. For example, `[2,7,4]` is a subsequence of `[4,_2_ ,3,_7_ ,2,1,_4_]` (the underlined elements), while `[2,4,2]` is not.

**Example 1:**
    
    
    **Input:** nums = [_4_ ,_2_ ,_5_ ,3]
    **Output:** 7
    **Explanation:** It is optimal to choose the subsequence [4,2,5] with alternating sum (4 + 5) - 2 = 7.
    

**Example 2:**
    
    
    **Input:** nums = [5,6,7,_8_]
    **Output:** 8
    **Explanation:** It is optimal to choose the subsequence [8] with alternating sum 8.
    

**Example 3:**
    
    
    **Input:** nums = [_6_ ,2,_1_ ,2,4,_5_]
    **Output:** 10
    **Explanation:** It is optimal to choose the subsequence [6,1,5] with alternating sum (6 + 5) - 1 = 10.
    

**Constraints:**

  * `1 <= nums.length <= 10^5`
  * `1 <= nums[i] <= 10^5`

---

## ☕ Java Solutions

### 💡 Approach 1: Detailed Soln from Recursion to memo to bottom up!! You Will love to see how we got bottom up — [`Solution1911_MaximumAlternatingSubsequenceSum.java`](./Solution1911_MaximumAlternatingSubsequenceSum.java)

#### 📝 Explanation

`
**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
When you are looking at any element nums[idx], you don't know yet whether including it will help you get the absolute highest score by the end of the array. However, you know you only have two choices:

Skip it: Keep your current sum exactly as it is and move to the next number.

Take it: Add or subtract the current number, change the rules for the next pick (from addition to subtraction, or vice versa), and move to the next number.

Because we want the absolute maximum possible sum, the best choice at the current index is simply the maximum of those two options.
**Approach**

So i just took a faith on recursion and decided to either take and not take and hit tle for that
**Complexity**

- Time complexity:O(2^n)

- Space complexity: O(n)

**Intuition**

My intuition was that the recursive sol failed it makes thousands of identical calls like solve(5, true). The function doesn't care how it arrived at index 5 with a true flag—whether it skipped all the previous numbers or took a specific combination, the path forward from that point is exactly the same.Instead of forcing the computer to recompute the entire remaining array from index 5 onwards every single time, we use a simple rule: "Compute once, remember forever."By saving the result of solve(idx, flag) the very first time we compute it, any future calls to that exact state can instantly look up the answer in $O(1)$ time.

**Approach**

<!-- Describe your approach to solving the problem. -->
To turn the recursive structure into an efficient memoized solution, we follow a systematic three-step approach:Step 1: Define the Cache State (The DP Table)We need a data structure to store our computed values. The parameters that uniquely identify a state in our recursion are idx and flag.idx ranges from 0 to n-1 ($n$ possible values).flag can be true or false ($2$ possible values).Therefore, we allocate a 2D array of size n x 2. We use a Long[][] wrapper object array initialized with null so we can easily tell if a state is unvisited. We map false to column 0 and true to column 1.Step 2: Check the Cache (Pruning the Tree)At the very beginning of the recursive function, before doing any math or making deeper recursive calls, we check our table:
If the state was null, we let the original recursive logic run to calculate the skip and take choices. Once we find the maximum of the two choices, we write that final result into our table right before returning it:
**Complexity**

- Time complexity:O(n)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O(n)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

**Intuition**

Now comes the bottom up .First of all I couldnt think of my own i did get help from codestoryfromMIK .
Here our approach is what we think we make an odd subsequence so to make it we either can add an elemnet to even sequence or carry on an odd sequence .We will have to choose the max of our 2 options .

Similarly for even subsequence we can either carry on with last even subsequence or subtract the current nums[idx] from last add sequence .

**Approach**

We run our soln from 0 to n-1 but we can see dp[i-1] goes negative so we decide to run from 1 to n  and make dp of size n+1 thus =>
dp[n+1][2] where we return dp[n][0/1]
now Coming this far now i can see if u think hard you can do this in O(1)space too!!! Just try it
**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
O(n)
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
O(n)

_Explanation source: [original post](https://leetcode.com/problems/maximum-alternating-subsequence-sum/solutions/8409143/)_

```java
import java.util.*;

public class Solution1911_MaximumAlternatingSubsequenceSum {
    public static int solve(int idx,int[] nums,int n,boolean flag){
        if(idx>n-1)return 0;
            int skip=solve(idx+1,nums,n,flag);
            int val=nums[idx];
            if(flag!=true){
                val=-val;
            }
            int take= solve(idx+1,nums,n,!flag)+val;
            return Math.max(take,skip);
    }
    public long maxAlternatingSum(int[] nums) {
        return solve(0,nums,nums.length,true);
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1911_MaximumAlternatingSubsequenceSumTest.java`](../../../../../../test/java/leetcode/dp/lc_1911_maximum_alternating_subsequence_sum/java/Solution1911_MaximumAlternatingSubsequenceSumTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
