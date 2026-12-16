<a id="top"></a>

[← Back to Sliding Window & Two Pointers](../../README.md)

<div align="center">

# 🧩 #1248 — Count Number of Nice Subarrays

### *Sliding Window & Two Pointers · Array, Hash Table, Math, Sliding Window, Prefix Sum*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1248** | 🟡 Medium | Array, Hash Table, Math, Sliding Window, Prefix Sum | [`Solution1248_CountNumberOfNiceSubarrays_Approach1.java`](./Solution1248_CountNumberOfNiceSubarrays_Approach1.java) · [`Solution1248_CountNumberOfNiceSubarrays_Approach2.java`](./Solution1248_CountNumberOfNiceSubarrays_Approach2.java) · [`Solution1248_CountNumberOfNiceSubarrays_Approach3.java`](./Solution1248_CountNumberOfNiceSubarrays_Approach3.java) | [Open Problem](https://leetcode.com/problems/count-number-of-nice-subarrays/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given an array of integers `nums` and an integer `k`. A continuous subarray is called **nice** if there are `k` odd numbers on it.

Return _the number of**nice** sub-arrays_.

**Example 1:**
    
    
    **Input:** nums = [1,1,2,1,1], k = 3
    **Output:** 2
    **Explanation:** The only sub-arrays with 3 odd numbers are [1,1,2,1] and [1,2,1,1].
    

**Example 2:**
    
    
    **Input:** nums = [2,4,6], k = 1
    **Output:** 0
    **Explanation:** There are no odd numbers in the array.
    

**Example 3:**
    
    
    **Input:** nums = [2,2,2,1,2,2,1,2,2,2], k = 2
    **Output:** 16
    

**Constraints:**

  * `1 <= nums.length <= 50000`
  * `1 <= nums[i] <= 10^5`
  * `1 <= k <= nums.length`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution1248_CountNumberOfNiceSubarrays_Approach1.java`](./Solution1248_CountNumberOfNiceSubarrays_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Intuition**

This is similar to [992. Subarrays with K Different Integers](https://leetcode.com/problems/subarrays-with-k-different-integers/discuss/235235/C%2B%2BJava-with-picture-prefixed-sliding-window).

When we find `k` odd numbers, we have one nice subarray, plus an additional subarray for each even number preceding the first odd number. This is also true for each even number that follows.

For example, in the picture below we found `k == 2` odd numbers at index `4`. We have 3 nice subarrays therefore: `[2, 4], [1, 4], [0, 4]`. For even number at index `5`, we also have 3 nice subarrays: `[2, 5], [1, 5], [0, 5]`. Plus 3 subarrays for index `6`.

When we encounter `k + 1` odd number at index `7`, we need to get rid of the first odd number (at index `2`) to have exactly `k` odd numbers. So, we count nice subarrays as if the array starts at index `3`.

**Approach 1: Deque**

We do not have to use `deque`, but it makes tracking the window easier (comparing to moving pointers). Note that in Java, the deque interface does not provide a random access, so we\'ll just use `LinkedList` instead.

**Java**

**C++**

**Complexity Analysis**
- Time: O(n).
- Memory: O(k) for the deque.

_Explanation source: [original post](https://leetcode.com/problems/count-number-of-nice-subarrays/solutions/419545/)_

```java
import java.util.*;

public class Solution1248_CountNumberOfNiceSubarrays_Approach1 {

    public int numberOfSubarrays(int[] nums, int k) {
        int currSum = 0, subarrays = 0;
        Map<Integer, Integer> prefixSum = new HashMap<>();
        prefixSum.put(currSum, 1);

        for (int i = 0; i < nums.length; i++) {
            currSum += nums[i] % 2;
            // Find subarrays with sum k ending at i
            if (prefixSum.containsKey(currSum - k)) {
                subarrays = subarrays + prefixSum.get(currSum - k);
            }
            // Increment the current prefix sum in hashmap
            prefixSum.put(currSum, prefixSum.getOrDefault(currSum, 0) + 1);
        }

        return subarrays;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution1248_CountNumberOfNiceSubarrays_Approach2.java`](./Solution1248_CountNumberOfNiceSubarrays_Approach2.java)

```java
import java.util.*;

public class Solution1248_CountNumberOfNiceSubarrays_Approach2 {

    public int numberOfSubarrays(int[] nums, int k) {
        Queue<Integer> oddIndices = new LinkedList<>();
        int subarrays = 0;
        int lastPopped = -1;
        int initialGap = 0;

        for (int i = 0; i < nums.length; i++) {
            // If element is odd, append its index to the list.
            if (nums[i] % 2 == 1) {
                oddIndices.offer(i);
            }
            // If the number of odd numbers exceeds k, remove the first odd index.
            if (oddIndices.size() > k) {
                lastPopped = oddIndices.poll();
            }
            // If there are exactly k odd numbers, add the number of even numbers
            // in the beginning of the subarray to the result.
            if (oddIndices.size() == k) {
                initialGap = oddIndices.element() - lastPopped;
                subarrays += initialGap;
            }
        }

        return subarrays;
    }
}
```

### 💡 Approach 3: Official Editorial #3 — [`Solution1248_CountNumberOfNiceSubarrays_Approach3.java`](./Solution1248_CountNumberOfNiceSubarrays_Approach3.java)

```java
import java.util.*;

public class Solution1248_CountNumberOfNiceSubarrays_Approach3 {

    public int numberOfSubarrays(int[] nums, int k) {
        int subarrays = 0, initialGap = 0, qsize = 0, start = 0;
        for (int end = 0; end < nums.length; end++) {
            // If current element is odd, increment qsize by 1.
            if (nums[end] % 2 == 1) {
                qsize++;
            }
            // If qsize is k, calculate initialGap and add it in the answer.
            if (qsize == k) {
                initialGap = 0;
                // Calculate the number of even elements in the beginning of
                // subarray.
                while (qsize == k) {
                    qsize -= nums[start] % 2;
                    initialGap++;
                    start++;
                }
            }
            subarrays += initialGap;
        }
        return subarrays;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1248_CountNumberOfNiceSubarrays_Approach1Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_1248_count_number_of_nice_subarrays/java/Solution1248_CountNumberOfNiceSubarrays_Approach1Test.java)
- [`Solution1248_CountNumberOfNiceSubarrays_Approach2Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_1248_count_number_of_nice_subarrays/java/Solution1248_CountNumberOfNiceSubarrays_Approach2Test.java)
- [`Solution1248_CountNumberOfNiceSubarrays_Approach3Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_1248_count_number_of_nice_subarrays/java/Solution1248_CountNumberOfNiceSubarrays_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
