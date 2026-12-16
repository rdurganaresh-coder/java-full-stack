<a id="top"></a>

[← Back to Trees & Tries](../../README.md)

<div align="center">

# 🧩 #2261 — K Divisible Elements Subarrays

### *Trees & Tries · Array, Hash Table, Trie, Rolling Hash, Hash Function, Enumeration*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2261** | 🟡 Medium | Array, Hash Table, Trie, Rolling Hash, Hash Function, Enumeration | [`Solution2261_KDivisibleElementsSubarrays.java`](./Solution2261_KDivisibleElementsSubarrays.java) | [Open Problem](https://leetcode.com/problems/k-divisible-elements-subarrays/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given an integer array `nums` and two integers `k` and `p`, return _the number of**distinct subarrays,** which have **at most**_ `k` _elements_ that are _divisible by_ `p`.

Two arrays `nums1` and `nums2` are said to be **distinct** if:

  * They are of **different** lengths, or
  * There exists **at least** one index `i` where `nums1[i] != nums2[i]`.



A **subarray** is defined as a **non-empty** contiguous sequence of elements in an array.

**Example 1:**
    
    
    **Input:** nums = [_**2**_ ,3,3,_**2**_ ,_**2**_], k = 2, p = 2
    **Output:** 11
    **Explanation:**
    The elements at indices 0, 3, and 4 are divisible by p = 2.
    The 11 distinct subarrays which have at most k = 2 elements divisible by 2 are:
    [2], [2,3], [2,3,3], [2,3,3,2], [3], [3,3], [3,3,2], [3,3,2,2], [3,2], [3,2,2], and [2,2].
    Note that the subarrays [2] and [3] occur more than once in nums, but they should each be counted only once.
    The subarray [2,3,3,2,2] should not be counted because it has 3 elements that are divisible by 2.
    

**Example 2:**
    
    
    **Input:** nums = [1,2,3,4], k = 4, p = 1
    **Output:** 10
    **Explanation:**
    All element of nums are divisible by p = 1.
    Also, every subarray of nums will have at most 4 elements that are divisible by 1.
    Since all subarrays are distinct, the total number of subarrays satisfying all the constraints is 10.
    

**Constraints:**

  * `1 <= nums.length <= 200`
  * `1 <= nums[i], p <= 200`
  * `1 <= k <= nums.length`



**Follow up:**

Can you solve this problem in O(n^2) time complexity?

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution2261_KDivisibleElementsSubarrays.java`](./Solution2261_KDivisibleElementsSubarrays.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**First solution (Trie)**

We use a trie to compactly store all possible subarrays.
 When we find out that the prefix doesn\'t exist, we increment answer and create another node in the tree

This solution has O(N^2) space complexity and O(N^2) time complexity.

**Rabin-Karp Rolling Hash**

We use some incremental hashing function as we don\'t want to recalculate it for every possible subarray.
I took as mod the largest prime number below `(Long.MAX_VALUE-200)/201`, so the hash calculation never overflows.
This solution has drawbacks and it depends on some luck, cause it doesn\'t check any hash collisions.

This solution also has O(N^2) time complexity and O(N^2) space complexity.

**Suffix Array and Longest Common Prefix Array**

Construction of Suffix Arrays is pretty hard theme, so I won\'t explain it here, but the listing of algos can be seen in appendix. You can read more about Suffix Arrays Construction at other resources.

We build suffix array, lcp-array and also for each position we calculate what is the longest valid string can start from this index.
For each element we calculate additional strings it can form. But we remember that some of this strings can be added also by the next element in the suffix array.

This solution has O(N) time complexity and O(N) space compelxity.

**Appendix**

Used algo:
K\xE4rkk\xE4inen, Sanders algorithm to build suffix array in O(n)
Kasai, Arimura, Arikawa, Lee, Park algorithm to build LCP array in O(n)

_Explanation source: [original post](https://leetcode.com/problems/k-divisible-elements-subarrays/solutions/2000201/)_

```java
import java.util.*;

public class Solution2261_KDivisibleElementsSubarrays {
    public int countDistinct(int[] nums, int k, int p) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2261_KDivisibleElementsSubarraysTest.java`](../../../../../../test/java/leetcode/trees/lc_2261_k_divisible_elements_subarrays/java/Solution2261_KDivisibleElementsSubarraysTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
