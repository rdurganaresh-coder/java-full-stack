<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #2918 — Minimum Equal Sum of Two Arrays After Replacing Zeros

### *Arrays, Hashing & Greedy · Array, Greedy*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2918** | 🟡 Medium | Array, Greedy | [`Solution2918_MinimumEqualSumOfTwoArraysAfterReplacingZeros_Approach1.java`](./Solution2918_MinimumEqualSumOfTwoArraysAfterReplacingZeros_Approach1.java) · [`Solution2918_MinimumEqualSumOfTwoArraysAfterReplacingZeros_Approach2.java`](./Solution2918_MinimumEqualSumOfTwoArraysAfterReplacingZeros_Approach2.java) · [`Solution2918_MinimumEqualSumOfTwoArraysAfterReplacingZeros_Approach3.java`](./Solution2918_MinimumEqualSumOfTwoArraysAfterReplacingZeros_Approach3.java) | [Open Problem](https://leetcode.com/problems/minimum-equal-sum-of-two-arrays-after-replacing-zeros/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given two arrays `nums1` and `nums2` consisting of positive integers.

You have to replace **all** the `0`'s in both arrays with **strictly** positive integers such that the sum of elements of both arrays becomes **equal**.

Return _the**minimum** equal sum you can obtain, or _`-1` _if it is impossible_.

**Example 1:**
    
    
    **Input:** nums1 = [3,2,0,1,0], nums2 = [6,5,0]
    **Output:** 12
    **Explanation:** We can replace 0's in the following way:
    - Replace the two 0's in nums1 with the values 2 and 4. The resulting array is nums1 = [3,2,2,1,4].
    - Replace the 0 in nums2 with the value 1. The resulting array is nums2 = [6,5,1].
    Both arrays have an equal sum of 12. It can be shown that it is the minimum sum we can obtain.
    

**Example 2:**
    
    
    **Input:** nums1 = [2,0,2,0], nums2 = [1,4]
    **Output:** -1
    **Explanation:** It is impossible to make the sum of both arrays equal.
    

**Constraints:**

  * `1 <= nums1.length, nums2.length <= 10^5`
  * `0 <= nums1[i], nums2[i] <= 10^6`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution2918_MinimumEqualSumOfTwoArraysAfterReplacingZeros_Approach1.java`](./Solution2918_MinimumEqualSumOfTwoArraysAfterReplacingZeros_Approach1.java)

```java
import java.util.*;

public class Solution2918_MinimumEqualSumOfTwoArraysAfterReplacingZeros_Approach1 {

    public long minSum(int[] nums1, int[] nums2) {
        long sum1 = 0, sum2 = 0;
        long zero1 = 0, zero2 = 0;

        for (int i : nums1) {
            sum1 += i;
            if (i == 0) {
                sum1++;
                zero1++;
            }
        }

        for (int i : nums2) {
            sum2 += i;
            if (i == 0) {
                sum2++;
                zero2++;
            }
        }

        if ((zero1 == 0 && sum2 > sum1) || (zero2 == 0 && sum1 > sum2)) {
            return -1;
        }

        return Math.max(sum1, sum2);
    }
}
```

### 💡 Approach 2: 100% beat||Greedy || O(n) || Check minSUM, can be produced by considering 0's as 1's from both array — [`Solution2918_MinimumEqualSumOfTwoArraysAfterReplacingZeros_Approach2.java`](./Solution2918_MinimumEqualSumOfTwoArraysAfterReplacingZeros_Approach2.java)

#### 📝 Explanation

**🧠 Intuition & Approach**

We need to replace zeros in two arrays so their sums match with the **smallest possible common sum**.

**Key idea (Greedy):**

* Each `0` must become at least `1`, because we have to make minimum possible sum, if we had to make max possible sum then we could have taken <= Infinity .
* If array A has `zA` zeros and current sum `sA`, then the *minimum* sum A can reach is `sA + zA`.
* Similarly for B: `minB = sB + zB`.

`To make both equal, the target sum must be at least `max(minA, minB)`.
If one array already exceeds that and can't be lowered, it's impossible.`

---

**🔍 Step-by-Step Explanation**

* **Count zeros** in each array (`nums1Zeroes`, `nums2Zeroes`).
* **Compute current sums** (`sum1`, `sum2`).

* If every zero becomes `1`, these are the **minimum** achievable sums.

* **Case 1:** No zeros at all.

  * Sums must already match; otherwise return `-1`.

* **Case 2:** Only one array can increase.

  * The other’s sum is fixed.
  * Check if its `minX` can reach that fixed sum.

* **Case 3:** Both can increase.

  * The answer is `max(min1, min2)`.

---

**📊 Visual Example**

* `min1 = 8`, `min2 = 12`
* Both have zeros → answer = `max(8, 12) = 12`.

Replace zeros greedily:

* nums1 zeros → {1,1} initially gives 8, but we need 12 → we must add extra 4 spread freely → final sum12
* nums2 zero → {1} gives 12 exactly.

---

**⏱ Time & Space Complexity**

* **Time:** O(n + m) — single pass over both arrays.
* **Space:** O(1) — only counters and sums.

**Greedy ✔** | **O(n)** | **Minimal extra space**

**Upvote before refering to solution, if you understand.**

_Explanation source: [original post](https://leetcode.com/problems/minimum-equal-sum-of-two-arrays-after-replacing-zeros/solutions/6729192/)_

```java
import java.util.*;

