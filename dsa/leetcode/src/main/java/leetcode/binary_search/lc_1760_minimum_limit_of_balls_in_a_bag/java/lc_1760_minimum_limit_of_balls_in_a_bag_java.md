<a id="top"></a>

[← Back to Binary Search](../../README.md)

<div align="center">

# 🧩 #1760 — Minimum Limit of Balls in a Bag

### *Binary Search · Array, Binary Search*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1760** | 🟡 Medium | Array, Binary Search | [`Solution1760_MinimumLimitOfBallsInABag_Approach1.java`](./Solution1760_MinimumLimitOfBallsInABag_Approach1.java) · [`Solution1760_MinimumLimitOfBallsInABag_Approach2.java`](./Solution1760_MinimumLimitOfBallsInABag_Approach2.java) | [Open Problem](https://leetcode.com/problems/minimum-limit-of-balls-in-a-bag/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an integer array `nums` where the `i^th` bag contains `nums[i]` balls. You are also given an integer `maxOperations`.

You can perform the following operation at most `maxOperations` times:

  * Take any bag of balls and divide it into two new bags with a **positive** number of balls. 
    * For example, a bag of `5` balls can become two new bags of `1` and `4` balls, or two new bags of `2` and `3` balls.



Your penalty is the **maximum** number of balls in a bag. You want to **minimize** your penalty after the operations.

Return _the minimum possible penalty after performing the operations_.

**Example 1:**
    
    
    **Input:** nums = [9], maxOperations = 2
    **Output:** 3
    **Explanation:** 
    - Divide the bag with 9 balls into two bags of sizes 6 and 3. [**_9_**] -> [6,3].
    - Divide the bag with 6 balls into two bags of sizes 3 and 3. [**_6_** ,3] -> [3,3,3].
    The bag with the most number of balls has 3 balls, so your penalty is 3 and you should return 3.
    

**Example 2:**
    
    
    **Input:** nums = [2,4,8,2], maxOperations = 4
    **Output:** 2
    **Explanation:**
    - Divide the bag with 8 balls into two bags of sizes 4 and 4. [2,4,**_8_** ,2] -> [2,4,4,4,2].
    - Divide the bag with 4 balls into two bags of sizes 2 and 2. [2,**_4_** ,4,4,2] -> [2,2,2,4,4,2].
    - Divide the bag with 4 balls into two bags of sizes 2 and 2. [2,2,2,**_4_** ,4,2] -> [2,2,2,2,2,4,2].
    - Divide the bag with 4 balls into two bags of sizes 2 and 2. [2,2,2,2,2,**_4_** ,2] -> [2,2,2,2,2,2,2,2].
    The bag with the most number of balls has 2 balls, so your penalty is 2, and you should return 2.
    

**Constraints:**

  * `1 <= nums.length <= 10^5`
  * `1 <= maxOperations, nums[i] <= 10^9`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution1760_MinimumLimitOfBallsInABag_Approach1.java`](./Solution1760_MinimumLimitOfBallsInABag_Approach1.java)

```java
import java.util.*;

public class Solution1760_MinimumLimitOfBallsInABag_Approach1 {

    public int minimumSize(int[] nums, int maxOperations) {
        // Binary search bounds
        int left = 1;
        int right = 0;

        for (int num : nums) {
            right = Math.max(right, num);
        }

        // Perform binary search to find the optimal maxBallsInBag
        while (left < right) {
            int middle = (left + right) / 2;

            // Check if a valid distribution is possible with the current middle value
            if (isPossible(middle, nums, maxOperations)) {
                right = middle; // If possible, try a smaller value (shift right to middle)
            } else {
                left = middle + 1; // If not possible, try a larger value (shift left to middle + 1)
            }
        }

        // Return the smallest possible value for maxBallsInBag
        return left;
    }

    // Helper function to check if a distribution is possible for a given maxBallsInBag
    private boolean isPossible(
        int maxBallsInBag,
        int[] nums,
        int maxOperations
    ) {
        int totalOperations = 0;

        // Iterate through each bag in the array
        for (int num : nums) {
            // Calculate the number of operations needed to split this bag
            int operations = (int) Math.ceil(num / (double) maxBallsInBag) - 1;
            totalOperations += operations;

            // If total operations exceed maxOperations, return false
            if (totalOperations > maxOperations) {
                return false;
            }
        }

        // We can split the balls within the allowed operations, return true
        return true;
    }
}
```

### 💡 Approach 2: Simple Solution || Binary search || CPP + JAVA — [`Solution1760_MinimumLimitOfBallsInABag_Approach2.java`](./Solution1760_MinimumLimitOfBallsInABag_Approach2.java)

#### 📝 Explanation

**Problem**

You are given an integer array `nums` where each element represents the number of balls in a bag. You can perform at most `maxOperations` operations, where in each operation you can split a bag into two bags with a positive number of balls. The goal is to minimize the **maximum number of balls in any bag** after all operations.

**Intuition**

The key insight is to realize that if we want to minimize the largest bag, we can use **binary search** on the possible maximum bag size. For a candidate size `mid`, we can check if it is possible to make all bags ≤ `mid` using at most `maxOperations`. This is efficient because a linear check per candidate size is feasible, and binary search narrows down the solution quickly.

**Approach**

1. Initialize the binary search range:
   - `l = 1` (minimum possible bag size)
   - `h = max(nums)` (maximum bag size in the input)
2. Perform binary search:
   - Compute `mid = (l + h) / 2`, which is the candidate maximum bag size.
   - Count the number of operations needed to make all bags ≤ `mid` using the formula:
     `operations += (bag_size - 1) / mid`
   - If the operations exceed `maxOperations`, the candidate size is too small, so increase `l = mid + 1`.
   - Otherwise, the candidate might be feasible, so set `h = mid`.
3. Return `l` as the minimum possible maximum bag size.

**Key lines in the code:**
- `c += (x - 1)/mid;` → Calculates how many splits are needed for each bag.
- `if(c > maxOperations) l = mid +1; else h = mid;` → Adjusts binary search range based on feasibility.

**Complexity**

- **Time Complexity:** O(n log m), where `n` is the number of bags and `m` is the maximum number of balls in a bag. Each binary search step checks all bags.
- **Space Complexity:** O(1), only constant extra space is used.

_Explanation source: [original post](https://leetcode.com/problems/minimum-limit-of-balls-in-a-bag/solutions/7320756/)_

```java
import java.util.*;

public class Solution1760_MinimumLimitOfBallsInABag_Approach2 {
    public int minimumSize(int[] nums, int maxOperations) {
        int l = 1;
        int h = Arrays.stream(nums).max().getAsInt(); // max bag size
        while(l < h) {
            int mid = l + (h - l) / 2;                // mid of size
            int c = 0;
            for(int x : nums)
                c += (x - 1) / mid;                  // count no of operations
            if(c > maxOperations)                     // if size is small, large no of operations
                l = mid + 1;                          // neglect range of small size
            else
                h = mid;                              // set higher bound to mid to obtain optimal solution
        }
        return l;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1760_MinimumLimitOfBallsInABag_Approach1Test.java`](../../../../../../test/java/leetcode/binary_search/lc_1760_minimum_limit_of_balls_in_a_bag/java/Solution1760_MinimumLimitOfBallsInABag_Approach1Test.java)
- [`Solution1760_MinimumLimitOfBallsInABag_Approach2Test.java`](../../../../../../test/java/leetcode/binary_search/lc_1760_minimum_limit_of_balls_in_a_bag/java/Solution1760_MinimumLimitOfBallsInABag_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
