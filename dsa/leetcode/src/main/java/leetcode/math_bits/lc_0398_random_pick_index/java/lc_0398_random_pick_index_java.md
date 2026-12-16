<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #398 — Random Pick Index

### *Bit Manipulation & Math · Hash Table, Math, Reservoir Sampling, Randomized*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#398** | 🟡 Medium | Hash Table, Math, Reservoir Sampling, Randomized | [`Solution0398_RandomPickIndex.java`](./Solution0398_RandomPickIndex.java) | [Open Problem](https://leetcode.com/problems/random-pick-index/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given an integer array `nums` with possible **duplicates** , randomly output the index of a given `target` number. You can assume that the given target number must exist in the array.

Implement the `Solution` class:

  * `Solution(int[] nums)` Initializes the object with the array `nums`.
  * `int pick(int target)` Picks a random index `i` from `nums` where `nums[i] == target`. If there are multiple valid i's, then each index should have an equal probability of returning.



**Example 1:**
    
    
    **Input**
    ["Solution", "pick", "pick", "pick"]
    [[[1, 2, 3, 3, 3]], [3], [1], [3]]
    **Output**
    [null, 4, 0, 2]
    
    **Explanation**
    Solution solution = new Solution([1, 2, 3, 3, 3]);
    solution.pick(3); // It should return either index 2, 3, or 4 randomly. Each index should have equal probability of returning.
    solution.pick(1); // It should return 0. Since in the array only nums[0] is equal to 1.
    solution.pick(3); // It should return either index 2, 3, or 4 randomly. Each index should have equal probability of returning.
    

**Constraints:**

  * `1 <= nums.length <= 2 * 10^4`
  * `-2^31 <= nums[i] <= 2^31 - 1`
  * `target` is an integer from `nums`.
  * At most `10^4` calls will be made to `pick`.

---

## ☕ Java Solutions

### 💡 Approach 1:  🎲 HashMap + Random | O(1) Pick | Random Index — [`Solution0398_RandomPickIndex.java`](./Solution0398_RandomPickIndex.java)

#### 📝 Explanation

**Intuition**

A target value may appear at multiple indices. Store all indices for each value, then randomly select one whenever `pick(target)` is called.

**Approach**

1. Build a hashmap where each number maps to its list of indices.
2. During initialization, store every index in `self.dict`.
3. For `pick(target)`, randomly choose an index from the target's list.

**Complexity**

- **Time:** \(O(n)\) initialization, \(O(1)\) average per pick.
- **Space:** \(O(n)\) for storing indices.

**Python**

**Java**

**C++**

<!-- tabs:end -->

**Core Pattern**

**HashMap + Random Selection** — Precompute candidate indices for efficient repeated queries.

**Related Problems**

1. [LeetCode 398 — Random Pick Index](https://leetcode.com/problems/random-pick-index/) — The current problem.
2. [LeetCode 380 — Insert Delete GetRandom O(1)](https://leetcode.com/problems/insert-delete-getrandom-o1/) — Random selection with constant-time operations.
3. [LeetCode 528 — Random Pick with Weight](https://leetcode.com/problems/random-pick-with-weight/) — Random selection based on weights.

_Explanation source: [original post](https://leetcode.com/problems/random-pick-index/solutions/8569384/)_

```java
import java.util.*;

public class Solution0398_RandomPickIndex {
    private Map<Integer, List<Integer>> indices = new HashMap<>();
    private Random random = new Random();

    public Solution0398_RandomPickIndex(int[] nums) {
        for (int i = 0; i < nums.length; i++) {
            indices.computeIfAbsent(nums[i], k -> new ArrayList<>()).add(i);
        }
    }

    public int pick(int target) {
        List<Integer> positions = indices.get(target);
        return positions.get(random.nextInt(positions.size()));
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0398_RandomPickIndexTest.java`](../../../../../../test/java/leetcode/math_bits/lc_0398_random_pick_index/java/Solution0398_RandomPickIndexTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
