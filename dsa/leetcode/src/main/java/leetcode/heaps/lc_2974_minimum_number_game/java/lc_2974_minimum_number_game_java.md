<a id="top"></a>

[← Back to Heaps & Priority Queues](../../README.md)

<div align="center">

# 🧩 #2974 — Minimum Number Game

### *Heaps & Priority Queues · Array, Sorting, Heap (Priority Queue), Simulation*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2974** | 🟢 Easy | Array, Sorting, Heap (Priority Queue), Simulation | [`Solution2974_MinimumNumberGame.java`](./Solution2974_MinimumNumberGame.java) | [Open Problem](https://leetcode.com/problems/minimum-number-game/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a **0-indexed** integer array `nums` of **even** length and there is also an empty array `arr`. Alice and Bob decided to play a game where in every round Alice and Bob will do one move. The rules of the game are as follows:

  * Every round, first Alice will remove the **minimum** element from `nums`, and then Bob does the same.
  * Now, first Bob will append the removed element in the array `arr`, and then Alice does the same.
  * The game continues until `nums` becomes empty.



Return _the resulting array_`arr`.

**Example 1:**
    
    
    **Input:** nums = [5,4,2,3]
    **Output:** [3,2,5,4]
    **Explanation:** In round one, first Alice removes 2 and then Bob removes 3. Then in arr firstly Bob appends 3 and then Alice appends 2. So arr = [3,2].
    At the begining of round two, nums = [5,4]. Now, first Alice removes 4 and then Bob removes 5. Then both append in arr which becomes [3,2,5,4].
    

**Example 2:**
    
    
    **Input:** nums = [2,5]
    **Output:** [5,2]
    **Explanation:** In round one, first Alice removes 2 and then Bob removes 5. Then in arr firstly Bob appends and then Alice appends. So arr = [5,2].
    

**Constraints:**

  * `2 <= nums.length <= 100`
  * `1 <= nums[i] <= 100`
  * `nums.length % 2 == 0`

---

## ☕ Java Solutions

### 💡 Approach 1: Number Game — Sorting + Adjacent Swap | Optimized Solution | Dry Run | Made Easy — [`Solution2974_MinimumNumberGame.java`](./Solution2974_MinimumNumberGame.java)

#### 📝 Explanation

Number Game — Sorting + Adjacent Swap | Optimized Solution | Dry Run
**Intuition**

Alice and Bob always choose the smallest available numbers.

After sorting the array, the numbers are already arranged in the order they will be picked.

For every pair:

[a, b]

where a < b:

Alice gets a
Bob gets b

The required output places Bob's number first:

[b, a]

So after sorting, we simply swap every adjacent pair.

**Approach**

Sort nums in ascending order.
Start from index 0.

Swap:

nums[i] ↔ nums[i + 1]
Move i by 2.
Continue until all pairs are swapped.
Return the modified array.

Your XOR swap performs the swapping in-place, so no extra array is required.

**Complexity**

Time Complexity: O(n log n)

Sorting takes O(n log n) and the swapping takes O(n).

Overall:

O(n log n)

Space Complexity: O(log n) auxiliary space due to sorting, while the array modification itself is in-place.

_Explanation source: [original post](https://leetcode.com/problems/minimum-number-game/solutions/8550700/)_

```java
import java.util.*;

public class Solution2974_MinimumNumberGame {
    public int[] numberGame(int[] nums) {

        Arrays.sort(nums);

        int i = 0;

        while (i < nums.length) {
            int temp = nums[i];
            nums[i] = nums[i + 1];
            nums[i + 1] = temp;

            i += 2;
        }

        return nums;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2974_MinimumNumberGameTest.java`](../../../../../../test/java/leetcode/heaps/lc_2974_minimum_number_game/java/Solution2974_MinimumNumberGameTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
