<a id="top"></a>

[← Back to Heaps & Priority Queues](../../README.md)

<div align="center">

# 🧩 #2762 — Continuous Subarrays

### *Heaps & Priority Queues · Array, Queue, Sliding Window, Heap (Priority Queue), Ordered Set, Monotonic Queue*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2762** | 🟡 Medium | Array, Queue, Sliding Window, Heap (Priority Queue), Ordered Set, Monotonic Queue | [`Solution2762_ContinuousSubarrays_Approach1.java`](./Solution2762_ContinuousSubarrays_Approach1.java) · [`Solution2762_ContinuousSubarrays_Approach2.java`](./Solution2762_ContinuousSubarrays_Approach2.java) · [`Solution2762_ContinuousSubarrays_Approach3.java`](./Solution2762_ContinuousSubarrays_Approach3.java) | [Open Problem](https://leetcode.com/problems/continuous-subarrays/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a **0-indexed** integer array `nums`. A subarray of `nums` is called **continuous** if:

  * Let `i`, `i + 1`, ..., `j`_ be the indices in the subarray. Then, for each pair of indices `i <= i_1, i_2 <= j`, `0 <= |nums[i_1] - nums[i_2]| <= 2`.



Return _the total number of**continuous** subarrays._

A subarray is a contiguous **non-empty** sequence of elements within an array.

**Example 1:**
    
    
    **Input:** nums = [5,4,2,4]
    **Output:** 8
    **Explanation:** 
    Continuous subarray of size 1: [5], [4], [2], [4].
    Continuous subarray of size 2: [5,4], [4,2], [2,4].
    Continuous subarray of size 3: [4,2,4].
    There are no subarrys of size 4.
    Total continuous subarrays = 4 + 3 + 1 = 8.
    It can be shown that there are no more continuous subarrays.
    

**Example 2:**
    
    
    **Input:** nums = [1,2,3]
    **Output:** 6
    **Explanation:** 
    Continuous subarray of size 1: [1], [2], [3].
    Continuous subarray of size 2: [1,2], [2,3].
    Continuous subarray of size 3: [1,2,3].
    Total continuous subarrays = 3 + 2 + 1 = 6.
    

**Constraints:**

  * `1 <= nums.length <= 10^5`
  * `1 <= nums[i] <= 10^9`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution2762_ContinuousSubarrays_Approach1.java`](./Solution2762_ContinuousSubarrays_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Intuition**

The problem asks us to count the number of subarrays in which the difference between the maximum and minimum values is less than or equal to 2. A brute force approach would involve checking every subarray and calculating the max and min for each, but this would be too slow for large arrays. Instead, we can leverage the sliding window technique along with two deques (one for the minimums and one for the maximums) to efficiently track the range of values within the window. This allows us to expand or shrink the window while maintaining the condition that the difference between the max and min values is within the desired range.

**Approach**

We use a sliding window approach with two pointers: a `left` pointer (`l`) and a `right` pointer (`r`). As we iterate through the array, we try to expand the window by moving the `right` pointer. If the difference between the maximum and minimum values in the window exceeds 2, we move the `left` pointer forward until the condition is satisfied.

**Key Steps**

1. **Sliding Window:**

- The `right` pointer (`r`) will iterate over the array, extending the window.
- For each element, we update the window by adding it to our deques (one for the minimums and one for the maximums).
2. **Maintain the Deques:**

- The `minD` deque stores indices of elements in increasing order of their values, ensuring that `nums[minD.peekFirst()]` is always the smallest value in the window.
- The `maxD` deque stores indices of elements in decreasing order of their values, ensuring that `nums[maxD.peekFirst()]` is always the largest value in the window.
3. **Shrinking the Window:**

- If the difference between the maximum and minimum values (tracked by the front of the deques) exceeds 2, we increment the `left` pointer (`l`) and remove any indices from the deques that are out of the new window.
4. **Count Valid Subarrays:**

- For each valid window, the number of subarrays that end at r and start anywhere between `l` and `r` is `r - l + 1`.

**Complexity**

 **Time complexity:**
- The main operations involve iterating through the array once $$(O(n))$$ and performing constant-time operations (like pushing and popping from deques) for each element.
- Hence, the time complexity is $$O(n)$$, where `n` is the length of the input array.

**Space complexity:**
- The space complexity is $$O(n)$$ due to the two deques `(minD and maxD)`, each of which can store at most `n` elements in the worst case.

_Explanation source: [original post](https://leetcode.com/problems/continuous-subarrays/solutions/6144580/)_

```java
import java.util.*;

public class Solution2762_ContinuousSubarrays_Approach1 {

