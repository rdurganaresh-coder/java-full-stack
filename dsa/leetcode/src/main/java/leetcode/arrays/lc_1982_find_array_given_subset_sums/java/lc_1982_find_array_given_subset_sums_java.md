<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #1982 — Find Array Given Subset Sums

### *Arrays, Hashing & Greedy · Array, Hash Table, Sorting, Counting*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1982** | 🔴 Hard | Array, Hash Table, Sorting, Counting | [`Solution1982_FindArrayGivenSubsetSums.java`](./Solution1982_FindArrayGivenSubsetSums.java) | [Open Problem](https://leetcode.com/problems/find-array-given-subset-sums/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an integer `n` representing the length of an unknown array that you are trying to recover. You are also given an array `sums` containing the values of all `2^n` **subset sums** of the unknown array (in no particular order).

Return _the array_`ans` _of length_`n` _representing the unknown array. If**multiple** answers exist, return **any** of them_.

An array `sub` is a **subset** of an array `arr` if `sub` can be obtained from `arr` by deleting some (possibly zero or all) elements of `arr`. The sum of the elements in `sub` is one possible **subset sum** of `arr`. The sum of an empty array is considered to be `0`.

**Note:** Test cases are generated such that there will **always** be at least one correct answer.

**Example 1:**
    
    
    **Input:** n = 3, sums = [-3,-2,-1,0,0,1,2,3]
    **Output:** [1,2,-3]
    **Explanation:**[1,2,-3] is able to achieve the given subset sums:
    - []: sum is 0
    - [1]: sum is 1
    - [2]: sum is 2
    - [1,2]: sum is 3
    - [-3]: sum is -3
    - [1,-3]: sum is -2
    - [2,-3]: sum is -1
    - [1,2,-3]: sum is 0
    Note that any permutation of [1,2,-3] and also any permutation of [-1,-2,3] will also be accepted.
    

**Example 2:**
    
    
    **Input:** n = 2, sums = [0,0,0,0]
    **Output:** [0,0]
    **Explanation:** The only correct answer is [0,0].
    

**Example 3:**
    
    
    **Input:** n = 4, sums = [0,0,5,5,4,-1,4,9,9,-1,4,3,4,8,3,8]
    **Output:** [0,-1,4,5]
    **Explanation:** [0,-1,4,5] is able to achieve the given subset sums.
    

**Constraints:**

  * `1 <= n <= 15`
  * `sums.length == 2^n`
  * `-10^4 <= sums[i] <= 10^4`

---

## ☕ Java Solutions

### 💡 Approach 1: 1982. Find Array Given Subset Sums — [`Solution1982_FindArrayGivenSubsetSums.java`](./Solution1982_FindArrayGivenSubsetSums.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/find-array-given-subset-sums/solutions/6289439/)_

```java
import java.util.*;

public class Solution1982_FindArrayGivenSubsetSums {
    public int[] recoverArray(int n, int[] sums) {
        Arrays.sort(sums);
        int size = sums.length;
        int[] answer = new int[n];
        int[] lowerHalf = new int[size / 2];
        int[] upperHalf = new int[size / 2];

        for (int i = 0; i < n; i++) {
            int diffValue = sums[1] - sums[0];
            int zeroDetected = 0;
            int leftIndex = -1;
            int rightIndex = -1;
            int indexPointer = 0;

            for (int j = 0; j < size; j++) {
                if (indexPointer <= rightIndex && upperHalf[indexPointer] == sums[j]) {
                    indexPointer++;
                } else {
                    if (sums[j] == 0) zeroDetected = 1;
                    lowerHalf[++leftIndex] = sums[j];
                    upperHalf[++rightIndex] = sums[j] + diffValue;
                }
            }

            if (zeroDetected == 1) {
                answer[i] = diffValue;
                sums = lowerHalf;
            } else {
                answer[i] = -diffValue;
                sums = upperHalf;
            }

            size /= 2;
        }

        return answer;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1982_FindArrayGivenSubsetSumsTest.java`](../../../../../../test/java/leetcode/arrays/lc_1982_find_array_given_subset_sums/java/Solution1982_FindArrayGivenSubsetSumsTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
