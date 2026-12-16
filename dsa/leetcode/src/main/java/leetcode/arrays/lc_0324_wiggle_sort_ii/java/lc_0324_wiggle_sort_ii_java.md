<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #324 — Wiggle Sort II

### *Arrays, Hashing & Greedy · Array, Divide and Conquer, Greedy, Sorting, Quickselect*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#324** | 🟡 Medium | Array, Divide and Conquer, Greedy, Sorting, Quickselect | [`Solution0324_WiggleSortIi.java`](./Solution0324_WiggleSortIi.java) | [Open Problem](https://leetcode.com/problems/wiggle-sort-ii/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given an integer array `nums`, reorder it such that `nums[0] < nums[1] > nums[2] < nums[3]...`.

You may assume the input array always has a valid answer.

**Example 1:**
    
    
    **Input:** nums = [1,5,1,1,6,4]
    **Output:** [1,6,1,5,1,4]
    **Explanation:** [1,4,1,5,1,6] is also accepted.
    

**Example 2:**
    
    
    **Input:** nums = [1,3,2,2,3,1]
    **Output:** [2,3,1,3,1,2]
    

**Constraints:**

  * `1 <= nums.length <= 5 * 10^4`
  * `0 <= nums[i] <= 5000`
  * It is guaranteed that there will be an answer for the given input `nums`.



**Follow Up:** Can you do it in `O(n)` time and/or **in-place** with `O(1)` extra space?

---

## ☕ Java Solutions

### 💡 Approach 1: 🔥Simple and Beginner Friendly Solution | Best | Dry Run | Line by line Explanation | Brute Force — [`Solution0324_WiggleSortIi.java`](./Solution0324_WiggleSortIi.java)

#### 📝 Explanation

**Problem**

**Wiggle Sort**

**Rearrange the array nums such that**

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
**You are given a list of numbers. You have to rearrange it so that**

**• Every number is less than the one after it,**

**• Then greater than the next one,**

**• Then less than the next, and so on…**

**Like this pattern**

**Imagine your numbers are soldiers standing in a line. You want them to look like this**

**⬇️ Short**

**⬆️ Tall**

**⬇️ Short**

**⬆️ Tall**

**⬇️ Short**

**If you arrange them properly, it automatically becomes a zig-zag or "wiggle".**

**To do this, we will**

**• Sort the soldiers by height (from shortest to tallest)**

**• Put the tallest ones at the odd positions (1st, 3rd, 5th…)**

**• Put the shortest ones at the even positions (0th, 2nd, 4th…)**

**Approach**

<!-- Describe your approach to solving the problem. -->
**Step 1: Copy the original array**

**We make a copy so we don’t mess up the original while changing values.**

**Step 2: Sort the copied array**

**Sorted list makes it easy to pick biggest and smallest numbers.**

**Step 3: Start from the biggest**

**We fill odd places (1, 3, 5...) with the biggest values.**

**Step 4: Then fill the rest**

**We fill even places (0, 2, 4...) with the remaining values.**

**Line By Line Explanation of Code**

**`.length` is an built-in function in java which calculates the total length of an array and returns it.**

**We set n to point to the last index of arr.**

**Why? Because we want to start picking the biggest elements first (they're at the end of the sorted array).**

**For example, if nums.length = 6, then n = 5.**

**• We are making a copy of the original array.**

**• Arrays.copyOf is a built-in Java function.**

**• Why make a copy? Because we want to sort it without changing the original array directly (which we’ll use to store the final result).**

**• arr now contains the same values as nums.**

**This is a buil-in function to sort an array in java. This sorts the array in ascending order.**

**• This is a `for` loop — used to repeat a task.**

**• Starts with `i = 1` (first odd index).**

**• It runs while `i` is less than the length of the array.**

**• `i += 2` means we increase i by 2 each time: it will run for i = 1, 3, 5, ...**

**• We're assigning `arr[n]` (the largest available number) to `nums[i]`.**

**• `n--` means we use the current value of `n`, then decrease `n` by 1.**

**• So we’re picking the biggest number for this index and preparing the next biggest for the next iteration.**

**• Another loop, this time starting at `i = 0` (even indices).**

**• Just like before, runs for i = 0, 2, 4, ...**

**• We use this loop to fill the even indices — with the remaining smaller values.**

**• We fill `nums[i]` (even position) with the next largest available value from arr.**

**• After this, all positions are filled.**

**Dry Run**

**Input**

**Step 1 : Copy and Sort**

**Step 2 : Fill ODD indices (1, 3, 5)**

**Step 3 : Fill EVEN indices (0, 2, 4)**

**Final Output**

**Wiggle Pattern Chcek**

**Complexity**

**- Time complexity: $$O(n log n)$$**

• Copying array: $$O(n)$$
• Sorting array: $$O(n log n)$$
• Two loops to fill values: $$O(n)$$
• Total Time Complexity: $$O(n log n)$$

<!-- Add your time complexity here, e.g. $$O(n)$$ -->

**- Space complexity:$$O(n)$$**

• Extra array (arr) of size n: $$O(n)$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/wiggle-sort-ii/solutions/6956714/)_

```java
import java.util.*;

public class Solution0324_WiggleSortIi {
    public void wiggleSort(int[] nums) {
        int n = nums.length-1;
        int[] arr = Arrays.copyOf(nums,nums.length);
        Arrays.sort(arr);
        for(int i=1;i<nums.length;i+=2){
            nums[i]=arr[n--];
        }
        for(int i=0;i<nums.length;i+=2){
            nums[i]=arr[n--];
        }

    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0324_WiggleSortIiTest.java`](../../../../../../test/java/leetcode/arrays/lc_0324_wiggle_sort_ii/java/Solution0324_WiggleSortIiTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
