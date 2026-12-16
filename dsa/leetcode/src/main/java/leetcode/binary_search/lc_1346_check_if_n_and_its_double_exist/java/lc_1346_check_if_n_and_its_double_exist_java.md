<a id="top"></a>

[← Back to Binary Search](../../README.md)

<div align="center">

# 🧩 #1346 — Check If N and Its Double Exist

### *Binary Search · Array, Hash Table, Two Pointers, Binary Search, Sorting*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1346** | 🟢 Easy | Array, Hash Table, Two Pointers, Binary Search, Sorting | [`Solution1346_CheckIfNAndItsDoubleExist_Approach1.java`](./Solution1346_CheckIfNAndItsDoubleExist_Approach1.java) · [`Solution1346_CheckIfNAndItsDoubleExist_Approach2.java`](./Solution1346_CheckIfNAndItsDoubleExist_Approach2.java) · [`Solution1346_CheckIfNAndItsDoubleExist_Approach3.java`](./Solution1346_CheckIfNAndItsDoubleExist_Approach3.java) | [Open Problem](https://leetcode.com/problems/check-if-n-and-its-double-exist/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given an array `arr` of integers, check if there exist two indices `i` and `j` such that :

  * `i != j`
  * `0 <= i, j < arr.length`
  * `arr[i] == 2 * arr[j]`



**Example 1:**
    
    
    **Input:** arr = [10,2,5,3]
    **Output:** true
    **Explanation:** For i = 0 and j = 2, arr[i] == 10 == 2 * 5 == 2 * arr[j]
    

**Example 2:**
    
    
    **Input:** arr = [3,1,7,11]
    **Output:** false
    **Explanation:** There is no i and j that satisfy the conditions.
    

**Constraints:**

  * `2 <= arr.length <= 500`
  * `-10^3 <= arr[i] <= 10^3`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution1346_CheckIfNAndItsDoubleExist_Approach1.java`](./Solution1346_CheckIfNAndItsDoubleExist_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Please Upvote** :D**

**1. Brute force approach**

**2. Binary Search**

**3. Using HashMap**

**4. Using HashSet**

_Explanation source: [original post](https://leetcode.com/problems/check-if-n-and-its-double-exist/solutions/2723608/)_

```java
import java.util.*;

public class Solution1346_CheckIfNAndItsDoubleExist_Approach1 {

    public boolean checkIfExist(int[] arr) {
        // Step 1: Iterate through all pairs of indices
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr.length; j++) {
                // Step 2: Check the conditions
                if (i != j && arr[i] == 2 * arr[j]) {
                    return true;
                }
            }
        }
        // No valid pair found
        return false;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution1346_CheckIfNAndItsDoubleExist_Approach2.java`](./Solution1346_CheckIfNAndItsDoubleExist_Approach2.java)

```java
import java.util.*;

public class Solution1346_CheckIfNAndItsDoubleExist_Approach2 {

    public boolean checkIfExist(int[] arr) {
        Set<Integer> seen = new HashSet<>();

        for (int num : arr) {
            // Check if 2 * num or num / 2 exists in the set
            if (
                seen.contains(2 * num) ||
                (num % 2 == 0 && seen.contains(num / 2))
            ) {
                return true;
            }
            // Add the current number to the set
            seen.add(num);
        }
        // No valid pair found
        return false;
    }
}
```

### 💡 Approach 3: Official Editorial #3 — [`Solution1346_CheckIfNAndItsDoubleExist_Approach3.java`](./Solution1346_CheckIfNAndItsDoubleExist_Approach3.java)

```java
import java.util.*;

public class Solution1346_CheckIfNAndItsDoubleExist_Approach3 {

    public boolean checkIfExist(int[] arr) {
        // Step 1: Sort the array
        Arrays.sort(arr);

        for (int i = 0; i < arr.length; i++) {
            // Step 2: Calculate the target (double of current number)
            int target = 2 * arr[i];
            // Step 3: Custom binary search for the target
            int index = customBinarySearch(arr, target);
            // If the target exists and is not the same index
            if (index >= 0 && index != i) {
                return true;
            }
        }
        // No valid pair found
        return false;
    }

    //Implementation of binary search
    private int customBinarySearch(int[] arr, int target) {
        int left = 0;
        int right = arr.length - 1;

        while (left <= right) {
            // Avoid potential overflow
            int mid = left + (right - left) / 2;

            if (arr[mid] == target) {
                return mid;
            } else if (arr[mid] < target) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }

        return -1; // Target not found
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1346_CheckIfNAndItsDoubleExist_Approach1Test.java`](../../../../../../test/java/leetcode/binary_search/lc_1346_check_if_n_and_its_double_exist/java/Solution1346_CheckIfNAndItsDoubleExist_Approach1Test.java)
- [`Solution1346_CheckIfNAndItsDoubleExist_Approach2Test.java`](../../../../../../test/java/leetcode/binary_search/lc_1346_check_if_n_and_its_double_exist/java/Solution1346_CheckIfNAndItsDoubleExist_Approach2Test.java)
- [`Solution1346_CheckIfNAndItsDoubleExist_Approach3Test.java`](../../../../../../test/java/leetcode/binary_search/lc_1346_check_if_n_and_its_double_exist/java/Solution1346_CheckIfNAndItsDoubleExist_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
