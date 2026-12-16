<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #1671 — Minimum Number of Removals to Make Mountain Array

### *Dynamic Programming · Array, Binary Search, Dynamic Programming, Greedy*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1671** | 🔴 Hard | Array, Binary Search, Dynamic Programming, Greedy | [`Solution1671_MinimumNumberOfRemovalsToMakeMountainArray_Approach1.java`](./Solution1671_MinimumNumberOfRemovalsToMakeMountainArray_Approach1.java) · [`Solution1671_MinimumNumberOfRemovalsToMakeMountainArray_Approach2.java`](./Solution1671_MinimumNumberOfRemovalsToMakeMountainArray_Approach2.java) | [Open Problem](https://leetcode.com/problems/minimum-number-of-removals-to-make-mountain-array/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You may recall that an array `arr` is a **mountain array** if and only if:

  * `arr.length >= 3`
  * There exists some index `i` (**0-indexed**) with `0 < i < arr.length - 1` such that: 
    * `arr[0] < arr[1] < ... < arr[i - 1] < arr[i]`
    * `arr[i] > arr[i + 1] > ... > arr[arr.length - 1]`



Given an integer array `nums`​​​, return _the**minimum** number of elements to remove to make _`nums _​​​_` ___a**mountain array**._

**Example 1:**
    
    
    **Input:** nums = [1,3,1]
    **Output:** 0
    **Explanation:** The array itself is a mountain array so we do not need to remove any elements.
    

**Example 2:**
    
    
    **Input:** nums = [2,1,1,5,6,2,3,1]
    **Output:** 3
    **Explanation:** One solution is to remove the elements at indices 0, 1, and 5, making the array nums = [1,5,6,3,1].
    

**Constraints:**

  * `3 <= nums.length <= 1000`
  * `1 <= nums[i] <= 10^9`
  * It is guaranteed that you can make a mountain array out of `nums`.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution1671_MinimumNumberOfRemovalsToMakeMountainArray_Approach1.java`](./Solution1671_MinimumNumberOfRemovalsToMakeMountainArray_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**\uD83C\uDF1F Access Daily LeetCode Solutions Repo :** [click here](https://github.com/withaarzoo/LeetCode-Solutions)**

---

---

**Intuition**

To solve this problem, let\u2019s think about what makes a mountain array:
1. The array has to increase to a peak and then decrease.
2. A mountain array has a single peak, meaning the sequence first strictly increases, reaches a peak, and then strictly decreases.

With this in mind, the problem becomes finding the longest subarray that can form a mountain shape and then determining the minimum number of removals required to create it. We\u2019ll use two sequences:
- **Longest Increasing Subsequence (LIS)** up to each point to form the "up" side.
- **Longest Decreasing Subsequence (LDS)** from each point to form the "down" side.

---

**Approach**

1. **Calculate LIS and LDS**:
   - **LIS**: For each element, find the length of the longest increasing subsequence up to that element.
   - **LDS**: For each element, find the length of the longest decreasing subsequence from that element.

2. **Find Maximum Mountain Length**:
   - For each potential peak (where both `LIS[i] > 1` and `LDS[i] > 1`), calculate the mountain length as `LIS[i] + LDS[i] - 1`.
   - Track the maximum mountain length we can form.

3. **Calculate Minimum Removals**:
   - Subtract the maximum mountain length from the total number of elements to get the minimum removals needed.

---

**Complexity**

- **Time Complexity**: \\(O(n^2)\\), due to the LIS and LDS calculations for each element.
- **Space Complexity**: \\(O(n)\\), for storing the LIS and LDS arrays.

---

**Step-by-Step Detailed Explanation**

1. **LIS and LDS Calculation**:
   - For each element in the array, compute the longest increasing sequence up to that point (LIS) and longest decreasing sequence from that point (LDS).

2. **Finding the Longest Mountain**:
   - A valid peak must have `LIS[i] > 1` and `LDS[i] > 1`.
   - For each valid peak, calculate the mountain length `LIS[i] + LDS[i] - 1` and track the maximum mountain length.

3. **Calculate Minimum Removals**:
   - The minimum removals required to achieve the mountain array is `n - maxMountainLength`.

---

_Explanation source: [original post](https://leetcode.com/problems/minimum-number-of-removals-to-make-mountain-array/solutions/5984530/)_

```java
import java.util.*;

