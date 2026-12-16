<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #1122 — Relative Sort Array

### *Arrays, Hashing & Greedy · Array, Hash Table, Sorting, Counting Sort, Quicksort, Bubble Sort*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1122** | 🟢 Easy | Array, Hash Table, Sorting, Counting Sort, Quicksort, Bubble Sort | [`Solution1122_RelativeSortArray_Approach1.java`](./Solution1122_RelativeSortArray_Approach1.java) · [`Solution1122_RelativeSortArray_Approach2.java`](./Solution1122_RelativeSortArray_Approach2.java) · [`Solution1122_RelativeSortArray_Approach3.java`](./Solution1122_RelativeSortArray_Approach3.java) | [Open Problem](https://leetcode.com/problems/relative-sort-array/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given two arrays `arr1` and `arr2`, the elements of `arr2` are distinct, and all elements in `arr2` are also in `arr1`.

Sort the elements of `arr1` such that the relative ordering of items in `arr1` are the same as in `arr2`. Elements that do not appear in `arr2` should be placed at the end of `arr1` in **ascending** order.

**Example 1:**
    
    
    **Input:** arr1 = [2,3,1,3,2,4,6,7,9,2,19], arr2 = [2,1,4,3,9,6]
    **Output:** [2,2,2,1,4,3,3,9,6,7,19]
    

**Example 2:**
    
    
    **Input:** arr1 = [28,6,22,8,44,17], arr2 = [22,28,8,6]
    **Output:** [22,28,8,6,17,44]
    

**Constraints:**

  * `1 <= arr1.length, arr2.length <= 1000`
  * `0 <= arr1[i], arr2[i] <= 1000`
  * All the elements of `arr2` are **distinct**.
  * Each `arr2[i]` is in `arr1`.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution1122_RelativeSortArray_Approach1.java`](./Solution1122_RelativeSortArray_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

1. Because , we use an array to count every element.
2. Go through every element in the second array, and update values of the first array based on the order in the second array.

Time: O(N)
Space: O(1)

--
**Follow-up: What if this constraint  doesn\'t exist?**
Use TreeMap.

Time: O(NlogN)
Space: O(N)

Or use HashMap + PriorityQueue

HashMap is to count those elements in arr2. PriorityQueue is for sorting those elements not in arr2.

Time: O(NlogN)
Space: O(N)

_Explanation source: [original post](https://leetcode.com/problems/relative-sort-array/solutions/335056/)_

```java
import java.util.*;

public class Solution1122_RelativeSortArray_Approach1 {

    public int[] relativeSortArray(int[] arr1, int[] arr2) {
        List<Integer> result = new ArrayList<>();

        // Traverse through the relative order array
        for (int i = 0; i < arr2.length; i++) {
            // Traverse through the target array
            for (int j = 0; j < arr1.length; j++) {
                // If element in target array matches with relative order element
                if (arr1[j] == arr2[i]) {
                    // Add it to the result array
                    result.add(arr1[j]);
                    // Mark the element in target array as visited
                    arr1[j] = -1;
                }
            }
        }

        // Sort the remaining elements in the target array
        Arrays.sort(arr1);
        // Add the remaining elements to the result array
        for (int i = 0; i < arr1.length; i++) {
            if (arr1[i] != -1) {
                result.add(arr1[i]);
            }
        }

        // Convert ArrayList to array
        return result.stream().mapToInt(Integer::intValue).toArray();
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution1122_RelativeSortArray_Approach2.java`](./Solution1122_RelativeSortArray_Approach2.java)

```java
import java.util.*;

public class Solution1122_RelativeSortArray_Approach2 {

    public int[] relativeSortArray(int[] arr1, int[] arr2) {
        Map<Integer, Integer> countMap = new HashMap<>();
        List<Integer> remaining = new ArrayList<>();
        List<Integer> result = new ArrayList<>();

        // Initialize count map with relative order elements
        for (int value : arr2) {
            countMap.put(value, 0);
        }

        // Count occurrences of elements in target array
        for (int value : arr1) {
            if (countMap.containsKey(value)) {
                countMap.put(value, countMap.get(value) + 1);
            } else {
                remaining.add(value);
            }
        }

        // Sort the remaining elements
        Collections.sort(remaining);

        // Add elements as per relative order
        for (int value : arr2) {
            for (int j = 0; j < countMap.get(value); j++) {
                result.add(value);
            }
        }

        // Add remaining elements
        result.addAll(remaining);

        // Convert ArrayList to array
        return result.stream().mapToInt(Integer::intValue).toArray();
    }
}
```

### 💡 Approach 3: Official Editorial #3 — [`Solution1122_RelativeSortArray_Approach3.java`](./Solution1122_RelativeSortArray_Approach3.java)

```java
import java.util.*;

public class Solution1122_RelativeSortArray_Approach3 {

    public int[] relativeSortArray(int[] arr1, int[] arr2) {
        int maxElement = Arrays.stream(arr1).max().orElse(0);
        int[] count = new int[maxElement + 1];

        // Count occurrences of each element
        for (int element : arr1) {
            count[element]++;
        }

        List<Integer> result = new ArrayList<>();
        // Add elements as per relative order
        for (int value : arr2) {
            while (count[value] > 0) {
                result.add(value);
                count[value]--;
            }
        }

        // Add remaining elements in ascending order
        for (int num = 0; num <= maxElement; num++) {
            while (count[num] > 0) {
                result.add(num);
                count[num]--;
            }
        }

        // Convert ArrayList to array
        return result.stream().mapToInt(Integer::intValue).toArray();
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1122_RelativeSortArray_Approach1Test.java`](../../../../../../test/java/leetcode/arrays/lc_1122_relative_sort_array/java/Solution1122_RelativeSortArray_Approach1Test.java)
- [`Solution1122_RelativeSortArray_Approach2Test.java`](../../../../../../test/java/leetcode/arrays/lc_1122_relative_sort_array/java/Solution1122_RelativeSortArray_Approach2Test.java)
- [`Solution1122_RelativeSortArray_Approach3Test.java`](../../../../../../test/java/leetcode/arrays/lc_1122_relative_sort_array/java/Solution1122_RelativeSortArray_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
