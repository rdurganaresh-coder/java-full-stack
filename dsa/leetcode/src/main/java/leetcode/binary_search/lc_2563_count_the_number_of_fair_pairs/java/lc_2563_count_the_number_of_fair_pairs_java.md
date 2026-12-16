<a id="top"></a>

[← Back to Binary Search](../../README.md)

<div align="center">

# 🧩 #2563 — Count the Number of Fair Pairs

### *Binary Search · Array, Two Pointers, Binary Search, Sorting*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2563** | 🟡 Medium | Array, Two Pointers, Binary Search, Sorting | [`Solution2563_CountTheNumberOfFairPairs_Approach1.java`](./Solution2563_CountTheNumberOfFairPairs_Approach1.java) · [`Solution2563_CountTheNumberOfFairPairs_Approach2.java`](./Solution2563_CountTheNumberOfFairPairs_Approach2.java) · [`Solution2563_CountTheNumberOfFairPairs_Approach3.java`](./Solution2563_CountTheNumberOfFairPairs_Approach3.java) | [Open Problem](https://leetcode.com/problems/count-the-number-of-fair-pairs/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given a **0-indexed** integer array `nums` of size `n` and two integers `lower` and `upper`, return _the number of fair pairs_.

A pair `(i, j)` is **fair** if:

  * `0 <= i < j < n`, and
  * `lower <= nums[i] + nums[j] <= upper`



**Example 1:**
    
    
    **Input:** nums = [0,1,7,4,4,5], lower = 3, upper = 6
    **Output:** 6
    **Explanation:** There are 6 fair pairs: (0,3), (0,4), (0,5), (1,3), (1,4), and (1,5).
    

**Example 2:**
    
    
    **Input:** nums = [1,7,9,2,5], lower = 11, upper = 11
    **Output:** 1
    **Explanation:** There is a single fair pair: (2,3).
    

**Constraints:**

  * `1 <= nums.length <= 10^5`
  * `nums.length == n`
  * `-10^9 <= nums[i] <= 10^9`
  * `-10^9 <= lower <= upper <= 10^9`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution2563_CountTheNumberOfFairPairs_Approach1.java`](./Solution2563_CountTheNumberOfFairPairs_Approach1.java)

```java
import java.util.*;

public class Solution2563_CountTheNumberOfFairPairs_Approach1 {

