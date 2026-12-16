<a id="top"></a>

[← Back to Backtracking](../../README.md)

<div align="center">

# 🧩 #2044 — Count Number of Maximum Bitwise-OR Subsets

### *Backtracking · Array, Backtracking, Bit Manipulation, Enumeration*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2044** | 🟡 Medium | Array, Backtracking, Bit Manipulation, Enumeration | [`Solution2044_CountNumberOfMaximumBitwiseOrSubsets_Approach1.java`](./Solution2044_CountNumberOfMaximumBitwiseOrSubsets_Approach1.java) · [`Solution2044_CountNumberOfMaximumBitwiseOrSubsets_Approach2.java`](./Solution2044_CountNumberOfMaximumBitwiseOrSubsets_Approach2.java) · [`Solution2044_CountNumberOfMaximumBitwiseOrSubsets_Approach3.java`](./Solution2044_CountNumberOfMaximumBitwiseOrSubsets_Approach3.java) | [Open Problem](https://leetcode.com/problems/count-number-of-maximum-bitwise-or-subsets/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given an integer array `nums`, find the **maximum** possible **bitwise OR** of a subset of `nums` and return _the**number of different non-empty subsets** with the maximum bitwise OR_.

An array `a` is a **subset** of an array `b` if `a` can be obtained from `b` by deleting some (possibly zero) elements of `b`. Two subsets are considered **different** if the indices of the elements chosen are different.

The bitwise OR of an array `a` is equal to `a[0] **OR** a[1] **OR** ... **OR** a[a.length - 1]` (**0-indexed**).

**Example 1:**
    
    
    **Input:** nums = [3,1]
    **Output:** 2
    **Explanation:** The maximum possible bitwise OR of a subset is 3. There are 2 subsets with a bitwise OR of 3:
    - [3]
    - [3,1]
    

**Example 2:**
    
    
    **Input:** nums = [2,2,2]
    **Output:** 7
    **Explanation:** All non-empty subsets of [2,2,2] have a bitwise OR of 2. There are 2^3 - 1 = 7 total subsets.
    

**Example 3:**
    
    
    **Input:** nums = [3,2,1,5]
    **Output:** 6
    **Explanation:** The maximum possible bitwise OR of a subset is 7. There are 6 subsets with a bitwise OR of 7:
    - [3,5]
    - [3,1,5]
    - [3,2,5]
    - [3,2,1,5]
    - [2,5]
    - [2,1,5]

**Constraints:**

  * `1 <= nums.length <= 16`
  * `1 <= nums[i] <= 10^5`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution2044_CountNumberOfMaximumBitwiseOrSubsets_Approach1.java`](./Solution2044_CountNumberOfMaximumBitwiseOrSubsets_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**\uD83C\uDF1F Access Daily LeetCode Solutions Repo :** [click here](https://github.com/withaarzoo/LeetCode-Solutions)**

---

---

**Intuition**

When we are asked to compute the maximum bitwise OR of subsets and count how many subsets achieve this maximum, the problem essentially boils down to finding the largest possible OR value. Since OR operations are cumulative (meaning that once a bit is set, it stays set), the more elements we include in a subset, the closer we get to the maximum possible OR. Therefore, our goal is to:
1. Compute the maximum OR by combining all the elements in the array.
2. Use a method to explore every subset of the array and count how many subsets give this maximum OR value.

The key insight is that the more elements we OR together, the higher the result tends to be, making backtracking a natural choice to systematically explore each subset.

---

**Approach**

1. **Compute Maximum OR**: First, find the maximum OR by combining all elements using the `|` (bitwise OR) operation. This is the maximum OR that any subset can achieve.
2. **Backtracking**: Next, use backtracking to explore all possible subsets. For each subset, compute its OR value. If the OR matches the maximum OR, increment the count.
3. **Base Case**: If a subset OR matches the maximum, count it. Recursively explore further subsets until all have been considered.

---

**Complexity**

- **Time complexity**:
  The total number of subsets is \\(2^n\\), where \\(n\\) is the length of the array. For each subset, we compute the OR, which takes \\(O(n)\\). Thus, the time complexity is approximately \\(O(n \\times 2^n)\\).

- **Space complexity**:
  The space complexity is \\(O(n)\\), which accounts for the recursion stack during backtracking.

---

**Step-by-Step Detailed Explanation**

1. **Initialization**:
   - We first initialize the `maxOR` variable to store the bitwise OR of all elements in the array. This represents the highest OR value a subset can achieve.

2. **Backtracking Setup**:
   - We define a helper function `backtrack` that takes the current subset\'s OR value, the index to consider next, and updates the count when a subset achieves the `maxOR`.

3. **Base Case**:
   - Every time the current subset\'s OR equals `maxOR`, we increment the count because this subset is one of the valid subsets.

4. **Recursive Step**:
   - For each element in the array, we explore two options: either include the current element (update the OR) or skip it. This generates all possible subsets.

5. **Count Result**:
   - Once all subsets have been explored through backtracking, the count gives the number of subsets whose OR matches the maximum OR.

---

_Explanation source: [original post](https://leetcode.com/problems/count-number-of-maximum-bitwise-or-subsets/solutions/5928761/)_

```java
import java.util.*;

