<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #891 — Sum of Subsequence Widths

### *Bit Manipulation & Math · Array, Math, Sorting*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#891** | 🔴 Hard | Array, Math, Sorting | [`Solution0891_SumOfSubsequenceWidths_Approach1.java`](./Solution0891_SumOfSubsequenceWidths_Approach1.java) · [`Solution0891_SumOfSubsequenceWidths_Approach2.java`](./Solution0891_SumOfSubsequenceWidths_Approach2.java) · [`Solution0891_SumOfSubsequenceWidths_Approach3.java`](./Solution0891_SumOfSubsequenceWidths_Approach3.java) | [Open Problem](https://leetcode.com/problems/sum-of-subsequence-widths/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

The **width** of a sequence is the difference between the maximum and minimum elements in the sequence.

Given an array of integers `nums`, return _the sum of the**widths** of all the non-empty **subsequences** of _`nums`. Since the answer may be very large, return it **modulo** `10^9 + 7`.

A **subsequence** is a sequence that can be derived from an array by deleting some or no elements without changing the order of the remaining elements. For example, `[3,6,2,7]` is a subsequence of the array `[0,3,1,6,2,2,7]`.

**Example 1:**
    
    
    **Input:** nums = [2,1,3]
    **Output:** 6
    Explanation: The subsequences are [1], [2], [3], [2,1], [2,3], [1,3], [2,1,3].
    The corresponding widths are 0, 0, 0, 1, 1, 2, 2.
    The sum of these widths is 6.
    

**Example 2:**
    
    
    **Input:** nums = [2]
    **Output:** 0
    

**Constraints:**

  * `1 <= nums.length <= 10^5`
  * `1 <= nums[i] <= 10^5`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution0891_SumOfSubsequenceWidths_Approach1.java`](./Solution0891_SumOfSubsequenceWidths_Approach1.java)

```java
import java.util.*;

public class Solution0891_SumOfSubsequenceWidths_Approach1 {
    public int sumSubseqWidths(int[] A) {
        int MOD = 1_000_000_007;
        int N = A.length;
        Arrays.sort(A);

        long[] pow2 = new long[N];
        pow2[0] = 1;
        for (int i = 1; i < N; ++i)
            pow2[i] = pow2[i-1] * 2 % MOD;

        long ans = 0;
        for (int i = 0; i < N; ++i)
            ans = (ans + (pow2[i] - pow2[N-1-i]) * A[i]) % MOD;

        return (int) ans;
    }
}
```

### 💡 Approach 2: Easy Approach and Easy to Understand (Beginner Friendly) 😊😊 — [`Solution0891_SumOfSubsequenceWidths_Approach2.java`](./Solution0891_SumOfSubsequenceWidths_Approach2.java)

#### 📝 Explanation

**💡 Intuition (What are we really calculating?)**

For any subsequence:

> Width = max element − min element

Instead of generating all subsequences (which is exponential), we flip the thinking:

👉 How much does each pair difference contribute overall?

---
**🧠 Key Observation**

After sorting:

We look at adjacent differences:

Now the question becomes:

👉 In how many subsequences does this difference contribute to width?

---
**🔥 Core Idea of Your Approach**

Instead of directly counting max/min for each element:

👉 You break the problem into interval contributions

Each gap (nums[i], nums[i+1]) contributes to many subsequences depending on:
* How many elements we pick on the left
* How many elements we pick on the right

---
**⚙️ What is cal[] doing?**

Your cal[i] represents:
👉 Number of subsequences formed using first i elements in a cumulative way

The recurrence:

This builds a prefix-weighted count of subsequences, avoiding recomputation.

So:
* cal[i] = total ways to form subsequences considering positions up to i
* It grows similarly to powers of 2 but in a cumulative structured form
---
**🧮 Contribution Calculation**

For each adjacent pair:

You compute:

👉 Meaning:
* cal[len-1-i] → ways to choose elements on the right
* cal[i] → ways to choose elements on the left

So:

---
**🧾 Final Formula**

For each gap:

So total answer:

---
**🚀 Why This Works**

Instead of:

❌ Choosing subsequences and calculating width

You do:

✅ Break width into sum of adjacent differences
✅ Multiply each difference by how many times it appears

This reduces complexity from:

---
**⏱️ Complexity**

* Sorting → O(n log n)
* Loop + DP → O(n)

👉 Final: O(n log n)

---

_Explanation source: [original post](https://leetcode.com/problems/sum-of-subsequence-widths/solutions/7735502/)_

```java
import java.util.*;

public class Solution0891_SumOfSubsequenceWidths_Approach2 {
    public int sumSubseqWidths(int[] nums) {
        int len = nums.length;
        int MOD = (int) Math.pow(10, 9) + 7;

        long[] cal = new long[len];
        long sum = 0;
        for(int i = 1;i < len;i++){
            cal[i] = (cal[i] + (sum+1)%MOD)%MOD;
            sum = (sum + cal[i])%MOD;
            cal[i] = (cal[i] + cal[i-1])%MOD;
        }

        Arrays.sort(nums);
        long ans = 0;
        long ttl = 0;
        for(int i = 0;i < len-1;i++){
            int diff = nums[i+1] - nums[i];
            ttl += cal[len-1-i];
            ttl -= cal[i];

            ans = (ans + (diff*ttl)%MOD)%MOD;
        }

        return (int)ans;
    }
}
```

### 💡 Approach 3: Solution in java  — [`Solution0891_SumOfSubsequenceWidths_Approach3.java`](./Solution0891_SumOfSubsequenceWidths_Approach3.java)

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

_Explanation source: [original post](https://leetcode.com/problems/sum-of-subsequence-widths/solutions/6559454/)_

```java
import java.util.*;

public class Solution0891_SumOfSubsequenceWidths_Approach3 {
    public int sumSubseqWidths(int[] nums) {
        int mod=1000000007;
        Arrays.sort(nums);
        int n=nums.length;
        int ans=0;
        long[] mul=new long[n];
        mul[0]=1;
        for(int i=1;i<n;i++){
            mul[i]=(2*mul[i-1])%mod;
        }
        for(int i=0;i<n;i++){
            ans=(int)(ans%mod+((mul[i]-mul[n-i-1])*nums[i])%mod)%mod;
        }
        return ans;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0891_SumOfSubsequenceWidths_Approach1Test.java`](../../../../../../test/java/leetcode/math_bits/lc_0891_sum_of_subsequence_widths/java/Solution0891_SumOfSubsequenceWidths_Approach1Test.java)
- [`Solution0891_SumOfSubsequenceWidths_Approach2Test.java`](../../../../../../test/java/leetcode/math_bits/lc_0891_sum_of_subsequence_widths/java/Solution0891_SumOfSubsequenceWidths_Approach2Test.java)
- [`Solution0891_SumOfSubsequenceWidths_Approach3Test.java`](../../../../../../test/java/leetcode/math_bits/lc_0891_sum_of_subsequence_widths/java/Solution0891_SumOfSubsequenceWidths_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