    long lower_bound(int[] nums, int low, int high, int element) {
        while (low <= high) {
            int mid = low + ((high - low) / 2);
            if (nums[mid] >= element) {
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }
        return low;
    }

    long countFairPairs(int[] nums, int lower, int upper) {
        Arrays.sort(nums);
        long ans = 0;
        for (int i = 0; i < nums.length; i++) {
            // Assume we have picked nums[i] as the first pair element.

            // `low` indicates the number of possible pairs with sum < lower.
            long low = lower_bound(
                nums,
                i + 1,
                nums.length - 1,
                lower - nums[i]
            );

            // `high` indicates the number of possible pairs with sum <= upper.
            long high = lower_bound(
                nums,
                i + 1,
                nums.length - 1,
                upper - nums[i] + 1
            );

            // Their difference gives the number of elements with sum in the
            // given range.
            ans += 1 * (high - low);
        }
        return ans;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution2563_CountTheNumberOfFairPairs_Approach2.java`](./Solution2563_CountTheNumberOfFairPairs_Approach2.java)

```java
import java.util.*;

public class Solution2563_CountTheNumberOfFairPairs_Approach2 {

    public long countFairPairs(int[] nums, int lower, int upper) {
        Arrays.sort(nums);
        return lower_bound(nums, upper + 1) - lower_bound(nums, lower);
    }

    // Calculate the number of pairs with sum less than `value`.
    private long lower_bound(int[] nums, int value) {
        int left = 0, right = nums.length - 1;
        long result = 0;
        while (left < right) {
            int sum = nums[left] + nums[right];
            // If sum is less than value, add the size of window to result and move to the
            // next index.
            if (sum < value) {
                result += (right - left);
                left++;
            } else {
                // Otherwise, shift the right pointer backwards, until we get a valid window.
                right--;
            }
        }

        return result;
    }
}
```

### 💡 Approach 3: Binary Search/Sorting/2 Pointers |✅With Images |🚶‍♂️Example Walkthrough | C++ | Python | Java — [`Solution2563_CountTheNumberOfFairPairs_Approach3.java`](./Solution2563_CountTheNumberOfFairPairs_Approach3.java)

#### 📝 Explanation

**🤔 Understanding the Question**

- We're given an array `nums` and we're asked to find the number of pairs in it at any index `i` and `j` such that,
    - `i < j`
    - `nums[i] + nums[j]` >= `lower` and `nums[i] + nums[j]` <= `upper`
    - or `nums[i] + nums[j]` lies in the range `[lower, upper]`.
- **For example :** The pair `(1, 5)` is called as a **fair pair** for `lower = 3` and `upper = 6`.
---
**🐢 Approach 1 → Two Pointers**

- This is the **Brute Force** method in which we can basically traverse over all the possible pairs of `nums` and directly check for the condition given in the question of **pair sums** lieing in the range `[lower, upper]`.
- **🕒 Time Complexity →** $$O(n^2)$$
- **💾 Space Complexity →** $$O(1)$$
---
**🛠️ Brute Force Implementation**

---
**🔍 Approach 2 → Sorting + Binary Search**

- As we need to find the **number of pairs which lie in a particular range**, we can think of re-ordering the equation.

- We therefore traverse `i` and look for all valid `j`'s that could form a pair with it or have pairwise sum in the given range.
- The lowest possible value the `j` can have for any number `i` is `lower - nums[i]`. And the highest possible value is `upper - nums[i]`.
- **For example :** If `nums[i] = 4`, and `lower = 5`, `upper = 7`.
- So the **minimum value** any number `nums[j]` should have is `lower - nums[i] = 5 - 4 = 1`.
- This is because a **number smaller than 1**, that is, `[0, -1, -2...]` would be unable to form a **fair pair** with `nums[i]` as it would return a sum even **smaller than lower** or be `< lower`.
- Similarly, the **maximum value** any number `nums[j]` should have is `upper - nums[i] = 7 - 4 = 3`.
- This is because a **number larger** than 3, that is, `[4, 5, 6...]` would just exceed the upper range or be `> upper`.

- **🕒 Time Complexity →** $$O(n \ log \ n)$$
- **💾 Space Complexity →** $$O(log \ n)$$
---
**⚙️ Binary Search Implementation**

---
**🚀 Approach 3 → Sorting + Two Pointers**

- Firstly we **sort the array**. Then, for each `nums[i]`, we use our function `countAtMost` to count how many later elements `nums[j]` satisfy : `nums[i] + nums[j] <= comp`
- On **subtracting the upper range from the lower range** we can find the range of numbers which on pairing up with `nums[i]` would give a sum `>= lower` and `<= upper`.

- If we find a number, such that pairing it with `nums[i]` exceeds the `comp`, then we reduce the `j` or move to a smaller number so that the sum stays within bounds.
- **Note :** The **version 2** of this is finding elements from `lower` to right-most and `upper + 1` to right-most and their difference gives us the elements **within the range lower to upper**.
- This is what the version 2 looks like →

- **🕒 Time Complexity →** $$O(n \ log \ n)$$
- **💾 Space Complexity →** $$O(log \ n)$$
---
**🚶‍♂️Example Walkthrough**

- For `nums = [0,1,7,4,4,5]` and `lower = 3`, `upper = 6`:
  - **Sort** `nums` to get →
    `nums = [0, 1, 4, 4, 5, 7]`
  - **Compute** `countAtMost(nums, 6)` or `<= upper`:
    - Initialize `ans = 0`, `i = 0`, `j = 5`
    1. `i = 0`
       - `nums[0] + nums[5] = 0 + 7 = 7 > 6` → `j = 4`
       - Now `0 + 5 = 5 ≤ 6` → stop inner loop
       - `ans += j - i = 4 - 0 = 4`
    2. `i = 1`
       - `nums[1] + nums[4] = 1 + 5 = 6 ≤ 6` →
       - `ans += 4 - 1 = 3`  (total `ans = 7`)
    3. Next `i = 2`, but now `i = 2` is not `< j = 4` after decrement?
       - Actually after previous step, `j` remains 4, so `i = 2 < 4` is true, but:
         - `nums[2] + nums[4] = 4 + 5 = 9 > 6` → `j = 3`
         - `4 + 4 = 8 > 6` → `j = 2`
         - Now `i = 2` is not `< j = 2`, loop exits
       - `ans += j - i = 2 - 2 = 0` (still `7`)
    - **Result:** `countAtMost(nums, 6) = 7`
  - **Compute** `countAtMost(nums, 2)` or `<= lower - 1`:
    - Initialize `ans = 0`, `i = 0`, `j = 5`
    1. `i = 0`
       - `0 + 7 = 7 > 2` → `j = 4`
       - `0 + 5 = 5 > 2` → `j = 3`
       - `0 + 4 = 4 > 2` → `j = 2`
       - `0 + 4 = 4 > 2` → `j = 1`
       - `0 + 1 = 1 ≤ 2` → stop
       - `ans += 1 - 0 = 1`
    2. Next `i = 1`, but now `i = 1` is not `< j = 1`, loop exits
    - **Result:** `countAtMost(nums, 2) = 1`
- **Total fair pairs** = `countAtMost(nums, 6) - countAtMost(nums, 2)`
    = `7 - 1 = 6`
---
**💻1️⃣ First Version → Lower - 1 & Upper**

**💻2️⃣ Second Version → Lower & Upper + 1**

_Explanation source: [original post](https://leetcode.com/problems/count-the-number-of-fair-pairs/solutions/6665345/)_

```java
import java.util.*;

public class Solution2563_CountTheNumberOfFairPairs_Approach3 {
    public long countFairPairs(int[] nums, int lower, int upper) {
        long ans = 0;
        for(int i = 0; i < nums.length; i++)
            for(int j = i+1; j < nums.length; j++)
                if(nums[i] + nums[j] >= lower && nums[i] + nums[j] <= upper)
                    ++ans;
        return ans;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2563_CountTheNumberOfFairPairs_Approach1Test.java`](../../../../../../test/java/leetcode/binary_search/lc_2563_count_the_number_of_fair_pairs/java/Solution2563_CountTheNumberOfFairPairs_Approach1Test.java)
- [`Solution2563_CountTheNumberOfFairPairs_Approach2Test.java`](../../../../../../test/java/leetcode/binary_search/lc_2563_count_the_number_of_fair_pairs/java/Solution2563_CountTheNumberOfFairPairs_Approach2Test.java)
- [`Solution2563_CountTheNumberOfFairPairs_Approach3Test.java`](../../../../../../test/java/leetcode/binary_search/lc_2563_count_the_number_of_fair_pairs/java/Solution2563_CountTheNumberOfFairPairs_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
