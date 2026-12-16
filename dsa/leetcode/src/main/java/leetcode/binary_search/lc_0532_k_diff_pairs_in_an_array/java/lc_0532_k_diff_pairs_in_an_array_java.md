<a id="top"></a>

[← Back to Binary Search](../../README.md)

<div align="center">

# 🧩 #532 — K-diff Pairs in an Array

### *Binary Search · Array, Hash Table, Two Pointers, Binary Search, Sorting*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#532** | 🟡 Medium | Array, Hash Table, Two Pointers, Binary Search, Sorting | [`Solution0532_KDiffPairsInAnArray.java`](./Solution0532_KDiffPairsInAnArray.java) | [Open Problem](https://leetcode.com/problems/k-diff-pairs-in-an-array/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given an array of integers `nums` and an integer `k`, return _the number of**unique** k-diff pairs in the array_.

A **k-diff** pair is an integer pair `(nums[i], nums[j])`, where the following are true:

  * `0 <= i, j < nums.length`
  * `i != j`
  * `|nums[i] - nums[j]| == k`



**Notice** that `|val|` denotes the absolute value of `val`.

**Example 1:**
    
    
    **Input:** nums = [3,1,4,1,5], k = 2
    **Output:** 2
    **Explanation:** There are two 2-diff pairs in the array, (1, 3) and (3, 5).
    Although we have two 1s in the input, we should only return the number of **unique** pairs.
    

**Example 2:**
    
    
    **Input:** nums = [1,2,3,4,5], k = 1
    **Output:** 4
    **Explanation:** There are four 1-diff pairs in the array, (1, 2), (2, 3), (3, 4) and (4, 5).
    

**Example 3:**
    
    
    **Input:** nums = [1,3,1,5,4], k = 0
    **Output:** 1
    **Explanation:** There is one 0-diff pair in the array, (1, 1).
    

**Constraints:**

  * `1 <= nums.length <= 10^4`
  * `-10^7 <= nums[i] <= 10^7`
  * `0 <= k <= 10^7`

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution0532_KDiffPairsInAnArray.java`](./Solution0532_KDiffPairsInAnArray.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**First Approach : Using HashMap**

1. First we will create map for counting frequencies of each element in the array.
2. Now we have 2 cases over here as
    -->a) if k == 0 it means we need to count frequency of the same element by using map.get(i) method.
\t-->b) we need to take counter approach for every element by adding k everytime and check whether that element is present in map or not.
3. Instead of iterating through array, we will iterate through map.keySet() for getting unique elements.
\t
\t\t// O(n) Time Solution
\t
\t\tclass Solution {
\t\t\t\tpublic int findPairs(int[] nums, int k) {
\t\t\t\t\tMap<Integer, Integer> map = new HashMap();
\t\t\t\t\tfor (int num : nums)
\t\t\t\t\t\tmap.put(num, map.getOrDefault(num, 0) + 1);

\t\t\t\t\tint result = 0;
\t\t\t\t\tfor (int i : map.keySet())
\t\t\t\t\t\tif (k > 0 && map.containsKey(i + k) || k == 0 && map.get(i) > 1)
\t\t\t\t\t\t\tresult++;
\t\t\t\t\treturn result;
\t\t\t\t}
\t\t\t}

**Second Approach : Using HashSet**

1. First sort the array.
2. After that, iterating through loop from first element to the last element.
3. Using BinarySearch, checked whether (nums[i] + k) is present in the array from index i+1 to n....i.e. if it is present we can take it as for counting approach.
\t\t
\t\tArrays.binarySearch(array_name, start_index, end_index, value_for_checking) ==> this method returns index of value which we are searching.
\t\t
4. After that just added minimum element to set for getting unique pairs as we know set contains only unique values.

\t\t// O(nlogn) Time Solution

\t\tclass Solution {
\t\t\tpublic int findPairs(int[] nums, int k) {
\t\t\t\tSet<Integer> uniquePair = new HashSet();
\t\t\t\tArrays.sort(nums);
\t\t\t\tint n = nums.length;

\t\t\t\tfor (int i = 0; i < n - 1; i++)
\t\t\t\t\tif (Arrays.binarySearch(nums, i + 1, n, nums[i] + k) > 0)
\t\t\t\t\t\tuniquePair.add(nums[i]);

\t\t\t\treturn uniquePair.size();
\t\t\t}
\t\t}

_Explanation source: [original post](https://leetcode.com/problems/k-diff-pairs-in-an-array/solutions/1756967/)_

```java
import java.util.*;

public class Solution0532_KDiffPairsInAnArray {
    public int findPairs(int[] nums, int k) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0532_KDiffPairsInAnArrayTest.java`](../../../../../../test/java/leetcode/binary_search/lc_0532_k_diff_pairs_in_an_array/java/Solution0532_KDiffPairsInAnArrayTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
