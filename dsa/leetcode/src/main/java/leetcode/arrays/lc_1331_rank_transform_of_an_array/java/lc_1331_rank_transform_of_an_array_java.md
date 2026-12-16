<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #1331 — Rank Transform of an Array

### *Arrays, Hashing & Greedy · Array, Hash Table, Sorting*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1331** | 🟢 Easy | Array, Hash Table, Sorting | [`Solution1331_RankTransformOfAnArray_Approach1.java`](./Solution1331_RankTransformOfAnArray_Approach1.java) · [`Solution1331_RankTransformOfAnArray_Approach2.java`](./Solution1331_RankTransformOfAnArray_Approach2.java) · [`Solution1331_RankTransformOfAnArray_Approach3.java`](./Solution1331_RankTransformOfAnArray_Approach3.java) | [Open Problem](https://leetcode.com/problems/rank-transform-of-an-array/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given an array of integers `arr`, replace each element with its rank.

The rank represents how large the element is. The rank has the following rules:

  * Rank is an integer starting from 1.
  * The larger the element, the larger the rank. If two elements are equal, their rank must be the same.
  * Rank should be as small as possible.



**Example 1:**
    
    
    **Input:** arr = [40,10,20,30]
    **Output:** [4,1,2,3]
    **Explanation** : 40 is the largest element. 10 is the smallest. 20 is the second smallest. 30 is the third smallest.

**Example 2:**
    
    
    **Input:** arr = [100,100,100]
    **Output:** [1,1,1]
    **Explanation** : Same elements share the same rank.
    

**Example 3:**
    
    
    **Input:** arr = [37,12,28,9,100,56,80,5,12]
    **Output:** [5,3,4,2,8,6,7,1,3]
    

**Constraints:**

  * `0 <= arr.length <= 10^5`
  * `-10^9 <= arr[i] <= 10^9`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution1331_RankTransformOfAnArray_Approach1.java`](./Solution1331_RankTransformOfAnArray_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Approach**

The approach first eliminates duplicates from the array by converting it to a set and sorts the unique elements. Sorting helps to assign ranks starting from 1 for the smallest element. A dictionary is used to map each unique element to its rank. Then, the original array is updated by replacing each element with its corresponding rank from the dictionary. This ensures that the original order is preserved, and the ranks are assigned correctly. The intuition is that sorting the array allows us to assign ranks in increasing order, while the dictionary enables quick lookups to replace elements efficiently.

**Complexity**

- Time complexity:
$$O(NLogN)$$

- Space complexity:
$$O(N)$$

_Explanation source: [original post](https://leetcode.com/problems/rank-transform-of-an-array/solutions/5858069/)_

```java
import java.util.*;

public class Solution1331_RankTransformOfAnArray_Approach1 {

    public int[] arrayRankTransform(int[] arr) {
        // Store the rank for each number in arr
        HashMap<Integer, Integer> numToRank = new HashMap<>();
        int[] sortedArr = Arrays.copyOf(arr, arr.length);
        Arrays.sort(sortedArr);
        int rank = 1;
        for (int i = 0; i < sortedArr.length; i++) {
            if (i > 0 && sortedArr[i] > sortedArr[i - 1]) {
                rank++;
            }
            numToRank.put(sortedArr[i], rank);
        }
        for (int i = 0; i < arr.length; i++) {
            arr[i] = numToRank.get(arr[i]);
        }
        return arr;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution1331_RankTransformOfAnArray_Approach2.java`](./Solution1331_RankTransformOfAnArray_Approach2.java)

```java
import java.util.*;

public class Solution1331_RankTransformOfAnArray_Approach2 {

    public int[] arrayRankTransform(int[] arr) {
        // Store the rank for each number in arr
        HashMap<Integer, Integer> numToRank = new HashMap<>();
        // Deduplicate and sort arr
        TreeSet<Integer> nums = new TreeSet<>();
        for (int num : arr) nums.add(num);
        int rank = 1;
        for (int num : nums) {
            numToRank.put(num, rank);
            rank++;
        }
        for (int i = 0; i < arr.length; i++) {
            arr[i] = numToRank.get(arr[i]);
        }
        return arr;
    }
}
```

### 💡 Approach 3: Official Editorial #3 — [`Solution1331_RankTransformOfAnArray_Approach3.java`](./Solution1331_RankTransformOfAnArray_Approach3.java)

```java
import java.util.*;

public class Solution1331_RankTransformOfAnArray_Approach3 {

    public int[] arrayRankTransform(int[] arr) {
        // Store the rank for each number in arr
        TreeMap<Integer, List<Integer>> numToIndices = new TreeMap<>();

        for (int i = 0; i < arr.length; i++) {
            if (!numToIndices.containsKey(arr[i])) {
                numToIndices.put(arr[i], new ArrayList<>());
            }
            numToIndices.get(arr[i]).add(i);
        }
        int rank = 1;
        for (int num : numToIndices.keySet()) {
            for (int index : numToIndices.get(num)) {
                arr[index] = rank;
            }
            rank++;
        }
        return arr;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1331_RankTransformOfAnArray_Approach1Test.java`](../../../../../../test/java/leetcode/arrays/lc_1331_rank_transform_of_an_array/java/Solution1331_RankTransformOfAnArray_Approach1Test.java)
- [`Solution1331_RankTransformOfAnArray_Approach2Test.java`](../../../../../../test/java/leetcode/arrays/lc_1331_rank_transform_of_an_array/java/Solution1331_RankTransformOfAnArray_Approach2Test.java)
- [`Solution1331_RankTransformOfAnArray_Approach3Test.java`](../../../../../../test/java/leetcode/arrays/lc_1331_rank_transform_of_an_array/java/Solution1331_RankTransformOfAnArray_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