    public long continuousSubarrays(int[] nums) {
        // TreeMap to maintain sorted frequency map of current window
        TreeMap<Integer, Integer> freq = new TreeMap<>();
        int left = 0, right = 0;
        int n = nums.length;
        long count = 0; // Total count of valid subarrays

        while (right < n) {
            // Add current element to frequency map
            freq.put(nums[right], freq.getOrDefault(nums[right], 0) + 1);

            // While window violates the condition |nums[i] - nums[j]| ≤ 2
            // Shrink window from left
            while (freq.lastEntry().getKey() - freq.firstEntry().getKey() > 2) {
                // Remove leftmost element from frequency map
                freq.put(nums[left], freq.get(nums[left]) - 1);
                if (freq.get(nums[left]) == 0) {
                    freq.remove(nums[left]);
                }
                left++;
            }

            // Add count of all valid subarrays ending at right
            count += right - left + 1;
            right++;
        }

        return count;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution2762_ContinuousSubarrays_Approach2.java`](./Solution2762_ContinuousSubarrays_Approach2.java)

```java
import java.util.*;

public class Solution2762_ContinuousSubarrays_Approach2 {

    public long continuousSubarrays(int[] nums) {
        int left = 0, right = 0;
        long count = 0; // Total count of valid subarrays

        // Min and max heaps storing indices, sorted by nums[index] values
        PriorityQueue<Integer> minHeap = new PriorityQueue<>(
            (a, b) -> nums[a] - nums[b]
        );
        PriorityQueue<Integer> maxHeap = new PriorityQueue<>(
            (a, b) -> nums[b] - nums[a]
        );

        while (right < nums.length) {
            // Add current index to both heaps
            minHeap.add(right);
            maxHeap.add(right);

            // While window violates |nums[i] - nums[j]| ≤ 2 condition
            // Shrink window from left and remove outdated indices
            while (
                left < right && nums[maxHeap.peek()] - nums[minHeap.peek()] > 2
            ) {
                left++;

                // Remove indices that are now outside window
                while (!maxHeap.isEmpty() && maxHeap.peek() < left) {
                    maxHeap.poll();
                }
                while (!minHeap.isEmpty() && minHeap.peek() < left) {
                    minHeap.poll();
                }
            }

            // Add count of all valid subarrays ending at right
            count += right - left + 1;
            right++;
        }

        return count;
    }
}
```

### 💡 Approach 3: Official Editorial #3 — [`Solution2762_ContinuousSubarrays_Approach3.java`](./Solution2762_ContinuousSubarrays_Approach3.java)

```java
import java.util.*;

public class Solution2762_ContinuousSubarrays_Approach3 {

    public long continuousSubarrays(int[] nums) {
        // Monotonic deque to track maximum and minimum elements
        Deque<Integer> maxQ = new ArrayDeque<>();
        Deque<Integer> minQ = new ArrayDeque<>();
        int left = 0;
        long count = 0;

        for (int right = 0; right < nums.length; right++) {
            // Maintain decreasing monotonic queue for maximum values
            while (!maxQ.isEmpty() && nums[maxQ.peekLast()] < nums[right]) {
                maxQ.pollLast();
            }
            maxQ.offerLast(right);

            // Maintain increasing monotonic queue for minimum values
            while (!minQ.isEmpty() && nums[minQ.peekLast()] > nums[right]) {
                minQ.pollLast();
            }
            minQ.offerLast(right);

            // Shrink window if max-min difference exceeds 2
            while (
                !maxQ.isEmpty() &&
                !minQ.isEmpty() &&
                nums[maxQ.peekFirst()] - nums[minQ.peekFirst()] > 2
            ) {
                // Move left pointer past the element that breaks the condition
                if (maxQ.peekFirst() < minQ.peekFirst()) {
                    left = maxQ.peekFirst() + 1;
                    maxQ.pollFirst();
                } else {
                    left = minQ.peekFirst() + 1;
                    minQ.pollFirst();
                }
            }

            // Add count of all valid subarrays ending at current right pointer
            count += right - left + 1;
        }
        return count;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2762_ContinuousSubarrays_Approach1Test.java`](../../../../../../test/java/leetcode/heaps/lc_2762_continuous_subarrays/java/Solution2762_ContinuousSubarrays_Approach1Test.java)
- [`Solution2762_ContinuousSubarrays_Approach2Test.java`](../../../../../../test/java/leetcode/heaps/lc_2762_continuous_subarrays/java/Solution2762_ContinuousSubarrays_Approach2Test.java)
- [`Solution2762_ContinuousSubarrays_Approach3Test.java`](../../../../../../test/java/leetcode/heaps/lc_2762_continuous_subarrays/java/Solution2762_ContinuousSubarrays_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
