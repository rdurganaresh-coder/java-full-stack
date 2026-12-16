<a id="top"></a>

[← Back to Sliding Window & Two Pointers](../../README.md)

<div align="center">

# 🧩 #992 — Subarrays with K Different Integers

### *Sliding Window & Two Pointers · Array, Hash Table, Sliding Window, Counting*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#992** | 🔴 Hard | Array, Hash Table, Sliding Window, Counting | [`Solution0992_SubarraysWithKDifferentIntegers_Approach1.java`](./Solution0992_SubarraysWithKDifferentIntegers_Approach1.java) · [`Solution0992_SubarraysWithKDifferentIntegers_Approach2.java`](./Solution0992_SubarraysWithKDifferentIntegers_Approach2.java) | [Open Problem](https://leetcode.com/problems/subarrays-with-k-different-integers/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given an integer array `nums` and an integer `k`, return _the number of**good subarrays** of _`nums`.

A **good array** is an array where the number of different integers in that array is exactly `k`.

  * For example, `[1,2,3,1,2]` has `3` different integers: `1`, `2`, and `3`.



A **subarray** is a **contiguous** part of an array.

**Example 1:**
    
    
    **Input:** nums = [1,2,1,2,3], k = 2
    **Output:** 7
    **Explanation:** Subarrays formed with exactly 2 different integers: [1,2], [2,1], [1,2], [2,3], [1,2,1], [2,1,2], [1,2,1,2]
    

**Example 2:**
    
    
    **Input:** nums = [1,2,1,3,4], k = 3
    **Output:** 3
    **Explanation:** Subarrays formed with exactly 3 different integers: [1,2,1,3], [2,1,3], [1,3,4].
    

**Constraints:**

  * `1 <= nums.length <= 2 * 10^4`
  * `1 <= nums[i], k <= nums.length`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution0992_SubarraysWithKDifferentIntegers_Approach1.java`](./Solution0992_SubarraysWithKDifferentIntegers_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

If the problem talks about continuous subarrays or substrings, the sliding window technique may help solve it in a linear time. Such problems are tricky, though the solution is simple once you get it. No wonder I am seeing such problems in almost every interview!

Here, we will take a look at [Subarrays with K Different Integers](https://leetcode.com/problems/subarrays-with-k-different-integers/) (LeetCode Hard), which appeared on LeetCode [weekly contest #123](https://leetcode.com/contest/weekly-contest-123). You can also master the sliding windows technique with these additional problems:
- [Longest Substring Without Repeating Characters](https://leetcode.com/problems/longest-substring-without-repeating-characters/)
- [Longest Substring with At Most Two Distinct Characters](https://leetcode.com/problems/longest-substring-with-at-most-two-distinct-characters/)
- [Longest Substring with At Most K Distinct Characters](https://leetcode.com/problems/longest-substring-with-at-most-k-distinct-characters/)
<!--# Problem Description
Given an array  of positive integers, call a (contiguous, not necessarily distinct) subarray of  good if the number of different integers in that subarray is exactly . For example,  has 3 different integers: 1, 2, and 3.

Return the number of good subarrays of .
**Example**

**Input:** A = [1,2,1,2,3], K = 2
**Output:** 7
**Explanation:** Subarrays formed with exactly 2 different integers: [1,2], [2,1], [1,2], [2,3], [1,2,1], [2,1,2], [1,2,1,2].
**Coding Practice**

Try solving this problem before moving on to the solutions. It is available on LeetCode Online Judge ([Subarrays with K Different Integers](https://leetcode.com/problems/subarrays-with-k-different-integers/)). Also, as you read through a solution, try implementing it yourself.

LeetCode is my favorite destinations for algorithmic problems. It has 987 problems and counting, with test cases to validate the correctness, as well as computational and memory complexity. There is also a large community discussing different approaches, tips and tricks.
**Brute-Force Solution**

We can just iterate through each sub-array using two loops and count the good ones. For the inner loop, we use hash set to count unique numbers; if we the set size becomes larger than , we break from the inner loop.

**Complexity Analysis**

The time complexity of this solution is *O(n * n)*, where *n* is the length of . This solution is not accepted by the online judge.
-->
**Intuition**

For numbers `l`, `m`, and `r` (`l <= m <= r`), such as:
- `[l, r]` is the longest subarray with `k` unique numbers, and
- `[m, r]` is the shortest subarray with `k` unique numbers,

there are `m - l + 1` good subarrays that end at `r`.

For example, for `k == 3` and array `[1, 2, 1, 2, 3]`, the longest subarray is `[0, 4]` and shortest - `[2, 4]`.  So, we have `2 - 0 + 1 == 3` good subarrays: `[1, 2, 1, 2, 3]`, `[2, 1, 2, 3]` and `[1, 2, 3]`.
**Linear Solution**

We can iterate through the array and use three pointers for our sliding window (`[l, m, r]`). The back of the window is always the current position in the array (`r`). The middle of the window (`m`) is moved so that `nums[m]` appear only once in `[m, r]`.

This ensures that `[m, r]` is the shortest subarray with a given number of unique elements.

To do that, we keep tabs on how many times each number appears in our window (`cnt`). After we add next number to the back of our window, we try to move `m` as far as possible while maintaining the same number of unique elements.

If we collected `k` unique numbers, then we found `m - l + 1` good subarrays.

If our window reached `k + 1` unique numbers, we reduce set `cnt[nums[m]]` to zero (again, that number appears only at `nums[m]`), increment `m` and set `l = m + 1` (because we are starting a new sequence). This process is demonstrated step-by-step for the test case below; `m - l + 1` window is shown as `+1` in the green background.

**C++**

**Java**

**Python 3**

**Complexity Analysis**

- Time Complexity: *O(n)*, where *n* is the length of .
- Space Complexity: *O(n)*.

_Explanation source: [original post](https://leetcode.com/problems/subarrays-with-k-different-integers/solutions/235235/)_

```java
import java.util.*;

