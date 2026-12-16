<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #2348 — Number of Zero-Filled Subarrays

### *Bit Manipulation & Math · Array, Math*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2348** | 🟡 Medium | Array, Math | [`Solution2348_NumberOfZeroFilledSubarrays_Approach1.java`](./Solution2348_NumberOfZeroFilledSubarrays_Approach1.java) · [`Solution2348_NumberOfZeroFilledSubarrays_Approach2.java`](./Solution2348_NumberOfZeroFilledSubarrays_Approach2.java) · [`Solution2348_NumberOfZeroFilledSubarrays_Approach3.java`](./Solution2348_NumberOfZeroFilledSubarrays_Approach3.java) | [Open Problem](https://leetcode.com/problems/number-of-zero-filled-subarrays/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given an integer array `nums`, return _the number of**subarrays** filled with _`0`.

A **subarray** is a contiguous non-empty sequence of elements within an array.

**Example 1:**
    
    
    **Input:** nums = [1,3,0,0,2,0,0,4]
    **Output:** 6
    **Explanation:** 
    There are 4 occurrences of [0] as a subarray.
    There are 2 occurrences of [0,0] as a subarray.
    There is no occurrence of a subarray with a size more than 2 filled with 0. Therefore, we return 6.

**Example 2:**
    
    
    **Input:** nums = [0,0,0,2,0,0]
    **Output:** 9
    **Explanation:** There are 5 occurrences of [0] as a subarray.
    There are 3 occurrences of [0,0] as a subarray.
    There is 1 occurrence of [0,0,0] as a subarray.
    There is no occurrence of a subarray with a size more than 3 filled with 0. Therefore, we return 9.
    

**Example 3:**
    
    
    **Input:** nums = [2,10,2019]
    **Output:** 0
    **Explanation:** There is no subarray filled with 0. Therefore, we return 0.
    

**Constraints:**

  * `1 <= nums.length <= 10^5`
  * `-10^9 <= nums[i] <= 10^9`

---

## ☕ Java Solutions

### 💡 Approach 1: Zero-Filled Subarrays | 100 % Beat | Most Efficient | Java | C++ | C | C# | Python3 | Go | JS | TS — [`Solution2348_NumberOfZeroFilledSubarrays_Approach1.java`](./Solution2348_NumberOfZeroFilledSubarrays_Approach1.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
- At first glance, the problem asks us to count all subarrays filled only with zeros. A brute force approach would be to generate all subarrays and check them one by one, but that would be too slow.
- Instead, we can notice a pattern: if we know how many consecutive zeros we have so far, then we can directly calculate how many new zero-filled subarrays end at the current position.
**Approach**

<!-- Describe your approach to solving the problem. -->
We traverse the array once while maintaining a counter (streak) for consecutive zeros.
1. If the current element is 0, we extend the streak by +1.
- Every new zero extends all previous zero-subarrays and also forms a new single-element subarray.
- So we add streak to our answer.

2. If the current element is non-zero, we reset streak = 0 because a zero-filled subarray cannot continue past it.

By accumulating in this way, we efficiently count all zero-filled subarrays in a single pass.
**Complexity**

- Time complexity: O (N)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O (1)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/number-of-zero-filled-subarrays/solutions/7097069/)_

```java
import java.util.*;

public class Solution2348_NumberOfZeroFilledSubarrays_Approach1 {
    public long zeroFilledSubarray(int[] nums) {
        long cnt = 0, streak = 0;
        for (int num : nums) {
            streak = (num == 0) ? streak + 1 : 0;
            cnt += streak;
        }
        return cnt;
    }
}
```

### 💡 Approach 2: From 34% to 99% || Images and Hints ||  Java, C++ 🚀 — [`Solution2348_NumberOfZeroFilledSubarrays_Approach2.java`](./Solution2348_NumberOfZeroFilledSubarrays_Approach2.java)

#### 📝 Explanation

**Intuition**

First properly understand the question.
It says that **we need to count the subarrays filled with 0's.**
Questions in your head can be:
- Can we consider other numbers in the array?
 No. We cannot. The description clearly says: **return the number of subarrays filled with 0.** And the subarray is **a contiguous non-empty sequence of elements**.

