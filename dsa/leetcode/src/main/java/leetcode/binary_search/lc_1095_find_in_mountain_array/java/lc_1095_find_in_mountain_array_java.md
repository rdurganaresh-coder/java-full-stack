<a id="top"></a>

[← Back to Binary Search](../../README.md)

<div align="center">

# 🧩 #1095 — Find in Mountain Array

### *Binary Search · Array, Binary Search, Interactive, Ternary Search*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1095** | 🔴 Hard | Array, Binary Search, Interactive, Ternary Search | [`Solution1095_FindInMountainArray_Approach1.java`](./Solution1095_FindInMountainArray_Approach1.java) · [`Solution1095_FindInMountainArray_Approach2.java`](./Solution1095_FindInMountainArray_Approach2.java) · [`Solution1095_FindInMountainArray_Approach3.java`](./Solution1095_FindInMountainArray_Approach3.java) | [Open Problem](https://leetcode.com/problems/find-in-mountain-array/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

_(This problem is an**interactive problem**.)_

You may recall that an array `arr` is a **mountain array** if and only if:

  * `arr.length >= 3`
  * There exists some `i` with `0 < i < arr.length - 1` such that: 
    * `arr[0] < arr[1] < ... < arr[i - 1] < arr[i]`
    * `arr[i] > arr[i + 1] > ... > arr[arr.length - 1]`



Given a mountain array `mountainArr`, return the **minimum** `index` such that `mountainArr.get(index) == target`. If such an `index` does not exist, return `-1`.

**You cannot access the mountain array directly.** You may only access the array using a `MountainArray` interface:

  * `MountainArray.get(k)` returns the element of the array at index `k` (0-indexed).
  * `MountainArray.length()` returns the length of the array.



Submissions making more than `100` calls to `MountainArray.get` will be judged _Wrong Answer_. Also, any solutions that attempt to circumvent the judge will result in disqualification.

**Example 1:**
    
    
    **Input:** mountainArr = [1,2,3,4,5,3,1], target = 3
    **Output:** 2
    **Explanation:** 3 exists in the array, at index=2 and index=5. Return the minimum index, which is 2.

**Example 2:**
    
    
    **Input:** mountainArr = [0,1,2,4,2,1], target = 3
    **Output:** -1
    **Explanation:** 3 does not exist in the array, so we return -1.
    