public class Solution2918_MinimumEqualSumOfTwoArraysAfterReplacingZeros_Approach2 {
    public long minSum(int[] nums1, int[] nums2) {
        long nums1Zeroes = 0, nums2Zeroes = 0,sum1 = 0, sum2 = 0;
        for(int i : nums1){
            if(i == 0) nums1Zeroes++;
            sum1 += i;
        }

        for(int i : nums2){
            if(i == 0) nums2Zeroes++;
            sum2 += i;
        }

        long min1 = sum1 + nums1Zeroes;
        long min2 = sum2 + nums2Zeroes;

        if(nums1Zeroes == 0 && nums2Zeroes == 0){
            return sum1 == sum2 ? sum1 : -1;
        }else if(nums1Zeroes == 0){
            return sum2 + nums2Zeroes <=sum1 ?sum1 : -1;
        }else if (nums2Zeroes == 0){
            return sum1 + nums1Zeroes <= sum2 ? sum2 : -1;
        }
        return Math.max(min1, min2);
    }
}
```

### 💡 Approach 3: Max of Both Sum |✅With Images |🚶‍♂️Example Walkthrough [C++/Python/Java] — [`Solution2918_MinimumEqualSumOfTwoArraysAfterReplacingZeros_Approach3.java`](./Solution2918_MinimumEqualSumOfTwoArraysAfterReplacingZeros_Approach3.java)

#### 📝 Explanation

**🤔 Understanding the Problem**

- We're given two arrays `nums1` and `nums2` and we need replace all the zeroes in the two arrays inorder to make the sum of the two arrays equal and the minimum possible.
- **For example :** for `nums1 = [3,2,0,1,0]`, `nums2 = [6,5,0]`
- `nums1` has 2 zeroes and current sum `6`
- `nums2` has 1 zero and current sum `11`
- So we can make these two equal by replacing the numbers in `nums1` by `2 & 4` which makes the sum now `12`.
- We replace the 0 in `nums2` by `1` and now this has sum `12` as well.
---
**🚀 Approach**

- Count the number of `0's` in both arrays
    - `z1` **:** Number of 0's in `nums1`
    - `z2` **:** Number of 0's in `nums2`
- Find the sum of both the arrays
    - `s1` **:** Sum of `nums1` + Number of 0's in `nums1`
    - `s2` **:** Sum of `nums2` + Number of 0's in `nums2`
- If the sum of `nums2` is more than `nums1` and there are no zeroes present in `nums1` then we `return -1` because as **there are no 0's** in `nums1` and it is smaller, we can not increase its value. (value can only be increased by replacing 0's).
- We do the same check for sum of `nums2` being less than `nums1` and zeroes count of `nums2`.
- If there are 0's present in the **lesser sum** then we simply return the max of the 2 sum's as it will be the minimum possible.
---
**🚶‍♂️Example Walkthrough**

- For `nums1 = [1, 5, 7, 0, 3]` and `nums2 = [1, 2, 9, 0, 0]`
    - `z1 = 1`
    - `z2 = 2`
    - `s1 = nums1 sum + z1 => 17`
    - `s2 = nums2 sum + z2 => 14`
- As `(s1 > s2)`, is `z2 > 0`?
- Yes, so we just print the **maximum** of `17` and `14` that is `17`.
---
**💻 Implementation**

_Explanation source: [original post](https://leetcode.com/problems/minimum-equal-sum-of-two-arrays-after-replacing-zeros/solutions/6729838/)_

```java
import java.util.*;

public class Solution2918_MinimumEqualSumOfTwoArraysAfterReplacingZeros_Approach3 {
    public long minSum(int[] nums1, int[] nums2) {
        long z1 = 0, z2 = 0;
        for (int x : nums1) if (x == 0) z1++;
        for (int x : nums2) if (x == 0) z2++;
        long s1 = z1, s2 = z2;
        for (int x : nums1) s1 += x;
        for (int x : nums2) s2 += x;
        if ((s1 < s2 && z1 == 0) || (s2 < s1 && z2 == 0)) return -1;
        return Math.max(s1, s2);
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2918_MinimumEqualSumOfTwoArraysAfterReplacingZeros_Approach1Test.java`](../../../../../../test/java/leetcode/arrays/lc_2918_minimum_equal_sum_of_two_arrays_after_replacing_zeros/java/Solution2918_MinimumEqualSumOfTwoArraysAfterReplacingZeros_Approach1Test.java)
- [`Solution2918_MinimumEqualSumOfTwoArraysAfterReplacingZeros_Approach2Test.java`](../../../../../../test/java/leetcode/arrays/lc_2918_minimum_equal_sum_of_two_arrays_after_replacing_zeros/java/Solution2918_MinimumEqualSumOfTwoArraysAfterReplacingZeros_Approach2Test.java)
- [`Solution2918_MinimumEqualSumOfTwoArraysAfterReplacingZeros_Approach3Test.java`](../../../../../../test/java/leetcode/arrays/lc_2918_minimum_equal_sum_of_two_arrays_after_replacing_zeros/java/Solution2918_MinimumEqualSumOfTwoArraysAfterReplacingZeros_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
