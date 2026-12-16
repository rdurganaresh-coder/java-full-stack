<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #41 — First Missing Positive

### *Arrays, Hashing & Greedy · Array, Hash Table*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#41** | 🔴 Hard | Array, Hash Table | [`Solution0041_FirstMissingPositive_Approach1.java`](./Solution0041_FirstMissingPositive_Approach1.java) · [`Solution0041_FirstMissingPositive_Approach2.java`](./Solution0041_FirstMissingPositive_Approach2.java) · [`Solution0041_FirstMissingPositive_Approach3.java`](./Solution0041_FirstMissingPositive_Approach3.java) | [Open Problem](https://leetcode.com/problems/first-missing-positive/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given an unsorted integer array `nums`. Return the _smallest positive integer_ that is _not present_ in `nums`.

You must implement an algorithm that runs in `O(n)` time and uses `O(1)` auxiliary space.

**Example 1:**
    
    
    **Input:** nums = [1,2,0]
    **Output:** 3
    **Explanation:** The numbers in the range [1,2] are all in the array.
    

**Example 2:**
    
    
    **Input:** nums = [3,4,-1,1]
    **Output:** 2
    **Explanation:** 1 is in the array but 2 is missing.
    

**Example 3:**
    
    
    **Input:** nums = [7,8,9,11,12]
    **Output:** 1
    **Explanation:** The smallest positive integer 1 is missing.
    

