<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #1013 — Partition Array Into Three Parts With Equal Sum

### *Arrays, Hashing & Greedy · Array, Greedy*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1013** | 🟢 Easy | Array, Greedy | [`Solution1013_PartitionArrayIntoThreePartsWithEqualSum.java`](./Solution1013_PartitionArrayIntoThreePartsWithEqualSum.java) | [Open Problem](https://leetcode.com/problems/partition-array-into-three-parts-with-equal-sum/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given an array of integers `arr`, return `true` if we can partition the array into three **non-empty** parts with equal sums.

Formally, we can partition the array if we can find indexes `i + 1 < j` with `(arr[0] + arr[1] + ... + arr[i] == arr[i + 1] + arr[i + 2] + ... + arr[j - 1] == arr[j] + arr[j + 1] + ... + arr[arr.length - 1])`

**Example 1:**
    
    
    **Input:** arr = [0,2,1,-6,6,-7,9,1,2,0,1]
    **Output:** true
    **Explanation:** 0 + 2 + 1 = -6 + 6 - 7 + 9 + 1 = 2 + 0 + 1
    

**Example 2:**
    
    
    **Input:** arr = [0,2,1,-6,6,7,9,-1,2,0,1]
    **Output:** false
    

**Example 3:**
    
    
    **Input:** arr = [3,3,6,5,-2,2,5,1,-9,4]
    **Output:** true
    **Explanation:** 3 + 3 = 6 = 5 - 2 + 2 + 5 + 1 - 9 + 4
    

**Constraints:**

  * `3 <= arr.length <= 5 * 10^4`
  * `-10^4 <= arr[i] <= 10^4`

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution1013_PartitionArrayIntoThreePartsWithEqualSum.java`](./Solution1013_PartitionArrayIntoThreePartsWithEqualSum.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

Idea is - go from the sum of every of those 3 segments. This will be overall sum divided by 3. If we can\'t form clean 1/3 of the sum - it\'s not possible to solve the problem, return false.
Having 1/3 of overall sum as our target we start scanning array from 0 index, adding elements. Once we have our exactl sum we can form one segment. Reset current sum, increment number of segments. Once we have 2 segments we continue adding elements until array is exhausted.
At the end we check true condition:
- we already have 2 segments
- sum of array leftovers is also 1/3 of the sum

Otherwise return false.

Complexity - O(n) time for scanning array 2 times, O(1) space - we do use several state variables

**Update**: It\'s possible to have segments that add to the sum repeatedly, like [1, -1, 1, -1, 1, -1, 1, -1]. I\'ve updated logic a bit, now we count 2 segments and then continue sumation down to the end of the array. Then check if that final sum is a 1/3 of overall sum. In this case those segments with repeated sum cought in that last last sum. Thanks to vivek_23 for pointed this out.

_Explanation source: [original post](https://leetcode.com/problems/partition-array-into-three-parts-with-equal-sum/solutions/261012/)_

```java
import java.util.*;

public class Solution1013_PartitionArrayIntoThreePartsWithEqualSum {
    public boolean canThreePartsEqualSum(int[] arr) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1013_PartitionArrayIntoThreePartsWithEqualSumTest.java`](../../../../../../test/java/leetcode/arrays/lc_1013_partition_array_into_three_parts_with_equal_sum/java/Solution1013_PartitionArrayIntoThreePartsWithEqualSumTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
