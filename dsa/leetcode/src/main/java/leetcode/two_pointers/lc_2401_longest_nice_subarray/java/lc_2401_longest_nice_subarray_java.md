<a id="top"></a>

[← Back to Sliding Window & Two Pointers](../../README.md)

<div align="center">

# 🧩 #2401 — Longest Nice Subarray

### *Sliding Window & Two Pointers · Array, Bit Manipulation, Sliding Window*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2401** | 🟡 Medium | Array, Bit Manipulation, Sliding Window | [`Solution2401_LongestNiceSubarray_Approach1.java`](./Solution2401_LongestNiceSubarray_Approach1.java) · [`Solution2401_LongestNiceSubarray_Approach2.java`](./Solution2401_LongestNiceSubarray_Approach2.java) · [`Solution2401_LongestNiceSubarray_Approach3.java`](./Solution2401_LongestNiceSubarray_Approach3.java) | [Open Problem](https://leetcode.com/problems/longest-nice-subarray/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an array `nums` consisting of **positive** integers.

We call a subarray of `nums` **nice** if the bitwise **AND** of every pair of elements that are in **different** positions in the subarray is equal to `0`.

Return _the length of the**longest** nice subarray_.

A **subarray** is a **contiguous** part of an array.

**Note** that subarrays of length `1` are always considered nice.

**Example 1:**
    
    
    **Input:** nums = [1,3,8,48,10]
    **Output:** 3
    **Explanation:** The longest nice subarray is [3,8,48]. This subarray satisfies the conditions:
    - 3 AND 8 = 0.
    - 3 AND 48 = 0.
    - 8 AND 48 = 0.
    It can be proven that no longer nice subarray can be obtained, so we return 3.

**Example 2:**
    
    
    **Input:** nums = [3,1,5,11,13]
    **Output:** 1
    **Explanation:** The length of the longest nice subarray is 1. Any subarray of length 1 can be chosen.
    

**Constraints:**

  * `1 <= nums.length <= 10^5`
  * `1 <= nums[i] <= 10^9`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution2401_LongestNiceSubarray_Approach1.java`](./Solution2401_LongestNiceSubarray_Approach1.java)

```java
import java.util.*;

public class Solution2401_LongestNiceSubarray_Approach1 {

    public int longestNiceSubarray(int[] nums) {
        int maxLength = 1; // Track the maximum nice subarray length found

        for (int start = 0; start < nums.length - maxLength; start++) {
            int currentLength = 1; // Length of current nice subarray
            int usedBits = nums[start]; // Track which bits are used in our subarray

            // Try to extend the subarray
            for (int end = start + 1; end < nums.length; end++) {
                // If no bits overlap between current number and used bits, we can extend
                if ((usedBits & nums[end]) == 0) {
                    usedBits |= nums[end]; // Add new number's bits to our tracker
                    currentLength++;
                }
                // If bits overlap, this number can't be part of our nice subarray
                else break;
            }

            // Update max length if we found a longer nice subarray
            maxLength = Math.max(maxLength, currentLength);
        }

        return maxLength;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution2401_LongestNiceSubarray_Approach2.java`](./Solution2401_LongestNiceSubarray_Approach2.java)

```java
import java.util.*;

public class Solution2401_LongestNiceSubarray_Approach2 {

    public int longestNiceSubarray(int[] nums) {
        int usedBits = 0; // Tracks bits used in current window
        int windowStart = 0; // Start position of current window
        int maxLength = 0; // Length of longest nice subarray found

        for (int windowEnd = 0; windowEnd < nums.length; ++windowEnd) {
            // If current number shares bits with window, shrink window from left
            // until there's no bit conflict
            while ((usedBits & nums[windowEnd]) != 0) {
                usedBits ^= nums[windowStart]; // Remove leftmost element's bits
                windowStart++;
            }

            // Add current number to the window
            usedBits |= nums[windowEnd];

            // Update max length if current window is longer
            maxLength = Math.max(maxLength, windowEnd - windowStart + 1);
        }

        return maxLength;
    }
}
```

### 💡 Approach 3: ✔️ Sliding Window | Python | C++ | Java | JS | C# | Go | Rust | Swift — [`Solution2401_LongestNiceSubarray_Approach3.java`](./Solution2401_LongestNiceSubarray_Approach3.java)

#### 📝 Explanation

**Support by Upvoting the Post ⬆️**

**Intuition**

The key insight for this problem is understanding what makes a subarray "nice" - for any two distinct elements in the subarray, **their bitwise AND should be 0**. This means no two elements in the subarray can have a common set bit. In other words, each bit position can be set in at most one element within the nice subarray.
We can think of this as a "bit usage" problem - once an element uses certain bits (has 1s in certain positions), no other element in our nice subarray can use those same bits.

**Approach**

I'll use a **sliding window** technique with these steps:
1. Maintain a variable `used_bits` that tracks which bits are currently "used" by elements in our window
2. For each element:
    - If it doesn't share bits with `used_bits`, add it to our window
    - If it shares bits, shrink the window from the left until there's no conflict
3. Keep track of the maximum window size seen

The key operations are:
  - `used_bits & nums[right] != 0`: Checks if the current number shares any bits with our window
  - `used_bits ^= nums[left]`: Removes the leftmost element's bits from our tracking
  - `used_bits |= nums[right]`: Adds the current element's bits to our tracking

**Complexity**

- Time complexity: `O(n)`

- Space complexity: `O(1)`

_Explanation source: [original post](https://leetcode.com/problems/longest-nice-subarray/solutions/6549421/)_

```java
import java.util.*;

public class Solution2401_LongestNiceSubarray_Approach3 {
    public int longestNiceSubarray(int[] nums) {
        int n = nums.length;
        int maxLength = 1;
        int left = 0;
        int usedBits = 0;
        
        for (int right = 0; right < n; right++) {
            while ((usedBits & nums[right]) != 0) {
                usedBits ^= nums[left];
                left++;
            }
            
            usedBits |= nums[right];
            maxLength = Math.max(maxLength, right - left + 1);
        }
        
        return maxLength;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2401_LongestNiceSubarray_Approach1Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_2401_longest_nice_subarray/java/Solution2401_LongestNiceSubarray_Approach1Test.java)
- [`Solution2401_LongestNiceSubarray_Approach2Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_2401_longest_nice_subarray/java/Solution2401_LongestNiceSubarray_Approach2Test.java)
- [`Solution2401_LongestNiceSubarray_Approach3Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_2401_longest_nice_subarray/java/Solution2401_LongestNiceSubarray_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
