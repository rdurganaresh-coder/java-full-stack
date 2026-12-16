<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #1051 — Height Checker

### *Arrays, Hashing & Greedy · Array, Sorting, Counting Sort, Bubble Sort*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1051** | 🟢 Easy | Array, Sorting, Counting Sort, Bubble Sort | [`Solution1051_HeightChecker_Approach1.java`](./Solution1051_HeightChecker_Approach1.java) · [`Solution1051_HeightChecker_Approach2.java`](./Solution1051_HeightChecker_Approach2.java) · [`Solution1051_HeightChecker_Approach3.java`](./Solution1051_HeightChecker_Approach3.java) | [Open Problem](https://leetcode.com/problems/height-checker/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

A school is trying to take an annual photo of all the students. The students are asked to stand in a single file line in **non-decreasing order** by height. Let this ordering be represented by the integer array `expected` where `expected[i]` is the expected height of the `i^th` student in line.

You are given an integer array `heights` representing the **current order** that the students are standing in. Each `heights[i]` is the height of the `i^th` student in line (**0-indexed**).

Return _the**number of indices** where _`heights[i] != expected[i]`.

**Example 1:**
    
    
    **Input:** heights = [1,1,4,2,1,3]
    **Output:** 3
    **Explanation:** 
    heights:  [1,1,_4_ ,2,_1_ ,_3_]
    expected: [1,1,_1_ ,2,_3_ ,_4_]
    Indices 2, 4, and 5 do not match.
    

**Example 2:**
    
    
    **Input:** heights = [5,1,2,3,4]
    **Output:** 5
    **Explanation:**
    heights:  [_5_ ,_1_ ,_2_ ,_3_ ,_4_]
    expected: [_1_ ,_2_ ,_3_ ,_4_ ,_5_]
    All indices do not match.
    

**Example 3:**
    
    
    **Input:** heights = [1,2,3,4,5]
    **Output:** 0
    **Explanation:**
    heights:  [1,2,3,4,5]
    expected: [1,2,3,4,5]
    All indices match.
    

**Constraints:**

  * `1 <= heights.length <= 100`
  * `1 <= heights[i] <= 100`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution1051_HeightChecker_Approach1.java`](./Solution1051_HeightChecker_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
The problem is to find the number of students who are not in their correct positions in a line based on their heights. This is achieved by comparing the actual order of students with the order they would be in if they were sorted by height.
**Approach**

<!-- Describe your approach to solving the problem. -->
- **Create a Copy of the Original Array**: Create a copy of the original array to maintain the original order of students.
- **Sort the Copy**: Sort the copy of the array in ascending order based on the heights.
- **Compare the Original and Sorted Arrays**: Iterate through both arrays and count the number of students who are not in their correct positions.
**Complexity**

- Time complexity:O(n log n)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:O(n)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/height-checker/solutions/5286562/)_

```java
import java.util.*;

public class Solution1051_HeightChecker_Approach1 {

