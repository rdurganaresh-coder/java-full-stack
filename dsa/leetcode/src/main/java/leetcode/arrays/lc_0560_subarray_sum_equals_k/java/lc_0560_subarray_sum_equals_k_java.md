<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #560 — Subarray Sum Equals K

### *Arrays, Hashing & Greedy · Array, Hash Table, Prefix Sum*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#560** | 🟡 Medium | Array, Hash Table, Prefix Sum | [`Solution0560_SubarraySumEqualsK_Approach1.java`](./Solution0560_SubarraySumEqualsK_Approach1.java) · [`Solution0560_SubarraySumEqualsK_Approach2.java`](./Solution0560_SubarraySumEqualsK_Approach2.java) · [`Solution0560_SubarraySumEqualsK_Approach3.java`](./Solution0560_SubarraySumEqualsK_Approach3.java) | [Open Problem](https://leetcode.com/problems/subarray-sum-equals-k/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given an array of integers `nums` and an integer `k`, return _the total number of subarrays whose sum equals to_ `k`.

A subarray is a contiguous **non-empty** sequence of elements within an array.

**Example 1:**
    
    
    **Input:** nums = [1,1,1], k = 2
    **Output:** 2
    

**Example 2:**
    
    
    **Input:** nums = [1,2,3], k = 3
    **Output:** 2
    

**Constraints:**

  * `1 <= nums.length <= 2 * 10^4`
  * `-1000 <= nums[i] <= 1000`
  * `-10^7 <= k <= 10^7`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution0560_SubarraySumEqualsK_Approach1.java`](./Solution0560_SubarraySumEqualsK_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Intuition**

total - k is a key point.

**Solution Video**

**I explain the topic while drawing, so I believe the video is very easy to follow.**

**⭐️⭐️ Don't forget to subscribe to my channel! ⭐️⭐️**

Thank you for your support!

---

**Approach**

A subarray is a contiguous non-empty sequence of elements within an array.

If we can find one of subarrays from beginning, that is an easy case. For example,

In this case, we find 1 at index `0`.

But how about this?

That is wrong answer. We have a subarray with a sum of `7`(= `[2,5]`).

**We need to find two types of subarrays: one that starts at index 0 and another that starts somewhere in the middle of the array.**

Since we can’t change the positions of the numbers in the subarray, let’s go through all the subarrays we can form by iterating from index `0`.

Let's foucs on `[1,1,2,5]`.

The reason `[2,5]` is the answer is because `2 + 5 = 7`. So, to create the target k (=`7`) from the current total (=`9`), we need to subtract `2`. In other words, the number of subarrays with a total equal to `total - k` corresponds to the number of subarrays that sum up to k (=`7`).

For example,

Look at all subarray above. We have `[1,1]` which is total `2`. That's why if we subtract `[1,1]` from `[1,1,2,5]`, we can create `[2,5]`. That means number of total `2` subarray should be answer in this case.

To understand the algorithm deeply, let's change the array like this.

In this case, all subarrays should be

When we create `[1,1,-1,1,2,5]`, we have two subarrays with total `2`(`total - k`), so if we subtract `[1,1]` and `[1,1,-1,1]` from `[1,1,-1,1,2,5]`, we can create subarrays with total `7`.

**In this case, the number of subarrays with a total of 7 should match the number of subarrays with a total of 2.**

This algorithm needs to have total of subarray and frequency of the total. We will use `HashMap`. **Key is total and value is frequency.**

One important is that we initialize the `HashMap` with `{0:1}`. Look at the first example.

In this case, HashMap works like this.

Every time we calculate `total - k` and search for the `HashMap`. When current subarray is `[1,1]`, that is one of target subarray. In this case,

If we don't have {0:1} in `HashMap`, we can't add `1` to return value. Or we need to deal with the situation(extra code).

---

---

**Complexity**

- Time complexity: $$O(n)$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: $$O(n)$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

---

Thank you for reading my post.

**⭐️ Subscribe URL**

**⭐️ Related Video**

**209 Minimum Size Subarray Sum**

_Explanation source: [original post](https://leetcode.com/problems/subarray-sum-equals-k/solutions/6156695/)_

```java
import java.util.*;

public class Solution0560_SubarraySumEqualsK_Approach1 {
    public int subarraySum(int[] nums, int k) {
        int count = 0;
        for (int start = 0; start < nums.length; start++) {
            for (int end = start + 1; end <= nums.length; end++) {
                int sum = 0;
                for (int i = start; i < end; i++)
                    sum += nums[i];
                if (sum == k)
                    count++;
            }
        }
        return count;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution0560_SubarraySumEqualsK_Approach2.java`](./Solution0560_SubarraySumEqualsK_Approach2.java)

```java
import java.util.*;

public class Solution0560_SubarraySumEqualsK_Approach2 {
    public int subarraySum(int[] nums, int k) {
        int count = 0;
        int[] sum = new int[nums.length + 1];
        sum[0] = 0;
        for (int i = 1; i <= nums.length; i++)
            sum[i] = sum[i - 1] + nums[i - 1];
        for (int start = 0; start < nums.length; start++) {
            for (int end = start + 1; end <= nums.length; end++) {
                if (sum[end] - sum[start] == k)
                    count++;
            }
        }
        return count;
    }
}
```

### 💡 Approach 3: Official Editorial #3 — [`Solution0560_SubarraySumEqualsK_Approach3.java`](./Solution0560_SubarraySumEqualsK_Approach3.java)

```java
import java.util.*;

public class Solution0560_SubarraySumEqualsK_Approach3 {
    public int subarraySum(int[] nums, int k) {
        int count = 0;
        for (int start = 0; start < nums.length; start++) {
            int sum=0;
            for (int end = start; end < nums.length; end++) {
                sum+=nums[end];
                if (sum == k)
                    count++;
            }
        }
        return count;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0560_SubarraySumEqualsK_Approach1Test.java`](../../../../../../test/java/leetcode/arrays/lc_0560_subarray_sum_equals_k/java/Solution0560_SubarraySumEqualsK_Approach1Test.java)
- [`Solution0560_SubarraySumEqualsK_Approach2Test.java`](../../../../../../test/java/leetcode/arrays/lc_0560_subarray_sum_equals_k/java/Solution0560_SubarraySumEqualsK_Approach2Test.java)
- [`Solution0560_SubarraySumEqualsK_Approach3Test.java`](../../../../../../test/java/leetcode/arrays/lc_0560_subarray_sum_equals_k/java/Solution0560_SubarraySumEqualsK_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
