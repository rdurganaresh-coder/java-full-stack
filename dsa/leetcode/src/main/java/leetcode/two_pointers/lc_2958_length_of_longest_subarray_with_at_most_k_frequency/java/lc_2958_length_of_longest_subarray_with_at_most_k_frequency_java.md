<a id="top"></a>

[← Back to Sliding Window & Two Pointers](../../README.md)

<div align="center">

# 🧩 #2958 — Length of Longest Subarray With at Most K Frequency

### *Sliding Window & Two Pointers · Array, Hash Table, Sliding Window*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2958** | 🟡 Medium | Array, Hash Table, Sliding Window | [`Solution2958_LengthOfLongestSubarrayWithAtMostKFrequency_Approach1.java`](./Solution2958_LengthOfLongestSubarrayWithAtMostKFrequency_Approach1.java) · [`Solution2958_LengthOfLongestSubarrayWithAtMostKFrequency_Approach2.java`](./Solution2958_LengthOfLongestSubarrayWithAtMostKFrequency_Approach2.java) · [`Solution2958_LengthOfLongestSubarrayWithAtMostKFrequency_Approach3.java`](./Solution2958_LengthOfLongestSubarrayWithAtMostKFrequency_Approach3.java) | [Open Problem](https://leetcode.com/problems/length-of-longest-subarray-with-at-most-k-frequency/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an integer array `nums` and an integer `k`.

The **frequency** of an element `x` is the number of times it occurs in an array.

An array is called **good** if the frequency of each element in this array is **less than or equal** to `k`.

Return _the length of the**longest** **good** subarray of_ `nums` _._

A **subarray** is a contiguous non-empty sequence of elements within an array.

**Example 1:**
    
    
    **Input:** nums = [1,2,3,1,2,3,1,2], k = 2
    **Output:** 6
    **Explanation:** The longest possible good subarray is [1,2,3,1,2,3] since the values 1, 2, and 3 occur at most twice in this subarray. Note that the subarrays [2,3,1,2,3,1] and [3,1,2,3,1,2] are also good.
    It can be shown that there are no good subarrays with length more than 6.
    

**Example 2:**
    
    
    **Input:** nums = [1,2,1,2,1,2,1,2], k = 1
    **Output:** 2
    **Explanation:** The longest possible good subarray is [1,2] since the values 1 and 2 occur at most once in this subarray. Note that the subarray [2,1] is also good.
    It can be shown that there are no good subarrays with length more than 2.
    

**Example 3:**
    
    
    **Input:** nums = [5,5,5,5,5,5,5], k = 4
    **Output:** 4
    **Explanation:** The longest possible good subarray is [5,5,5,5] since the value 5 occurs 4 times in this subarray.
    It can be shown that there are no good subarrays with length more than 4.
    

**Constraints:**

  * `1 <= nums.length <= 10^5`
  * `1 <= nums[i] <= 10^9`
  * `1 <= k <= nums.length`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution2958_LengthOfLongestSubarrayWithAtMostKFrequency_Approach1.java`](./Solution2958_LengthOfLongestSubarrayWithAtMostKFrequency_Approach1.java)

```java
import java.util.*;

public class Solution2958_LengthOfLongestSubarrayWithAtMostKFrequency_Approach1 {
    public int maxSubarrayLength(int[] nums, int k) {
        int ans = 0, start = -1;
        Map<Integer, Integer> frequency = new HashMap();
        
        for (int end = 0; end < nums.length; end++) {
            frequency.put(nums[end], frequency.getOrDefault(nums[end], 0) + 1);
            while (frequency.get(nums[end]) > k) {
                start++;
                frequency.put(nums[start], frequency.get(nums[start]) - 1);
            }
            ans = Math.max(ans, end - start);
        }
        
        return ans;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution2958_LengthOfLongestSubarrayWithAtMostKFrequency_Approach2.java`](./Solution2958_LengthOfLongestSubarrayWithAtMostKFrequency_Approach2.java)

```java
import java.util.*;

public class Solution2958_LengthOfLongestSubarrayWithAtMostKFrequency_Approach2 {
    public int maxSubarrayLength(int[] nums, int k) {
        int n = nums.length;
        Map<Integer, Integer> frequency = new HashMap();
        int start = 0;
        int charsWithFreqOverK = 0;
        
        for (int end = 0; end < n; end++) {
            frequency.put(nums[end], frequency.getOrDefault(nums[end], 0) + 1);
            if (frequency.get(nums[end]) == k + 1) { 
                charsWithFreqOverK++;
            }
            if (charsWithFreqOverK > 0) { 
                frequency.put(nums[start], frequency.get(nums[start]) - 1); 
                if (frequency.get(nums[start]) == k) { 
                    charsWithFreqOverK--; 
                }
                start++;
            }
        }
        return n - start; 
    }
}
```

### 💡 Approach 3: Easy Sliding Window | O(n) Time  — [`Solution2958_LengthOfLongestSubarrayWithAtMostKFrequency_Approach3.java`](./Solution2958_LengthOfLongestSubarrayWithAtMostKFrequency_Approach3.java)

#### 📝 Explanation

**Approach**

<!-- Describe your first thoughts on how to solve this problem. -->
We need to find the longest subarray where every number appears at most `k` times. We use the sliding window technique with two pointers:

`i` → left end of the window
`j` → right end of the window
`m` → stores the frequency of every number inside the current window

We expand the window by moving `j`:

Whenever we add `nums[j]`, increase its frequency. If its frequency becomes greater than `k`, the current window is invalid.
So we move `i` forward and decrease the frequencies until the window becomes valid again (frequency remains equal to or less than `k` ).

Then we calculate the length:

and keep the maximum.

---

**Complexity**

- Time complexity: $O(n)$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: $O(n)$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

---

_Explanation source: [original post](https://leetcode.com/problems/length-of-longest-subarray-with-at-most-k-frequency/solutions/8456130/)_

```java
import java.util.*;

public class Solution2958_LengthOfLongestSubarrayWithAtMostKFrequency_Approach3 {
    public int maxSubarrayLength(int[] nums, int k) {
        HashMap<Integer, Integer> m = new HashMap<>();

        int i = 0, j = 0;
        int res = 0;

        while (j < nums.length) {
            m.put(nums[j], m.getOrDefault(nums[j], 0) + 1);

            while (m.get(nums[j]) > k) {
                m.put(nums[i], m.get(nums[i]) - 1);
                i++;
            }

            res = Math.max(res, j - i + 1);
            j++;
        }

        return res;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2958_LengthOfLongestSubarrayWithAtMostKFrequency_Approach1Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_2958_length_of_longest_subarray_with_at_most_k_frequency/java/Solution2958_LengthOfLongestSubarrayWithAtMostKFrequency_Approach1Test.java)
- [`Solution2958_LengthOfLongestSubarrayWithAtMostKFrequency_Approach2Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_2958_length_of_longest_subarray_with_at_most_k_frequency/java/Solution2958_LengthOfLongestSubarrayWithAtMostKFrequency_Approach2Test.java)
- [`Solution2958_LengthOfLongestSubarrayWithAtMostKFrequency_Approach3Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_2958_length_of_longest_subarray_with_at_most_k_frequency/java/Solution2958_LengthOfLongestSubarrayWithAtMostKFrequency_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