public class Solution0992_SubarraysWithKDifferentIntegers_Approach1 {
    public int subarraysWithKDistinct(int[] nums, int k) {
        return slidingWindowAtMost(nums, k) - slidingWindowAtMost(nums, k - 1);
    }

    // Helper function to count the number of subarrays with at most k distinct elements.
    private int slidingWindowAtMost(int[] nums, int distinctK) {
        // To store the occurrences of each element.
        Map<Integer, Integer> freqMap = new HashMap<>();
        int left = 0, totalCount = 0;

        // Right pointer of the sliding window iterates through the array.
        for (int right = 0; right < nums.length; right++) {
            freqMap.put(nums[right], freqMap.getOrDefault(nums[right], 0) + 1);

            // If the number of distinct elements in the window exceeds k,
            // we shrink the window from the left until we have at most k distinct elements.
            while (freqMap.size() > distinctK) {
                freqMap.put(nums[left], freqMap.get(nums[left]) - 1);
                if (freqMap.get(nums[left]) == 0) {
                    freqMap.remove(nums[left]);
                }
                left++;
            }

            // Update the total count by adding the length of the current subarray.
            totalCount += (right - left + 1);
        }
        return totalCount;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution0992_SubarraysWithKDifferentIntegers_Approach2.java`](./Solution0992_SubarraysWithKDifferentIntegers_Approach2.java)

```java
import java.util.*;

public class Solution0992_SubarraysWithKDifferentIntegers_Approach2 {
    public int subarraysWithKDistinct(int[] nums, int k) {
        // Array to store the count of distinct values encountered
        int[] distinctCount = new int[nums.length + 1];

        int totalCount = 0;
        int left = 0;
        int right = 0;
        int currCount = 0;

        while (right < nums.length) {
            // Increment the count of the current element in the window
            if (distinctCount[nums[right++]]++ == 0) {
                // If encountering a new distinct element, decrement K
                k--;
            }

            // If K becomes negative, adjust the window from the left
            if (k < 0) {
                // Move the left pointer until the count of distinct elements becomes valid again
                --distinctCount[nums[left++]];
                k++;
                currCount = 0;
            }

            // If K becomes zero, calculate subarrays
            if (k == 0) {
                // While the count of left remains greater than 1, keep shrinking the window from the left
                while (distinctCount[nums[left]] > 1) {
                    --distinctCount[nums[left++]];
                    currCount++;
                }
                // Add the count of subarrays with K distinct elements to the total count
                totalCount += (currCount + 1);
            }
        }
        return totalCount;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0992_SubarraysWithKDifferentIntegers_Approach1Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_0992_subarrays_with_k_different_integers/java/Solution0992_SubarraysWithKDifferentIntegers_Approach1Test.java)
- [`Solution0992_SubarraysWithKDifferentIntegers_Approach2Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_0992_subarrays_with_k_different_integers/java/Solution0992_SubarraysWithKDifferentIntegers_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