So, we can clearly see that our subarray will only contain **0**'s and they need to be contiguous.

Now let's think of an example. Let's say we are given:

Our answer will be 1. As we have count of 0 = 1.
If for example:

Our answer will be 3.
**How?**

If the example was:

So, far we have shown only the zeroes. Now suppose for a real example.
For Example 2:

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

Keep a variable named `contCount` that stores the continuous count of 0s. Initially it will be 0. When we encounter an element 0, we increment it.
When we encounter an element other than 0, we reset variable contCount to 0. But before that we need to calculate the subarrays found from it.
We can see a pattern from above examples.
For two continuous zeroes:
The contCount will be 3.
So, the subarrays will be `3 + 2 + 1 = 3 * (3+1)/2 = 6`.
Remember the Gauss formula you learned in Math class?
$$
n* \frac{(n+1)}{2}
$$
So, this way we can calculate the subarrays.

**But there's a modification that can improve this efficiency. Discussed below.**
<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity: O(N)
Iterating only once
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O(1)
No new array, vector, map, list declaration! Only constant 2 variables.
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

**34% Efficiency**

**99% Efficiency**

Instead of determining the subarrays like that, couldn't we just update the subarrays whenever contCount is updated?
When we encounter a 0, contCount will be 1.
So, we found a new subarray. So, add it to the subarrays count.
Then another contiguous 0 will make the contCount = 2. So, now we will add 2 to the subarrays count. Our previous code was doing the same thing. But the multiplication and division operator takes more time than the addition operation. That's why the underneath solution will be more efficient.

_Explanation source: [original post](https://leetcode.com/problems/number-of-zero-filled-subarrays/solutions/3322969/)_

```java
import java.util.*;

public class Solution2348_NumberOfZeroFilledSubarrays_Approach2 {
    /**
     * Time Complexity: O(n) where n is the length of the nums array
     * - We iterate through the array once, performing constant time operations at each step
     * 
     * Space Complexity: O(1)
     * - We only use a constant amount of extra space (two variables) regardless of input size
     * - No additional data structures that scale with input
     */
    public long zeroFilledSubarray(int[] nums) {
        long contCount = 0;    // Count of continuous zeros in current sequence
        long subarrays = 0;    // Total count of zero-filled subarrays
        
        for(int i = 0; i < nums.length; i++) {
            if(nums[i] == 0) {
                contCount++;   // Increment count of continuous zeros
            }
            else {
                // Calculate number of zero-filled subarrays for current sequence
                // For a sequence of length n, number of subarrays is n*(n+1)/2
                subarrays += (contCount * (contCount + 1) / 2);
                contCount = 0; // Reset continuous count
            }
        }
        
        // Handle the case where array ends with zeros
        if(contCount > 0) {
            subarrays += (contCount * (contCount + 1) / 2);
        }
        
        return subarrays;
    }
}
```

### 💡 Approach 3: NeetCode Optimal Java — [`Solution2348_NumberOfZeroFilledSubarrays_Approach3.java`](./Solution2348_NumberOfZeroFilledSubarrays_Approach3.java)

```java
import java.util.*;

public class Solution2348_NumberOfZeroFilledSubarrays_Approach3 {
    public long zeroFilledSubarray(int[] nums) {
        long res = 0;
        long count = 0;
        for (int i : nums) {
            if (i != 0) count = 0;
            else count++;
            res += count;
        }
        return res;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2348_NumberOfZeroFilledSubarrays_Approach1Test.java`](../../../../../../test/java/leetcode/math_bits/lc_2348_number_of_zero_filled_subarrays/java/Solution2348_NumberOfZeroFilledSubarrays_Approach1Test.java)
- [`Solution2348_NumberOfZeroFilledSubarrays_Approach2Test.java`](../../../../../../test/java/leetcode/math_bits/lc_2348_number_of_zero_filled_subarrays/java/Solution2348_NumberOfZeroFilledSubarrays_Approach2Test.java)
- [`Solution2348_NumberOfZeroFilledSubarrays_Approach3Test.java`](../../../../../../test/java/leetcode/math_bits/lc_2348_number_of_zero_filled_subarrays/java/Solution2348_NumberOfZeroFilledSubarrays_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
