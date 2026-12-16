<a id="top"></a>

[← Back to Binary Search](../../README.md)

<div align="center">

# 🧩 #2824 — Count Pairs Whose Sum is Less than Target

### *Binary Search · Array, Two Pointers, Binary Search, Sorting*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2824** | 🟢 Easy | Array, Two Pointers, Binary Search, Sorting | [`Solution2824_CountPairsWhoseSumIsLessThanTarget.java`](./Solution2824_CountPairsWhoseSumIsLessThanTarget.java) | [Open Problem](https://leetcode.com/problems/count-pairs-whose-sum-is-less-than-target/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given a **0-indexed** integer array `nums` of length `n` and an integer `target`, return _the number of pairs_ `(i, j)` _where_ `0 <= i < j < n` _and_ `nums[i] + nums[j] < target`. 

**Example 1:**
    
    
    **Input:** nums = [-1,1,2,3,1], target = 2
    **Output:** 3
    **Explanation:** There are 3 pairs of indices that satisfy the conditions in the statement:
    - (0, 1) since 0 < 1 and nums[0] + nums[1] = 0 < target
    - (0, 2) since 0 < 2 and nums[0] + nums[2] = 1 < target 
    - (0, 4) since 0 < 4 and nums[0] + nums[4] = 0 < target
    Note that (0, 3) is not counted since nums[0] + nums[3] is not strictly less than the target.
    

**Example 2:**
    
    
    **Input:** nums = [-6,2,5,-2,-7,-1,3], target = -2
    **Output:** 10
    **Explanation:** There are 10 pairs of indices that satisfy the conditions in the statement:
    - (0, 1) since 0 < 1 and nums[0] + nums[1] = -4 < target
    - (0, 3) since 0 < 3 and nums[0] + nums[3] = -8 < target
    - (0, 4) since 0 < 4 and nums[0] + nums[4] = -13 < target
    - (0, 5) since 0 < 5 and nums[0] + nums[5] = -7 < target
    - (0, 6) since 0 < 6 and nums[0] + nums[6] = -3 < target
    - (1, 4) since 1 < 4 and nums[1] + nums[4] = -5 < target
    - (3, 4) since 3 < 4 and nums[3] + nums[4] = -9 < target
    - (3, 5) since 3 < 5 and nums[3] + nums[5] = -3 < target
    - (4, 5) since 4 < 5 and nums[4] + nums[5] = -8 < target
    - (4, 6) since 4 < 6 and nums[4] + nums[6] = -4 < target
    

**Constraints:**

  * `1 <= nums.length == n <= 50`
  * `-50 <= nums[i], target <= 50`

---

## ☕ Java Solutions

### 💡 Approach 1: Binary Search Approach | Beats 100% 💯 | All language Codes✅ — [`Solution2824_CountPairsWhoseSumIsLessThanTarget.java`](./Solution2824_CountPairsWhoseSumIsLessThanTarget.java)

#### 📝 Explanation

**🧠 Intuition**

The brute-force way would be to check all possible pairs `(i, j)`, but that takes `O(n²)` time.

Instead, by sorting the array, we can use a two-pointer technique to efficiently count the valid pairs. If `nums[low] + nums[high] < target`, then all elements between `low` and `high` (inclusive) will also form valid pairs with `nums[low]`.

**🔍 Approach**

1. Sort the array.

1. Initialize two pointers:

- `low` = `0` (start of array)

- `high` = `nums.size() - 1` (end of array)

3. While `low` < `high`:

- If `nums[low] + nums[high] < target`:

    - All elements between `low` and `high` form valid pairs → Add `high - low` to the result.

    - Move `low` forward.

- Else:

    - Sum is too large → Move `high` backward.

4. Return the total count.

**Complexity**

- Time complexity: $$O(n log n)$$ — for sorting + O(n) for the two-pointer traversal
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: $$O(1)$$ — no extra space used (in-place)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/count-pairs-whose-sum-is-less-than-target/solutions/6666228/)_

```java
import java.util.*;

import java.util.Arrays;

public class Solution2824_CountPairsWhoseSumIsLessThanTarget {
    public int countPairs(int[] nums, int target) {
        Arrays.sort(nums);
        int low = 0, high = nums.length - 1, pairs = 0;

        while (low < high) {
            if (nums[low] + nums[high] < target) {
                pairs += high - low;
                low++;
            } else {
                high--;
            }
        }

        return pairs;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2824_CountPairsWhoseSumIsLessThanTargetTest.java`](../../../../../../test/java/leetcode/binary_search/lc_2824_count_pairs_whose_sum_is_less_than_target/java/Solution2824_CountPairsWhoseSumIsLessThanTargetTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
