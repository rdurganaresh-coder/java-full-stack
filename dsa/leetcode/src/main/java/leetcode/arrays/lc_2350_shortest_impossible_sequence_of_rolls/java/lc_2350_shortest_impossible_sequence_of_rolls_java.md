<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #2350 — Shortest Impossible Sequence of Rolls

### *Arrays, Hashing & Greedy · Array, Hash Table, Greedy*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2350** | 🔴 Hard | Array, Hash Table, Greedy | [`Solution2350_ShortestImpossibleSequenceOfRolls.java`](./Solution2350_ShortestImpossibleSequenceOfRolls.java) | [Open Problem](https://leetcode.com/problems/shortest-impossible-sequence-of-rolls/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an integer array `rolls` of length `n` and an integer `k`. You roll a `k` sided dice numbered from `1` to `k`, `n` times, where the result of the `i^th` roll is `rolls[i]`.

Return _the length of the**shortest** sequence of rolls so that there's no such subsequence in _`rolls`.

A **sequence of rolls** of length `len` is the result of rolling a `k` sided dice `len` times.

**Example 1:**
    
    
    **Input:** rolls = [4,2,1,2,3,3,2,4,1], k = 4
    **Output:** 3
    **Explanation:** Every sequence of rolls of length 1, [1], [2], [3], [4], can be taken from rolls.
    Every sequence of rolls of length 2, [1, 1], [1, 2], ..., [4, 4], can be taken from rolls.
    The sequence [1, 4, 2] cannot be taken from rolls, so we return 3.
    Note that there are other sequences that cannot be taken from rolls.

**Example 2:**
    
    
    **Input:** rolls = [1,1,2,2], k = 2
    **Output:** 2
    **Explanation:** Every sequence of rolls of length 1, [1], [2], can be taken from rolls.
    The sequence [2, 1] cannot be taken from rolls, so we return 2.
    Note that there are other sequences that cannot be taken from rolls but [2, 1] is the shortest.
    

**Example 3:**
    
    
    **Input:** rolls = [1,1,3,2,2,2,3,3], k = 4
    **Output:** 1
    **Explanation:** The sequence [4] cannot be taken from rolls, so we return 1.
    Note that there are other sequences that cannot be taken from rolls but [4] is the shortest.
    

**Constraints:**

  * `n == rolls.length`
  * `1 <= n <= 10^5`
  * `1 <= rolls[i] <= k <= 10^5`

---

## ☕ Java Solutions

### 💡 Approach 1: 20/6/26 - Sets + Greedy — [`Solution2350_ShortestImpossibleSequenceOfRolls.java`](./Solution2350_ShortestImpossibleSequenceOfRolls.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/shortest-impossible-sequence-of-rolls/solutions/8346777/)_

```java
import java.util.*;

/*
Intuition:
-----------
Instead of trying to build all possible subsequences, think of the rolls as
forming "complete sets" of dice faces.

A complete set is formed when we have seen every value from 1 to k at least once.

Example:
rolls = [4,2,1,2,3,3,2,4,1], k = 4

We can split it greedily as:

[4,2,1,2,3] | [3,2,4,1]

Each part contains all values {1,2,3,4}, so we have 2 complete sets.

Key Observation:
----------------
If we have m complete sets, then EVERY sequence of length m can be formed.

Why?
Suppose we want to form:

[a1, a2, a3, ..., am]

- Pick a1 from the 1st complete set.
- Pick a2 from the 2nd complete set.
- ...
- Pick am from the m-th complete set.

Since every complete set contains all numbers from 1 to k,
the required value is always available.

Therefore:
- m complete sets => every sequence of length m exists.
- We cannot guarantee every sequence of length (m + 1),
  because we would need another complete set.

Hence the answer is:

    completeSets + 1

Greedy:
-------
As soon as we have collected all k faces, we immediately count one
complete set and start building the next one.

This is optimal because once a set already contains all k values,
keeping extra rolls inside it does not help. Those rolls are more useful
for forming future complete sets.

Time Complexity:  O(n)
Space Complexity: O(k)
*/

public class Solution2350_ShortestImpossibleSequenceOfRolls {
    public int shortestSequence(int[] rolls, int k) {
        Set<Integer> set = new HashSet<>();
        int completeSets = 0;

        for(int r : rolls){
            set.add(r);
            if(set.size() == k){
                completeSets++;
                set.clear();
            }
        }

        return completeSets + 1;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2350_ShortestImpossibleSequenceOfRollsTest.java`](../../../../../../test/java/leetcode/arrays/lc_2350_shortest_impossible_sequence_of_rolls/java/Solution2350_ShortestImpossibleSequenceOfRollsTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