**Constraints:**

  * `1 <= nums.length <= 10^5`
  * `-2^31 <= nums[i] <= 2^31 - 1`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution0041_FirstMissingPositive_Approach1.java`](./Solution0041_FirstMissingPositive_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Intuition**

Use index to count numbers.

**Solution Video**

**⭐️⭐️ Don't forget to subscribe to my channel! ⭐️⭐️**

Thank you for your support!

---

I think it's good idea to have multiple solutions even if some solutions don't meet LeetCode requirements. The solutions should be useful for real interviews. Solution 2 meets the requirements.

**Solution 1 - Sorting**

**Conceptual Approach to Finding the First Missing Positive Integer**

When tasked with identifying the first missing positive integer in an unsorted array, a straightforward solution often lies in leveraging the inherent properties of the integers themselves. The key idea here is to focus on the smallest positive integer that the array is missing, rather than getting bogged down by extraneous details like negative numbers or numbers larger than the array's length.

Let's explore this approach using the input `[3, 4, -1, 1]`.

**Filtering and Sorting**

The first step is to filter out all non-positive numbers. These numbers are irrelevant for the task because we're only concerned with the smallest missing positive integer. After filtering, our array becomes `[3, 4, 1]`.

Once we have the relevant positive numbers, we sort the array to simplify the process of identifying the missing integer. After sorting, the array becomes `[1, 3, 4]`.

**Identifying the Missing Positive Integer**

The essence of this approach lies in the concept of a "target" integer, starting from `1`. We iterate through the sorted array, checking each number against our target:

- If the number matches the target, it means the current smallest missing positive integer is present in the array, so we increment the target by 1.
- If the number is greater than the target, it indicates that the target number is missing from the array, and we immediately return this target as the answer.

For the sorted array `[1, 3, 4]`:
- We start with `target = 1`. The first number `1` matches the target, so we move on and set `target = 2`.
- The next number `3` is greater than `2`, indicating that `2` is missing from the array. Thus, the first missing positive integer is `2`.

If the iteration completes without finding a missing integer, it means the array contains all integers from `1` to the maximum number in the array, and the next positive integer, which is `target`, is the missing one. This mechanism efficiently pinpoints the smallest missing positive integer.

**Why This Approach Works**

This method effectively narrows down the search by filtering out unnecessary elements and focusing on the smallest numbers first. By sorting the array and using a target-based approach, we can quickly identify any gaps in the sequence of positive integers. The simplicity of this approach, combined with the natural properties of integers, makes it both intuitive and efficient.

**Conclusion**

The solution operates by progressively checking for the presence of the smallest positive integers, using filtering, sorting, and a target-based approach. This allows it to efficiently identify the first missing positive integer in the array, making it a powerful technique for solving this type of problem.

---

**Complexity**

- Time complexity: $$O(n　log n)$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: $$O(sort)$$
It depends on language you use

**Step by Step Algorithm**

**Step 1: Filter Out Non-Positive Numbers**

- **Explanation**: The algorithm starts by removing all non-positive numbers (`n <= 0`) from the list `nums`. Only positive numbers are relevant to finding the smallest missing positive integer, so this step simplifies the problem.
- **Example**: If the input is `[3, 4, -1, 1]`, the resulting list after this step is `[3, 4, 1]`.

**Step 2: Sort the Remaining Positive Numbers**

- **Explanation**: The filtered list of positive numbers is sorted in ascending order. Sorting allows us to easily find the first missing positive integer by checking the sequence of numbers.
- **Example**: The sorted list for `[3, 4, 1]` will be `[1, 3, 4]`.

**Step 3: Initialize the Target Variable**

- **Explanation**: The variable `target` is initialized to `1`, which is the smallest positive integer. The algorithm will check if `1` is present in the sorted list, then move on to `2`, and so on.

**Step 4: Iterate Through the Sorted List**

- **Explanation**:
  - **Iteration**: The algorithm iterates through each number `n` in the sorted list `nums`.
  - **Check if `n` matches `target`**:
    - If `n` equals `target`, it means the current smallest missing positive integer is found, so the algorithm increments `target` to check for the next integer.
    - If `n` is greater than `target`, it indicates that `target` is missing in the sequence, so the algorithm returns `target` as the smallest missing positive integer.
- **Example**:
  - In the sorted list `[1, 3, 4]`, the algorithm starts with `target = 1`.
  - `n = 1`: `n` matches `target`, so `target` is incremented to `2`.
  - `n = 3`: `n` is greater than `target` (`2`), so the algorithm returns `2` as the smallest missing positive integer.

**Step 5: Return the Target as the Missing Positive Integer**

- **Explanation**: If the loop completes without finding a missing integer (i.e., if all integers from `1` up to the largest integer in the list are present), the algorithm returns `target` as the missing positive integer. This will be the next integer after the largest number in the list.
- **Example**: If the input is `[1, 2, 3]`, after processing, `target` would be `4`, which would be returned as the missing positive integer.

**Conclusion**

This algorithm efficiently finds the smallest missing positive integer by first filtering out unnecessary elements, sorting the relevant ones, and then checking for the smallest missing integer in a sequential manner. This approach ensures that the solution is both clear and optimal for the given problem.

**Bonus**

Reduce a loop.

---

**Solution 2 - 3 loops**

**Conceptual Approach to Finding the First Missing Positive Integer**

When faced with the problem of finding the first missing positive integer in an unsorted array, it's crucial to adopt a strategy that efficiently uses both time and space. At first glance, this problem might seem to require sorting the array or using additional memory, but in reality, a more elegant solution exists that operates in **linear time** and **constant space**.

Let’s walk through this approach using the input `[3, 4, -1, 1]`.

---

**Core Idea**

The key insight for this problem is that we can **use the original array itself** to track the presence of positive integers in the range `[1, len(nums)]`.
By marking certain indices as negative, we can encode the presence of each number without using extra space.

---

**Step 1: Clean the Array**

Since we only care about integers between `1` and `len(nums)`,
we first replace all irrelevant values (e.g., negatives, zeros, and numbers greater than `len(nums)`) **in-place** with a dummy value (e.g., `n + 1`), which cannot affect our logic.

For example, starting with `[3, 4, -1, 1]`:

* `-1` is not relevant.
* All values > 4 (i.e., `len(nums)`) are also irrelevant.

We transform it to: `[3, 4, 5, 1]`
(Note: The actual dummy value used is `n + 1 = 5`, which is out of bounds.)

---

**Step 2: Mark the Presence of Values**

Next, we iterate through the array again.
For each number `num` in the array, if `1 <= abs(num) <= n`, we use its value to mark the index `abs(num) - 1` by making the number at that index **negative** (only if it’s not already negative).

This marking shows that `num` exists in the array.

**Example**

From `[3, 4, 5, 1]`, we mark:

* `3` → index `2` → mark as negative: `[3, 4, -5, 1]`
* `4` → index `3` → mark as negative: `[3, 4, -5, -1]`
* `-5` (was `5`) → skip (out of range)
* `-1` (was `1`) → index `0` → mark as negative: `[-3, 4, -5, -1]`

---

**Step 3: Find the First Missing Positive**

Finally, we scan the array from index `0` to `n-1`.
The **first index `i` where `nums[i]` is positive** tells us that `i + 1` is missing.

In our example: `[-3, 4, -5, -1]`
The value at index `1` is still positive → the first missing positive is `2`.

If all indices are negative, it means all numbers from `1` to `n` exist, so the answer is `n + 1`.

---

**Why This Works**

This method treats the input array as a kind of **hash set**:
we use signs (positive/negative) to mark whether a number exists in the array.

* **Time Complexity**: O(n) — each operation (replace, mark, check) is linear
* **Space Complexity**: O(1) — we don't use any extra space beyond the input array

---

**Conclusion**

This algorithm efficiently finds the first missing positive integer in three steps:

1. **Clean irrelevant values in-place**
2. **Mark presence using index negation**
3. **Scan to find the first positive index**

By using the array itself as a tracking mechanism, we avoid extra space and achieve optimal performance.

---

**Complexity**

- Time complexity: $$O(n)$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: $$O(1)$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

**Step by Step Algorithm**

**1. Get the length of the array**

* Store the length of the array in `n`.

---

**2. Replace irrelevant values with an out-of-range number**

* Iterate through the array and replace:

  * all non-positive numbers (0 or less)
  * all numbers greater than `n`
    with `n + 1`.
* This ensures all values in the array are either within `[1, n]` or a placeholder that we will ignore.

---

**3. Mark presence using array indices**

* Iterate through the array again.
* For each value `num` (using the absolute value), if it is within the range `[1, n]`,
* mark the element at index `num - 1` as negative (if it's not already negative).
* This serves as a flag that the integer `num` exists in the array.
* If the element is already negative, leave it as is.

---

**4. Find the first index with a positive number**

* Iterate over the array from the beginning.
* The first index `i` where the number is still positive indicates that the integer `i + 1` is missing from the array.

---

**5. If all indices are marked (negative), return `n + 1`**

* If all numbers are negative, it means all integers from `1` to `n` are present.
* Therefore, the smallest missing positive integer is `n + 1`.

---

**⭐️ Subscribe URL**

**⭐️ Related Video**

**268 Missing Number**

_Explanation source: [original post](https://leetcode.com/problems/first-missing-positive/solutions/5694826/)_

```java
import java.util.*;