public class Solution2044_CountNumberOfMaximumBitwiseOrSubsets_Approach1 {

    public int countMaxOrSubsets(int[] nums) {
        int maxOrValue = 0;
        for (int num : nums) {
            maxOrValue |= num;
        }
        return countSubsets(nums, 0, 0, maxOrValue);
    }

    private int countSubsets(
        int[] nums,
        int index,
        int currentOr,
        int targetOr
    ) {
        // Base case: reached the end of the array
        if (index == nums.length) {
            return (currentOr == targetOr) ? 1 : 0;
        }

        // Don't include the current number
        int countWithout = countSubsets(nums, index + 1, currentOr, targetOr);

        // Include the current number
        int countWith = countSubsets(
            nums,
            index + 1,
            currentOr | nums[index],
            targetOr
        );

        // Return the sum of both cases
        return countWithout + countWith;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution2044_CountNumberOfMaximumBitwiseOrSubsets_Approach2.java`](./Solution2044_CountNumberOfMaximumBitwiseOrSubsets_Approach2.java)

```java
import java.util.*;

public class Solution2044_CountNumberOfMaximumBitwiseOrSubsets_Approach2 {

    public int countMaxOrSubsets(int[] nums) {
        int n = nums.length;
        int maxOrValue = 0;

        // Calculate the maximum OR value
        for (int num : nums) {
            maxOrValue |= num;
        }

        Integer[][] memo = new Integer[n][maxOrValue + 1];

        return countSubsetsRecursive(nums, 0, 0, maxOrValue, memo);
    }

    private int countSubsetsRecursive(
        int[] nums,
        int index,
        int currentOr,
        int targetOr,
        Integer[][] memo
    ) {
        // Base case: reached the end of the array
        if (index == nums.length) {
            return (currentOr == targetOr) ? 1 : 0;
        }

        // Check if the result for this state is already memoized
        if (memo[index][currentOr] != null) {
            return memo[index][currentOr];
        }

        // Don't include the current number
        int countWithout = countSubsetsRecursive(
            nums,
            index + 1,
            currentOr,
            targetOr,
            memo
        );

        // Include the current number
        int countWith = countSubsetsRecursive(
            nums,
            index + 1,
            currentOr | nums[index],
            targetOr,
            memo
        );

        // Memoize and return the result
        return memo[index][currentOr] = countWithout + countWith;
    }
}
```

### 💡 Approach 3: Official Editorial #3 — [`Solution2044_CountNumberOfMaximumBitwiseOrSubsets_Approach3.java`](./Solution2044_CountNumberOfMaximumBitwiseOrSubsets_Approach3.java)

```java
import java.util.*;

public class Solution2044_CountNumberOfMaximumBitwiseOrSubsets_Approach3 {

    public int countMaxOrSubsets(int[] nums) {
        // Calculate the maximum possible OR value
        int maxOrValue = 0;
        for (int num : nums) {
            maxOrValue |= num;
        }

        int totalSubsets = 1 << nums.length; // 2^n subsets
        int subsetsWithMaxOr = 0;

        // Iterate through all possible subsets
        for (int subsetMask = 0; subsetMask < totalSubsets; subsetMask++) {
            int currentOrValue = 0;

            // Calculate OR value for the current subset
            for (int i = 0; i < nums.length; i++) {
                if (((subsetMask >> i) & 1) == 1) {
                    currentOrValue |= nums[i];
                }
            }

            // If current subset's OR equals maxOrValue, increment count
            if (currentOrValue == maxOrValue) {
                subsetsWithMaxOr++;
            }
        }

        return subsetsWithMaxOr;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2044_CountNumberOfMaximumBitwiseOrSubsets_Approach1Test.java`](../../../../../../test/java/leetcode/backtracking/lc_2044_count_number_of_maximum_bitwise_or_subsets/java/Solution2044_CountNumberOfMaximumBitwiseOrSubsets_Approach1Test.java)
- [`Solution2044_CountNumberOfMaximumBitwiseOrSubsets_Approach2Test.java`](../../../../../../test/java/leetcode/backtracking/lc_2044_count_number_of_maximum_bitwise_or_subsets/java/Solution2044_CountNumberOfMaximumBitwiseOrSubsets_Approach2Test.java)
- [`Solution2044_CountNumberOfMaximumBitwiseOrSubsets_Approach3Test.java`](../../../../../../test/java/leetcode/backtracking/lc_2044_count_number_of_maximum_bitwise_or_subsets/java/Solution2044_CountNumberOfMaximumBitwiseOrSubsets_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
