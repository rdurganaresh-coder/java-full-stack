<a id="top"></a>

[← Back to Sliding Window & Two Pointers](../../README.md)

<div align="center">

# 🧩 #2461 — Maximum Sum of Distinct Subarrays With Length K

### *Sliding Window & Two Pointers · Array, Hash Table, Sliding Window*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2461** | 🟡 Medium | Array, Hash Table, Sliding Window | [`Solution2461_MaximumSumOfDistinctSubarraysWithLengthK_Approach1.java`](./Solution2461_MaximumSumOfDistinctSubarraysWithLengthK_Approach1.java) · [`Solution2461_MaximumSumOfDistinctSubarraysWithLengthK_Approach2.java`](./Solution2461_MaximumSumOfDistinctSubarraysWithLengthK_Approach2.java) | [Open Problem](https://leetcode.com/problems/maximum-sum-of-distinct-subarrays-with-length-k/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an integer array `nums` and an integer `k`. Find the maximum subarray sum of all the subarrays of `nums` that meet the following conditions:

  * The length of the subarray is `k`, and
  * All the elements of the subarray are **distinct**.



Return _the maximum subarray sum of all the subarrays that meet the conditions_ _._ If no subarray meets the conditions, return `0`.

_A**subarray** is a contiguous non-empty sequence of elements within an array._

**Example 1:**
    
    
    **Input:** nums = [1,5,4,2,9,9,9], k = 3
    **Output:** 15
    **Explanation:** The subarrays of nums with length 3 are:
    - [1,5,4] which meets the requirements and has a sum of 10.
    - [5,4,2] which meets the requirements and has a sum of 11.
    - [4,2,9] which meets the requirements and has a sum of 15.
    - [2,9,9] which does not meet the requirements because the element 9 is repeated.
    - [9,9,9] which does not meet the requirements because the element 9 is repeated.
    We return 15 because it is the maximum subarray sum of all the subarrays that meet the conditions
    

**Example 2:**
    
    
    **Input:** nums = [4,4,4], k = 3
    **Output:** 0
    **Explanation:** The subarrays of nums with length 3 are:
    - [4,4,4] which does not meet the requirements because the element 4 is repeated.
    We return 0 because no subarrays meet the conditions.
    

**Constraints:**

  * `1 <= k <= nums.length <= 10^5`
  * `1 <= nums[i] <= 10^5`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution2461_MaximumSumOfDistinctSubarraysWithLengthK_Approach1.java`](./Solution2461_MaximumSumOfDistinctSubarraysWithLengthK_Approach1.java)

```java
import java.util.*;

public class Solution2461_MaximumSumOfDistinctSubarraysWithLengthK_Approach1 {

    public long maximumSubarraySum(int[] nums, int k) {
        long ans = 0;
        long currentSum = 0;
        int begin = 0;
        int end = 0;

        HashMap<Integer, Integer> numToIndex = new HashMap<>();

        while (end < nums.length) {
            int currNum = nums[end];
            int lastOccurrence = numToIndex.getOrDefault(currNum, -1);
            // if current window already has number or if window is too big, adjust window
            while (begin <= lastOccurrence || end - begin + 1 > k) {
                currentSum -= nums[begin];
                begin++;
            }
            numToIndex.put(currNum, end);
            currentSum += nums[end];
            if (end - begin + 1 == k) {
                ans = Math.max(ans, currentSum);
            }
            end++;
        }
        return ans;
    }
}
```

### 💡 Approach 2: Easy & Optimized Solution✅| Sliding Window🚀 | JAVA/C++/Python/JS | O(n) Time & O(k) Space — [`Solution2461_MaximumSumOfDistinctSubarraysWithLengthK_Approach2.java`](./Solution2461_MaximumSumOfDistinctSubarraysWithLengthK_Approach2.java)

#### 📝 Explanation

**💡 Intuition**

The problem asks us to find the maximum sum of a subarray of length `k` where all elements are distinct.

A brute force approach would check every subarray of size `k` and verify if all elements are unique, but that would be inefficient.

The main idea is to use a **sliding window**:
- Maintain a window that contains only distinct elements.
- Keep track of the current window sum.
- If a duplicate element appears, remove elements from the left until the window becomes valid again.
- Whenever the window size becomes exactly `k`, update the maximum sum.

**🚀 Approach**

1. Use a `HashSet` to store the elements currently present in the sliding window.
2. Maintain two pointers:
   - `left` → starting index of the window.
   - `right` → ending index of the window.
3. Traverse the array using the `right` pointer:
   - If `nums[right]` already exists in the set, remove elements from the left side until the duplicate is removed.
   - Add `nums[right]` to the set and add it to the current sum.
4. When the window size becomes `k`:
   - Compare the current sum with the maximum sum found so far.
   - Remove the leftmost element and move the window forward.
5. Return the maximum sum.

**⏱️ Complexity**

- **Time Complexity:** `O(n)`
  - Each element is added and removed from the HashSet at most once.

- **Space Complexity:** `O(k)`
  - The HashSet stores at most `k` elements in the current window.

_Explanation source: [original post](https://leetcode.com/problems/maximum-sum-of-distinct-subarrays-with-length-k/solutions/8439339/)_

```java
import java.util.*;

public class Solution2461_MaximumSumOfDistinctSubarraysWithLengthK_Approach2 {
    public long maximumSubarraySum(int[] nums, int k) {
        int n = nums.length;

        HashSet<Integer> set = new HashSet<>();

        long sum = 0;
        long maxSum = 0;

        int left = 0;

        for (int right = 0; right < n; right++) {

            while (set.contains(nums[right])) {
                set.remove(nums[left]);
                sum -= nums[left];
                left++;
            }

            set.add(nums[right]);
            sum += nums[right];

            if (right - left + 1 == k) {
                maxSum = Math.max(maxSum, sum);

                set.remove(nums[left]);
                sum -= nums[left];
                left++;
            }
        }

        return maxSum;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2461_MaximumSumOfDistinctSubarraysWithLengthK_Approach1Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_2461_maximum_sum_of_distinct_subarrays_with_length_k/java/Solution2461_MaximumSumOfDistinctSubarraysWithLengthK_Approach1Test.java)
- [`Solution2461_MaximumSumOfDistinctSubarraysWithLengthK_Approach2Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_2461_maximum_sum_of_distinct_subarrays_with_length_k/java/Solution2461_MaximumSumOfDistinctSubarraysWithLengthK_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
