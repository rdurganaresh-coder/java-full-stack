<a id="top"></a>

[← Back to Sliding Window & Two Pointers](../../README.md)

<div align="center">

# 🧩 #594 — Longest Harmonious Subsequence

### *Sliding Window & Two Pointers · Array, Hash Table, Sliding Window, Sorting, Counting*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#594** | 🟢 Easy | Array, Hash Table, Sliding Window, Sorting, Counting | [`Solution0594_LongestHarmoniousSubsequence_Approach1.java`](./Solution0594_LongestHarmoniousSubsequence_Approach1.java) · [`Solution0594_LongestHarmoniousSubsequence_Approach2.java`](./Solution0594_LongestHarmoniousSubsequence_Approach2.java) · [`Solution0594_LongestHarmoniousSubsequence_Approach3.java`](./Solution0594_LongestHarmoniousSubsequence_Approach3.java) | [Open Problem](https://leetcode.com/problems/longest-harmonious-subsequence/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

We define a harmonious array as an array where the difference between its maximum value and its minimum value is **exactly** `1`.

Given an integer array `nums`, return the length of its longest harmonious subsequence among all its possible subsequences.

**Example 1:**

**Input:** nums = [1,3,2,2,5,2,3,7]

**Output:** 5

**Explanation:**

The longest harmonious subsequence is `[3,2,2,2,3]`.

**Example 2:**

**Input:** nums = [1,2,3,4]

**Output:** 2

**Explanation:**

The longest harmonious subsequences are `[1,2]`, `[2,3]`, and `[3,4]`, all of which have a length of 2.

**Example 3:**

**Input:** nums = [1,1,1,1]

**Output:** 0

**Explanation:**

No harmonic subsequence exists.

**Constraints:**

  * `1 <= nums.length <= 2 * 10^4`
  * `-10^9 <= nums[i] <= 10^9`

---

## ☕ Java Solutions

### 💡 Approach 1: Easy Solution with Intuition🔥🔥|| 2 Approaches🚀 — [`Solution0594_LongestHarmoniousSubsequence_Approach1.java`](./Solution0594_LongestHarmoniousSubsequence_Approach1.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
**Input📥**: `nums` -> *int array*
**Output📤**: `res` -> *int* : Length of longest harmonic subsequence.

> **Harmonic Subsequence:** An array where the difference between its maximum value and its minimum value is exactly `1`

1. Now think what happens if we have more than 2 different numbers in our subsequence? Can it be a harmonic subsequence?
    Ans: Obviously NO.

*So, we can conclude that our result will have exactly 2 different numbers.
Also, these 2 numbers are definitely going to be adjacent numbers(Because the difference must be 1).*

2. Does the order matter?
Ans: NO. We are just caring about the length of the subsequence in this problem, so we need not care about the order.

---

**Approach 1 (Sorting)**

<!-- Describe your approach to solving the problem. -->
1. How do we get adjacent numbers together if they exist?
    Ans: Sorting?

**Complexity**

- Time complexity: $$O(n log(n))$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: $$O(1)$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
**Approach 2 (HashMap)**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity: $$O(n)$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: $$O(n)$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/longest-harmonious-subsequence/solutions/6121992/)_

```java
import java.util.*;

public class Solution0594_LongestHarmoniousSubsequence_Approach1 {
    public int findLHS(int[] nums) {
        Arrays.sort(nums);
        int l = 0, r = 1, res = 0;
        while(r < nums.length) {
            int diff = nums[r] - nums[l];
            if(diff == 1) res = Math.max(res, r - l + 1);
            if(diff <= 1) r++;
            else l++;
        }

        return res;
    }
}
```

### 💡 Approach 2: 🔥Solution After a long Break 💯 % 🎯 |✨EASY BEGINNERS👏| JAVA | C | C++ | PYTHON| JAVASCRIPT | DART — [`Solution0594_LongestHarmoniousSubsequence_Approach2.java`](./Solution0594_LongestHarmoniousSubsequence_Approach2.java)

