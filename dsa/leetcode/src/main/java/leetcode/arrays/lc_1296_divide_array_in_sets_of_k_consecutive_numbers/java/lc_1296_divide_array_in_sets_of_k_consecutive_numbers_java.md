<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #1296 — Divide Array in Sets of K Consecutive Numbers

### *Arrays, Hashing & Greedy · Array, Hash Table, Greedy, Sorting*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1296** | 🟡 Medium | Array, Hash Table, Greedy, Sorting | [`Solution1296_DivideArrayInSetsOfKConsecutiveNumbers.java`](./Solution1296_DivideArrayInSetsOfKConsecutiveNumbers.java) | [Open Problem](https://leetcode.com/problems/divide-array-in-sets-of-k-consecutive-numbers/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given an array of integers `nums` and a positive integer `k`, check whether it is possible to divide this array into sets of `k` consecutive numbers.

Return `true` _if it is possible_.**** Otherwise, return `false`.

**Example 1:**
    
    
    **Input:** nums = [1,2,3,3,4,4,5,6], k = 4
    **Output:** true
    **Explanation:** Array can be divided into [1,2,3,4] and [3,4,5,6].
    

**Example 2:**
    
    
    **Input:** nums = [3,2,1,2,3,4,3,4,5,9,10,11], k = 3
    **Output:** true
    **Explanation:** Array can be divided into [1,2,3] , [2,3,4] , [3,4,5] and [9,10,11].
    

**Example 3:**
    
    
    **Input:** nums = [1,2,3,4], k = 3
    **Output:** false
    **Explanation:** Each array should be divided in subarrays of size 3.
    

**Constraints:**

  * `1 <= k <= nums.length <= 10^5`
  * `1 <= nums[i] <= 10^9`



**Note:** This question is the same as 846: <https://leetcode.com/problems/hand-of-straights/>

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution1296_DivideArrayInSetsOfKConsecutiveNumbers.java`](./Solution1296_DivideArrayInSetsOfKConsecutiveNumbers.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Intuition**

Both approaches are solving the same problem of determining whether a given array can be divided into groups of k consecutive elements or not. Approach 1 uses a map to keep track of the frequency of each element, and then iterates over the elements while maintaining the current group of k consecutive elements. If the current group cannot be formed, it returns false. Approach 2 also uses a map to keep track of the frequency of each element but sorts the array first and then iterates over it. For each element, it checks if it can form a group of k consecutive elements by checking the frequency of the next k-1 elements.

**Approach 1**

1. Initialize a map to keep track of the frequency of each element.
2. Iterate over the array and update the map with the frequency of each element.
3. While the map is not empty, get the first element of the map.
4. Iterate over the next k consecutive elements and check if they exist in the map and have a frequency greater than 0. If any element is missing or has a frequency of 0, return false.
5. Update the frequency of each element in the group and remove any element from the map whose frequency becomes 0.
6. Return true if all groups of k consecutive elements can be formed.
**Approach 2**

1. Check if the length of the array is divisible by k. If not, return false.
2. Initialize an unordered map to keep track of the frequency of each element.
3. Iterate over the array and update the map with the frequency of each element.
4. Sort the array in ascending order.
5. For each element in the sorted array, check if its frequency is greater than 0.
6. If yes, iterate over the next k-1 elements and check if they exist in the map and have a frequency greater than 0. If any element is missing or has a frequency of 0, return false.
7. Update the frequency of each element in the group.
8. Repeat steps 5-7 until all groups of k consecutive elements have been formed.
9. Return true if all groups of k consecutive elements can be formed.
**Complexity**

- Time complexity:
    - Approach 1: The time complexity of this approach is O(n log n) due to the use of a map and the worst-case scenario is when all elements are distinct, then it takes nlogn time for inserting into map, and n times we need to check for each group of k elements.
    - Approach 2: The time complexity of this approach is O(n log n) due to the use of sorting and iterating over the sorted array. Sorting takes O(n log n) time, and iterating over the array takes O(n) time.

- Space complexity:
    - Approach 1: The space complexity of this approach is O(n) due to the use of a map to store the frequency of each element.
    - Approach 2: The space complexity of this approach is also O(n) due to the use of an unordered map to store the frequency of each element.
**C++**

**Approach 1**

**Approach 2**

**Java**

**Approach 1**

**Approach 2**

**Python**

**Approach 1**

**Approach 2**

**JavaScript**

**Approach 1**

**Approach 2**

**Similar Question**

https://leetcode.com/problems/hand-of-straights/solutions/3444424/c-very-easy-fully-explained-using-map/

_Explanation source: [original post](https://leetcode.com/problems/divide-array-in-sets-of-k-consecutive-numbers/solutions/3444403/)_

```java
import java.util.*;

public class Solution1296_DivideArrayInSetsOfKConsecutiveNumbers {
    public boolean isPossibleDivide(int[] nums, int k) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1296_DivideArrayInSetsOfKConsecutiveNumbersTest.java`](../../../../../../test/java/leetcode/arrays/lc_1296_divide_array_in_sets_of_k_consecutive_numbers/java/Solution1296_DivideArrayInSetsOfKConsecutiveNumbersTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