**Constraints:**

  * `3 <= mountainArr.length() <= 10^4`
  * `0 <= target <= 10^9`
  * `0 <= mountainArr.get(index) <= 10^9`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution1095_FindInMountainArray_Approach1.java`](./Solution1095_FindInMountainArray_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Porblem Description**

The problem requires **finding** the **minimum** index in a `mountain array` where a given `target` is located.

- A mountain array is defined as an array that satisfies the conditions:
    - The array has a length **greater** than or **equal** to `3`.
    - There exists an index `i` `(0 < i < arr.length - 1)` such that elements from index `0` up to `i` are in strictly **increasing** order, and elements from index `i` onwards are in strictly **decreasing** order.

The **task** is to return the **index** of the **target** element in the mountain array using the given `MountainArray` interface. If the target is not present, return `-1`.
The solution should not make more than `100` calls to `MountainArray`.get.

- **Constraints:**
    - `3 <= mountain_arr.length() <= 10e4`
    - `0 <= target <= 10e9`
    - `0 <= mountain_arr.get(index) <= 10e9`
    - `Maximum No of calls to MountainArray <= 100`

---

**Intuition**

Hi there, Friends. \uD83D\uDE03

Let\'s take a look at today\'s problem.\uD83D\uDC40
We have a mountain array and we must find the minimum index of element `target` in it or return `-1` or it doesn\'t exist.\uD83E\uDD14
As we know, that mountain array consists of two **parts**: **Increasing** part and **decreasing** part and the **shared** element between them is called the `peak`.

The **first** thing that can pop into mind \uD83C\uDF7F is why not to use **linear search**?\uD83E\uDD14
That\'s the first thing popped into my mind \uD83D\uDE05 since it was the easiest solution.
but **Unfotunately**, we are **limited** by number of calls we can make to the `MountainArray` API which is maximum `100` calls and the size of the array can reach $10^4$.
So, **linear search** is invalid solution.\uD83D\uDE14\uD83D\uDE14

Sadly, We are left only with **logarithmic operations**.\uD83E\uDD28
How can we use logarithmic operation to solve our problem?
I will pretend that I didn\'t say the solution in the title.\uD83D\uDE02

Let\'s look at some **features** of the mountain array:

What can we see?
We can see that the mountain array consists of two **smaller** array and each of them is **sorted** array.\uD83E\uDD2F

The **sorting** property is very **important**, how can we make use of it?\uD83E\uDD14
of course **Binary Search**, the hero of our day.\uD83E\uDDB8\u200D\u2642\uFE0F

**Binary Search** is a logarithmic algorithm in O(log(N)) operations.
How can we use **Binary Search**?
First, We need to know the boundaries of our two **sorted** array. By finding the peak element by using **Binary Search**. So we are sure that the elements before it are **sorted** and the elements after it are **sorted**.\uD83E\uDD2F

What next\u2753
Since, we are required to find the **minimum** index if the element exists so we will search the first part of the array using **Binary Search** then the second part also using **Binary Search**.
But the **Binary Search** for the second part is reversed **Binary Search** which means that we will move opposite of our regular directions.

But what if we didn\'t find our element after all?\uD83E\uDD14
Then simply, it doesn\'t exist in our array and we will return `-1`.

But we are limited with `100` calls to the API, can this work?
- Let\'s compute the **number** of calls:
    - **Finding** the `peak` in `log(N)`: $log(10^4)$ = `14`.
    - **Searching** the **first** part in `log(N)`: $log(10^4)$ = `14`.
    - **Searching** the **second** part in `log(N)`: $log(10^4)$ = `14`.

Our total calls to the API if we have an array of  size $10^4$ are `14 * 3 = 42` calls which are far less than `100` calls. so we are sure that our approach is a valid one.\u270C

And this is the solution for our today\'S problem I hope that you understood it\uD83D\uDE80\uD83D\uDE80

---

**Approach**

1. Using a **binary search** `findPeakIndex` to locate the peak index of the mountain array.
2. Perform a **binary search** for the target in the increasing part of the mountain array `from index 0 to the peak index`.
    - Use the `binarySearch` method with the `reversed` parameter set to `false`.
    - If the target is **found** in the **increasing** part, return the `index`.
3. If the target is **not found** in the **increasing** part, perform a **binary search** for the target in the **decreasing** part of the mountain array `from the peak index to the end`.
    - Use the `binarySearch` method with the `reversed` parameter set to `true`.
    - If the target is **found** in the **decreasing** part, return the **index**.
4. If the target is **not found** in **either** part of the array, return `-1` to indicate the **absence** of the target.

**Complexity**

- **Time complexity:** $O(log(N))$
Since we are performing binary search three times: one time to find the peak, another time to find the target in increasing part and last time to find it in decreasing part.
This cost us `(3 * log(N))` which is `O(log(N))`.
where `N` is the size of Mountain Array.
- **Space complexity:** $O(1)$
Since we are using only constant variables and not using anyother data structures.

---

_Explanation source: [original post](https://leetcode.com/problems/find-in-mountain-array/solutions/4159000/)_

```java
import java.util.*;