#### 📝 Explanation

---
---
**🧠 Intuition**

We are asked to find the length of the longest **harmonious subsequence** in an array — a subsequence where the difference between the maximum and minimum values is exactly 1.
The key observation is that for any number `x`, we only need to check if `x + 1` exists in the array and then compute the combined frequency of `x` and `x + 1`.

---

**🚀 Approach**

1. **Sort the array** (optional but simplifies understanding the problem).
2. Use a **frequency map** to count occurrences of each element.
3. Traverse through the keys:

   * For each key `x`, check if `x + 1` exists.
   * If yes, update the maximum length with `freq[x] + freq[x + 1]`.

---

**📊 Complexity**

* **Time complexity:** $O(n)$ — for building the frequency map and iterating it.
* **Space complexity:** $O(n)$ — for the frequency map.

---

----

 {:style='width:250px'}

_Explanation source: [original post](https://leetcode.com/problems/longest-harmonious-subsequence/solutions/6901344/)_

```java
import java.util.*;

public class Solution0594_LongestHarmoniousSubsequence_Approach2 {
  public int findLHS(int[] nums) {
    Map<Integer, Integer> freq = new HashMap<>();
    for (int num : nums) {
      freq.put(num, freq.getOrDefault(num, 0) + 1);
    }

    int ans = 0;
    for (int key : freq.keySet()) {
      if (freq.containsKey(key + 1)) {
        ans = Math.max(ans, freq.get(key) + freq.get(key + 1));
      }
    }
    return ans;
  }
}
```

### 💡 Approach 3: CPP / JAVA / PYTHON ||🫅Counting ||🫅Map ||😊Easy to understand — [`Solution0594_LongestHarmoniousSubsequence_Approach3.java`](./Solution0594_LongestHarmoniousSubsequence_Approach3.java)

#### 📝 Explanation

**🧮 Find Longest Harmonious Subsequence**

**💡 Intuition**

The idea is to find the longest subsequence in which the difference between the maximum and minimum values is exactly 1. This can be done by counting frequencies of each number and checking if a neighboring number exists.

---
**🚀 Approach**

1. Use a hash map to count the occurrences of each number in the array.
2. Iterate through the keys in the map.
3. For each key `i`, check if `i+1` or `i-1` exists in the map.
4. If it does, calculate the sum of frequencies of `i` and its neighbor.
5. Keep track of the maximum sum found.

---
**⏱️ Complexity**

- **Time complexity:** $$O(n)$$ — We traverse the list once to build the frequency map and once again to evaluate possible harmonious subsequences.
- **Space complexity:** $$O(n)$$ — Required to store the frequency of each number.

---
**✅ Code**

_Explanation source: [original post](https://leetcode.com/problems/longest-harmonious-subsequence/solutions/6900945/)_

```java
import java.util.*;

public class Solution0594_LongestHarmoniousSubsequence_Approach3 {
    public int findLHS(int[] nums) {
        Map<Integer, Integer> map = new HashMap<>();
        for (int num : nums) {
            map.put(num, map.getOrDefault(num, 0) + 1);
        }
        int maxLen = 0;
        for (int key : map.keySet()) {
            if (map.containsKey(key + 1)) {
                maxLen = Math.max(maxLen, map.get(key) + map.get(key + 1));
            }
        }
        return maxLen;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0594_LongestHarmoniousSubsequence_Approach1Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_0594_longest_harmonious_subsequence/java/Solution0594_LongestHarmoniousSubsequence_Approach1Test.java)
- [`Solution0594_LongestHarmoniousSubsequence_Approach2Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_0594_longest_harmonious_subsequence/java/Solution0594_LongestHarmoniousSubsequence_Approach2Test.java)
- [`Solution0594_LongestHarmoniousSubsequence_Approach3Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_0594_longest_harmonious_subsequence/java/Solution0594_LongestHarmoniousSubsequence_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
