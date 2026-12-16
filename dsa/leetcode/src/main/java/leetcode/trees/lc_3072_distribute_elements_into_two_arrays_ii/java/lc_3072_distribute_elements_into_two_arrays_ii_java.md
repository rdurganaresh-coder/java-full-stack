<a id="top"></a>

[← Back to Trees & Tries](../../README.md)

<div align="center">

# 🧩 #3072 — Distribute Elements Into Two Arrays II

### *Trees & Tries · Array, Binary Indexed Tree, Segment Tree, Simulation*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3072** | 🔴 Hard | Array, Binary Indexed Tree, Segment Tree, Simulation | [`Solution3072_DistributeElementsIntoTwoArraysIi.java`](./Solution3072_DistributeElementsIntoTwoArraysIi.java) | [Open Problem](https://leetcode.com/problems/distribute-elements-into-two-arrays-ii/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a **1-indexed** array of integers `nums` of length `n`.

We define a function `greaterCount` such that `greaterCount(arr, val)` returns the number of elements in `arr` that are **strictly greater** than `val`.

You need to distribute all the elements of `nums` between two arrays `arr1` and `arr2` using `n` operations. In the first operation, append `nums[1]` to `arr1`. In the second operation, append `nums[2]` to `arr2`. Afterwards, in the `i^th` operation:

  * If `greaterCount(arr1, nums[i]) > greaterCount(arr2, nums[i])`, append `nums[i]` to `arr1`.
  * If `greaterCount(arr1, nums[i]) < greaterCount(arr2, nums[i])`, append `nums[i]` to `arr2`.
  * If `greaterCount(arr1, nums[i]) == greaterCount(arr2, nums[i])`, append `nums[i]` to the array with a **lesser** number of elements.
  * If there is still a tie, append `nums[i]` to `arr1`.



The array `result` is formed by concatenating the arrays `arr1` and `arr2`. For example, if `arr1 == [1,2,3]` and `arr2 == [4,5,6]`, then `result = [1,2,3,4,5,6]`.

Return _the integer array_ `result`.

**Example 1:**
    
    
    **Input:** nums = [2,1,3,3]
    **Output:** [2,3,1,3]
    **Explanation:** After the first 2 operations, arr1 = [2] and arr2 = [1].
    In the 3^rd operation, the number of elements greater than 3 is zero in both arrays. Also, the lengths are equal, hence, append nums[3] to arr1.
    In the 4^th operation, the number of elements greater than 3 is zero in both arrays. As the length of arr2 is lesser, hence, append nums[4] to arr2.
    After 4 operations, arr1 = [2,3] and arr2 = [1,3].
    Hence, the array result formed by concatenation is [2,3,1,3].
    

**Example 2:**
    
    
    **Input:** nums = [5,14,3,1,2]
    **Output:** [5,3,1,2,14]
    **Explanation:** After the first 2 operations, arr1 = [5] and arr2 = [14].
    In the 3^rd operation, the number of elements greater than 3 is one in both arrays. Also, the lengths are equal, hence, append nums[3] to arr1.
    In the 4^th operation, the number of elements greater than 1 is greater in arr1 than arr2 (2 > 1). Hence, append nums[4] to arr1.
    In the 5^th operation, the number of elements greater than 2 is greater in arr1 than arr2 (2 > 1). Hence, append nums[5] to arr1.
    After 5 operations, arr1 = [5,3,1,2] and arr2 = [14].
    Hence, the array result formed by concatenation is [5,3,1,2,14].
    

**Example 3:**
    
    
    **Input:** nums = [3,3,3,3]
    **Output:** [3,3,3,3]
    **Explanation:** At the end of 4 operations, arr1 = [3,3] and arr2 = [3,3].
    Hence, the array result formed by concatenation is [3,3,3,3].
    

**Constraints:**

  * `3 <= n <= 10^5`
  * `1 <= nums[i] <= 10^9`

---

## ☕ Java Solutions

### 💡 Approach 1: 👉 Construct the Result Array | Animation + Visualization | Binary Search | Sorting — [`Solution3072_DistributeElementsIntoTwoArraysIi.java`](./Solution3072_DistributeElementsIntoTwoArraysIi.java)

#### 📝 Explanation

---

**Steps**

1. Create two arrays `arr1` and `arr2`.
2. Put `nums[0]` into `arr1` and `nums[1]` into `arr2`.
3. Create `sorted1` and `sorted2` to keep sorted versions of both arrays.
4. For every element from index `2`:
   - Find how many elements in `sorted1` are greater than `nums[i]`.
   - Find how many elements in `sorted2` are greater than `nums[i]`.
5. Use **Upper Bound Binary Search** to find the first element greater than `nums[i]`.
6. If `greater1 > greater2`, add the element to `arr1`.
7. If `greater2 > greater1`, add the element to `arr2`.
8. If both counts are equal:
   - Add the element to the array with smaller size.
   - If both sizes are equal, add it to `arr1`.
9. Insert the element into the corresponding sorted array.
10. Finally, copy all elements of `arr1` followed by all elements of `arr2` into the result.

**Complexity**

- Time complexity: **O(n²)** because inserting into an `ArrayList` can take O(n).
- Space complexity: **O(n)**

_Explanation source: [original post](https://leetcode.com/problems/distribute-elements-into-two-arrays-ii/solutions/8471650/)_

```java
import java.util.*;

public class Solution3072_DistributeElementsIntoTwoArraysIi {

    public int upperBound(List<Integer> arr, int target) {

        int left = 0;
        int right = arr.size();

        while (left < right) {

            int mid = left + (right - left) / 2;

            if (arr.get(mid) <= target) {
                left = mid + 1;
            } 
            else {
                right = mid;
            }
        }

        return left;
    }

    public int[] resultArray(int[] nums) {

        List<Integer> arr1 = new ArrayList<>();
        List<Integer> arr2 = new ArrayList<>();

        // Sorted versions used for binary search
        List<Integer> sorted1 = new ArrayList<>();
        List<Integer> sorted2 = new ArrayList<>();

        arr1.add(nums[0]);
        arr2.add(nums[1]);

        sorted1.add(nums[0]);
        sorted2.add(nums[1]);

        for (int i = 2; i < nums.length; i++) {

            int greater1 =
                sorted1.size() - upperBound(sorted1, nums[i]);

            int greater2 =
                sorted2.size() - upperBound(sorted2, nums[i]);

            if (greater1 > greater2) {

                arr1.add(nums[i]);

                int pos = upperBound(sorted1, nums[i]);
                sorted1.add(pos, nums[i]);

            } 
            else if (greater2 > greater1) {

                arr2.add(nums[i]);

                int pos = upperBound(sorted2, nums[i]);
                sorted2.add(pos, nums[i]);

            } 
            else {

                if (arr1.size() <= arr2.size()) {

                    arr1.add(nums[i]);

                    int pos = upperBound(sorted1, nums[i]);
                    sorted1.add(pos, nums[i]);

                } 
                else {

                    arr2.add(nums[i]);

                    int pos = upperBound(sorted2, nums[i]);
                    sorted2.add(pos, nums[i]);
                }
            }
        }

        int[] result = new int[nums.length];

        int index = 0;

        for (int num : arr1) {
            result[index++] = num;
        }

        for (int num : arr2) {
            result[index++] = num;
        }

        return result;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3072_DistributeElementsIntoTwoArraysIiTest.java`](../../../../../../test/java/leetcode/trees/lc_3072_distribute_elements_into_two_arrays_ii/java/Solution3072_DistributeElementsIntoTwoArraysIiTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