public class Solution1095_FindInMountainArray_Approach1 {
    public int findInMountainArray(int target, MountainArray mountainArr) {
        // Save the length of the mountain array
        int length = mountainArr.length();

        // 1. Find the index of the peak element
        int low = 1;
        int high = length - 2;
        while (low != high) {
            int testIndex = (low + high) / 2;
            if (mountainArr.get(testIndex) < mountainArr.get(testIndex + 1)) {
                low = testIndex + 1;
            } else {
                high = testIndex;
            }
        }
        int peakIndex = low;

        // 2. Search in the strictly increasing part of the array
        low = 0;
        high = peakIndex;
        while (low != high) {
            int testIndex = (low + high) / 2;
            if (mountainArr.get(testIndex) < target) {
                low = testIndex + 1;
            } else {
                high = testIndex;
            }
        }
        // Check if the target is present in the strictly increasing part
        if (mountainArr.get(low) == target) {
            return low;
        }

        // 3. Otherwise, search in the strictly decreasing part
        low = peakIndex + 1;
        high = length - 1;
        while (low != high) {
            int testIndex = (low + high) / 2;
            if (mountainArr.get(testIndex) > target) {
                low = testIndex + 1;
            } else {
                high = testIndex;
            }
        }
        // Check if the target is present in the strictly decreasing part
        if (mountainArr.get(low) == target) {
            return low;
        }

        // Target is not present in the mountain array
        return -1;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution1095_FindInMountainArray_Approach2.java`](./Solution1095_FindInMountainArray_Approach2.java)

```java
import java.util.*;

public class Solution1095_FindInMountainArray_Approach2 {
    public int findInMountainArray(int target, MountainArray mountainArr) {
        // Save the length of the mountain array
        int length = mountainArr.length();

        // Initialize the cache
        Map<Integer, Integer> cache = new HashMap<>();

        // 1. Find the index of the peak element
        int low = 1;
        int high = length - 2;
        while (low != high) {
            int testIndex = (low + high) >> 1;

            int curr;
            if (cache.containsKey(testIndex)) {
                curr = cache.get(testIndex);
            } else {
                curr = mountainArr.get(testIndex);
                cache.put(testIndex, curr);
            }

            int next;
            if (cache.containsKey(testIndex + 1)) {
                next = cache.get(testIndex + 1);
            } else {
                next = mountainArr.get(testIndex + 1);
                cache.put(testIndex + 1, next);
            }

            if (curr < next) {
                if (curr == target) {
                    return testIndex;
                }
                if (next == target) {
                    return testIndex + 1;
                }
                low = testIndex + 1;
            } else {
                high = testIndex;
            }
        }

        int peakIndex = low;

        // 2. Search in the strictly increasing part of the array
        // If found, will be returned in the loop itself.
        low = 0;
        high = peakIndex;
        while (low <= high) {
            int testIndex = (low + high) >> 1;

            int curr;
            if (cache.containsKey(testIndex)) {
                curr = cache.get(testIndex);
            } else {
                curr = mountainArr.get(testIndex);
            }
                
            if (curr == target) {
                return testIndex;
            } else if (curr < target) {
                low = testIndex + 1;
            } else {
                high = testIndex - 1;
            }
        }

        // 3. Search in the strictly decreasing part of the array
        // If found, will be returned in the loop itself.
        low = peakIndex + 1;
        high = length - 1;
        while (low <= high) {
            int testIndex = (low + high) >> 1;

            int curr;
            if (cache.containsKey(testIndex)) {
                curr = cache.get(testIndex);
            } else {
                curr = mountainArr.get(testIndex);
            }
                
            if (curr == target) {
                return testIndex;
            } else if (curr > target) {
                low = testIndex + 1;
            } else {
                high = testIndex - 1;
            }
        }

        // Target is not present in the mountain array
        return -1;        
    }
}
```

### 💡 Approach 3: Official Editorial #3 — [`Solution1095_FindInMountainArray_Approach3.java`](./Solution1095_FindInMountainArray_Approach3.java)

```java
import java.util.*;

public class Solution1095_FindInMountainArray_Approach3 {
    public int findInMountainArray(int target, MountainArray mountainArr) {
        // Save the length of the mountain array
        int length = mountainArr.length();

        // 1. Find the index of the peak element
        int low = 1;
        int high = length - 2;
        while (low != high) {
            int testIndex = (low + high) >> 1;
            int curr = mountainArr.get(testIndex);
            int next = mountainArr.get(testIndex + 1);
            
            if (curr < next) {
                if (curr == target) {
                    return testIndex;
                }
                if (next == target) {
                    return testIndex + 1;
                }
                low = testIndex + 1;
            } else {
                high = testIndex;
            }
        }
        int peakIndex = low;

        // 2. Search in the strictly increasing part of the array
        // If found, will be returned in the loop itself.
        low = 0;
        high = peakIndex;
        while (low <= high) {
            int testIndex = (low + high) >> 1;
            int curr = mountainArr.get(testIndex);
                
            if (curr == target) {
                return testIndex;
            } else if (curr < target) {
                low = testIndex + 1;
            } else {
                high = testIndex - 1;
            }
        }

        // 3. Search in the strictly decreasing part of the array
        // If found, will be returned in the loop itself.
        low = peakIndex + 1;
        high = length - 1;
        while (low <= high) {
            int testIndex = (low + high) >> 1;
            int curr = mountainArr.get(testIndex);
                
            if (curr == target) {
                return testIndex;
            } else if (curr > target) {
                low = testIndex + 1;
            } else {
                high = testIndex - 1;
            }
        }

        // Target is not present in the mountain array
        return -1;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1095_FindInMountainArray_Approach1Test.java`](../../../../../../test/java/leetcode/binary_search/lc_1095_find_in_mountain_array/java/Solution1095_FindInMountainArray_Approach1Test.java)
- [`Solution1095_FindInMountainArray_Approach2Test.java`](../../../../../../test/java/leetcode/binary_search/lc_1095_find_in_mountain_array/java/Solution1095_FindInMountainArray_Approach2Test.java)
- [`Solution1095_FindInMountainArray_Approach3Test.java`](../../../../../../test/java/leetcode/binary_search/lc_1095_find_in_mountain_array/java/Solution1095_FindInMountainArray_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