    // Function to perform bubble sort on the input array.
    private void bubbleSort(int[] arr) {
        int n = arr.length;
        // Loop through the array for bubble sort passes.
        for (int i = 0; i < n - 1; ++i) {
            // Inner loop to compare and swap elements.
            for (int j = 0; j < n - i - 1; ++j) {
                // Compare and swap if elements are in the wrong order.
                if (arr[j] > arr[j + 1]) {
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }
    }

    public int heightChecker(int[] heights) {
        // Sort the array using bubble sort.
        int[] sortedHeights = heights.clone();
        bubbleSort(sortedHeights);

        int count = 0;
        // Loop through the original and sorted arrays.
        for (int i = 0; i < sortedHeights.length; ++i) {
            // Increment count if elements at the same index differ.
            if (heights[i] != sortedHeights[i]) {
                count += 1;
            }
        }
        // Return the total count of differing elements.
        return count;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution1051_HeightChecker_Approach2.java`](./Solution1051_HeightChecker_Approach2.java)

```java
import java.util.*;

public class Solution1051_HeightChecker_Approach2 {

    // Function to merge two sub-arrays in sorted order.
    private void merge(int[] arr, int left, int mid, int right, int[] tempArr) {
        // Calculate the start and sizes of two halves.
        int start1 = left;
        int start2 = mid + 1;
        int n1 = mid - left + 1;
        int n2 = right - mid;

        // Copy elements of both halves into a temporary array.
        for (int i = 0; i < n1; i++) {
            tempArr[start1 + i] = arr[start1 + i];
        }
        for (int i = 0; i < n2; i++) {
            tempArr[start2 + i] = arr[start2 + i];
        }

        // Merge the sub-arrays in 'tempArr' back into the original array 'arr' in
        // sorted order.
        int i = 0, j = 0, k = left;
        while (i < n1 && j < n2) {
            if (tempArr[start1 + i] <= tempArr[start2 + j]) {
                arr[k] = tempArr[start1 + i];
                i += 1;
            } else {
                arr[k] = tempArr[start2 + j];
                j += 1;
            }
            k += 1;
        }

        // Copy remaining elements
        while (i < n1) {
            arr[k] = tempArr[start1 + i];
            i += 1;
            k += 1;
        }
        while (j < n2) {
            arr[k] = tempArr[start2 + j];
            j += 1;
            k += 1;
        }
    }

    // Recursive function to sort an array using merge sort.
    private void mergeSort(int[] arr, int left, int right, int[] tempArr) {
        if (left >= right) {
            return;
        }
        int mid = (left + right) / 2;
        // Sort first and second halves recursively.
        mergeSort(arr, left, mid, tempArr);
        mergeSort(arr, mid + 1, right, tempArr);
        // Merge the sorted halves.
        merge(arr, left, mid, right, tempArr);
    }

    public int heightChecker(int[] heights) {
        // Sort the array using merge sort.
        int[] sortedHeights = heights.clone();
        int[] tempArray = new int[heights.length];
        mergeSort(sortedHeights, 0, sortedHeights.length - 1, tempArray);

        int count = 0;
        // Loop through the original and sorted arrays.
        for (int i = 0; i < sortedHeights.length; ++i) {
            // Increment count if elements at the same index differ.
            if (heights[i] != sortedHeights[i]) {
                count += 1;
            }
        }
        // Return the total count of differing elements.
        return count;
    }
}
```

### 💡 Approach 3: Official Editorial #3 — [`Solution1051_HeightChecker_Approach3.java`](./Solution1051_HeightChecker_Approach3.java)

```java
import java.util.*;

public class Solution1051_HeightChecker_Approach3 {

    // Function to max heapify a subtree (in top-down order) rooted at index i.
    private void heapify(int[] arr, int n, int i) {
        // Initialize largest as root 'i'.
        int largest = i;
        int left = 2 * i + 1;
        int right = 2 * i + 2;

        // If the left child is larger than the root.
        if (left < n && arr[left] > arr[largest]) {
            largest = left;
        }

        // If the right child is larger than the largest so far.
        if (right < n && arr[right] > arr[largest]) {
            largest = right;
        }

        // If largest is not root swap root with the largest element
        // Recursively heapify the affected sub-tree (i.e. move down).
        if (largest != i) {
            int swap = arr[i];
            arr[i] = arr[largest];
            arr[largest] = swap;
            heapify(arr, n, largest);
        }
    }

    private void heapSort(int[] arr) {
        int n = arr.length;
        // Build heap; heapify all elements except leaf nodes, in bottom-up order.
        for (int i = n / 2 - 1; i >= 0; i--) {
            heapify(arr, n, i);
        }

        // Traverse elements one by one, to move the current root to the end, and
        for (int i = n - 1; i >= 0; i--) {
            int swap = arr[0];
            arr[0] = arr[i];
            arr[i] = swap;
            // call max heapify on the reduced array.
            heapify(arr, i, 0);
        }
    }

    public int heightChecker(int[] heights) {
        // Sort the array using heap sort.
        int[] sortedHeights = heights.clone();
        heapSort(sortedHeights);

        int count = 0;
        // Loop through the original and sorted arrays.
        for (int i = 0; i < sortedHeights.length; ++i) {
            // Increment count if elements at the same index differ.
            if (heights[i] != sortedHeights[i]) {
                count += 1;
            }
        }
        // Return the total count of differing elements.
        return count;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1051_HeightChecker_Approach1Test.java`](../../../../../../test/java/leetcode/arrays/lc_1051_height_checker/java/Solution1051_HeightChecker_Approach1Test.java)
- [`Solution1051_HeightChecker_Approach2Test.java`](../../../../../../test/java/leetcode/arrays/lc_1051_height_checker/java/Solution1051_HeightChecker_Approach2Test.java)
- [`Solution1051_HeightChecker_Approach3Test.java`](../../../../../../test/java/leetcode/arrays/lc_1051_height_checker/java/Solution1051_HeightChecker_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