public class Solution0041_FirstMissingPositive_Approach1 {

    public int firstMissingPositive(int[] nums) {
        int n = nums.length;
        boolean[] seen = new boolean[n + 1]; // Array for lookup

        // Mark the elements from nums in the lookup array
        for (int num : nums) {
            if (num > 0 && num <= n) {
                seen[num] = true;
            }
        }

        // Iterate through integers 1 to n
        // return smallest missing positive integer
        for (int i = 1; i <= n; i++) {
            if (!seen[i]) {
                return i;
            }
        }

        // If seen contains all elements 1 to n
        // the smallest missing positive number is n + 1
        return n + 1;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution0041_FirstMissingPositive_Approach2.java`](./Solution0041_FirstMissingPositive_Approach2.java)

```java
import java.util.*;

public class Solution0041_FirstMissingPositive_Approach2 {

    public int firstMissingPositive(int[] nums) {
        int n = nums.length;
        boolean contains1 = false;

        // Replace negative numbers, zeros,
        // and numbers larger than n with 1s.
        // After this nums contains only positive numbers.
        for (int i = 0; i < n; i++) {
            // Check whether 1 is in the original array
            if (nums[i] == 1) {
                contains1 = true;
            }
            if (nums[i] <= 0 || nums[i] > n) {
                nums[i] = 1;
            }
        }

        if (!contains1) return 1;

        // Mark whether integers 1 to n are in nums
        // Use index as a hash key and negative sign as a presence detector.
        for (int i = 0; i < n; i++) {
            int value = Math.abs(nums[i]);
            if (value == n) {
                nums[0] = -Math.abs(nums[0]);
            } else {
                nums[value] = -Math.abs(nums[value]);
            }
        }

        // First positive in nums is smallest missing positive integer
        for (int i = 1; i < n; i++) {
            if (nums[i] > 0) return i;
        }

        // nums[0] stores whether n is in nums
        if (nums[0] > 0) {
            return n;
        }

        // If nums contains all elements 1 to n
        // the smallest missing positive number is n + 1
        return n + 1;
    }
}
```

### 💡 Approach 3: Official Editorial #3 — [`Solution0041_FirstMissingPositive_Approach3.java`](./Solution0041_FirstMissingPositive_Approach3.java)

```java
import java.util.*;

public class Solution0041_FirstMissingPositive_Approach3 {

    public int firstMissingPositive(int[] nums) {
        int n = nums.length;

        // Use cycle sort to place positive elements smaller than n
        // at the correct index
        int i = 0;
        while (i < n) {
            int correctIdx = nums[i] - 1;
            if (nums[i] > 0 && nums[i] <= n && nums[i] != nums[correctIdx]) {
                swap(nums, i, correctIdx);
            } else {
                i++;
            }
        }

        // Iterate through nums
        // return smallest missing positive integer
        for (i = 0; i < n; i++) {
            if (nums[i] != i + 1) {
                return i + 1;
            }
        }

        // If all elements are at the correct index
        // the smallest missing positive number is n + 1
        return n + 1;
    }

    // Swaps two elements in nums
    private void swap(int[] nums, int index1, int index2) {
        int temp = nums[index1];
        nums[index1] = nums[index2];
        nums[index2] = temp;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0041_FirstMissingPositive_Approach1Test.java`](../../../../../../test/java/leetcode/arrays/lc_0041_first_missing_positive/java/Solution0041_FirstMissingPositive_Approach1Test.java)
- [`Solution0041_FirstMissingPositive_Approach2Test.java`](../../../../../../test/java/leetcode/arrays/lc_0041_first_missing_positive/java/Solution0041_FirstMissingPositive_Approach2Test.java)
- [`Solution0041_FirstMissingPositive_Approach3Test.java`](../../../../../../test/java/leetcode/arrays/lc_0041_first_missing_positive/java/Solution0041_FirstMissingPositive_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