public class Solution1671_MinimumNumberOfRemovalsToMakeMountainArray_Approach1 {

    public int minimumMountainRemovals(int[] nums) {
        int N = nums.length;

        int[] lisLength = new int[N];
        int[] ldsLength = new int[N];

        Arrays.fill(lisLength, 1);
        Arrays.fill(ldsLength, 1);

        // Stores the length of longest increasing subsequence that ends at i.
        for (int i = 0; i < N; i++) {
            for (int j = i - 1; j >= 0; j--) {
                if (nums[i] > nums[j]) {
                    lisLength[i] = Math.max(lisLength[i], lisLength[j] + 1);
                }
            }
        }

        // Stores the length of longest decreasing subsequence that starts at i.
        for (int i = N - 1; i >= 0; i--) {
            for (int j = i + 1; j < N; j++) {
                if (nums[i] > nums[j]) {
                    ldsLength[i] = Math.max(ldsLength[i], ldsLength[j] + 1);
                }
            }
        }

        int minRemovals = Integer.MAX_VALUE;
        for (int i = 0; i < N; i++) {
            if (lisLength[i] > 1 && ldsLength[i] > 1) {
                minRemovals = Math.min(
                    minRemovals,
                    N - lisLength[i] - ldsLength[i] + 1
                );
            }
        }

        return minRemovals;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution1671_MinimumNumberOfRemovalsToMakeMountainArray_Approach2.java`](./Solution1671_MinimumNumberOfRemovalsToMakeMountainArray_Approach2.java)

```java
import java.util.*;

public class Solution1671_MinimumNumberOfRemovalsToMakeMountainArray_Approach2 {

    private List<Integer> getLongestIncreasingSubsequenceLength(
        List<Integer> v
    ) {
        List<Integer> lisLen = new ArrayList<>(
            Collections.nCopies(v.size(), 1)
        );
        List<Integer> lis = new ArrayList<>();
        lis.add(v.get(0));

        for (int i = 1; i < v.size(); i++) {
            int index = lowerBound(lis, v.get(i));

            // Add to the list if v[i] is greater than the last element
            if (index == lis.size()) {
                lis.add(v.get(i));
            } else {
                // Replace the element at index with v[i]
                lis.set(index, v.get(i));
            }

            lisLen.set(i, lis.size());
        }

        return lisLen;
    }

    // Returns the index of the first element which is equal to or greater than target.
    private int lowerBound(List<Integer> lis, int target) {
        int left = 0, right = lis.size() - 1;
        while (left <= right) {
            int mid = left + (right - left) / 2;
            if (lis.get(mid) >= target) {
                right = mid - 1;
            } else {
                left = mid + 1;
            }
        }
        return left;
    }

    public int minimumMountainRemovals(int[] nums) {
        int N = nums.length;
        List<Integer> numsList = new ArrayList<>();
        for (int num : nums) numsList.add(num);

        List<Integer> lisLength = getLongestIncreasingSubsequenceLength(
            numsList
        );

        Collections.reverse(numsList);
        List<Integer> ldsLength = getLongestIncreasingSubsequenceLength(
            numsList
        );
        // Reverse the length array to correctly depict the length of longest decreasing subsequence for each index.
        Collections.reverse(ldsLength);

        int minRemovals = Integer.MAX_VALUE;
        for (int i = 0; i < N; i++) {
            if (lisLength.get(i) > 1 && ldsLength.get(i) > 1) {
                minRemovals = Math.min(
                    minRemovals,
                    N - lisLength.get(i) - ldsLength.get(i) + 1
                );
            }
        }

        return minRemovals;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1671_MinimumNumberOfRemovalsToMakeMountainArray_Approach1Test.java`](../../../../../../test/java/leetcode/dp/lc_1671_minimum_number_of_removals_to_make_mountain_array/java/Solution1671_MinimumNumberOfRemovalsToMakeMountainArray_Approach1Test.java)
- [`Solution1671_MinimumNumberOfRemovalsToMakeMountainArray_Approach2Test.java`](../../../../../../test/java/leetcode/dp/lc_1671_minimum_number_of_removals_to_make_mountain_array/java/Solution1671_MinimumNumberOfRemovalsToMakeMountainArray_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
