<a id="top"></a>

[← Back to Backtracking](../../README.md)

<div align="center">

# 🧩 #2178 — Maximum Split of Positive Even Integers

### *Backtracking · Math, Backtracking, Greedy*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2178** | 🟡 Medium | Math, Backtracking, Greedy | [`Solution2178_MaximumSplitOfPositiveEvenIntegers.java`](./Solution2178_MaximumSplitOfPositiveEvenIntegers.java) | [Open Problem](https://leetcode.com/problems/maximum-split-of-positive-even-integers/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an integer `finalSum`. Split it into a sum of a **maximum** number of **unique** positive even integers.

  * For example, given `finalSum = 12`, the following splits are **valid** (unique positive even integers summing up to `finalSum`): `(12)`, `(2 + 10)`, `(2 + 4 + 6)`, and `(4 + 8)`. Among them, `(2 + 4 + 6)` contains the maximum number of integers. Note that `finalSum` cannot be split into `(2 + 2 + 4 + 4)` as all the numbers should be unique.



Return _a list of integers that represent a valid split containing a**maximum** number of integers_. If no valid split exists for `finalSum`, return _an**empty** list_. You may return the integers in **any** order.

**Example 1:**
    
    
    **Input:** finalSum = 12
    **Output:** [2,4,6]
    **Explanation:** The following are valid splits: (12), (2 + 10), (2 + 4 + 6), and (4 + 8).
    (2 + 4 + 6) has the maximum number of integers, which is 3. Thus, we return [2,4,6].
    Note that [2,6,4], [6,2,4], etc. are also accepted.
    

**Example 2:**
    
    
    **Input:** finalSum = 7
    **Output:** []
    **Explanation:** There are no valid splits for the given finalSum.
    Thus, we return an empty array.
    

**Example 3:**
    
    
    **Input:** finalSum = 28
    **Output:** [6,8,2,12]
    **Explanation:** The following are valid splits: (2 + 26), (6 + 8 + 2 + 12), and (4 + 24). 
    (6 + 8 + 2 + 12) has the maximum number of integers, which is 4. Thus, we return [6,8,2,12].
    Note that [10,2,4,12], [6,2,4,16], etc. are also accepted.
    

**Constraints:**

  * `1 <= finalSum <= 10^10`

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution2178_MaximumSplitOfPositiveEvenIntegers.java`](./Solution2178_MaximumSplitOfPositiveEvenIntegers.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Note:** For the rigorous proof of greedy algorithm correctness you can refer to

similar problem: [881. Boats to Save People](https://leetcode.com/problems/boats-to-save-people/discuss/156855/javapython-3-onlogn-code-sorting-greedy-with-greedy-algorithm-proof)

to prove it similarly.

----

1. Starting from smallest positive even, `2`, each iteration deduct it from the `finalSum` and increase by 2, till reach or go beyond `final sum`;
2. Add the remaining part of the `finalSum` to the largest positive to make sure all are distinct.
**Note:** if the remaining part is `0`, then adding it to the largest positive will NOT influence anything; if NOT, then the remaining part must be less than or equal to the largest one, if NOT adding it to the largest one, there will be a **duplicate** number since we have traversed all positive even numbers that are less than or equal to the largest one. e.g.,

\t`finalSum = 32`, and we have increased `i` from `2` to `10` and get `2 + 4 + 6 + 8 + 10 = 30`. Now `finalSum` has deducted `30` and now is `2`, which is less than the next value of `i = 12`. Since we must used up `finalSum`, but putting `finalSum = 2` back into the even number sequence will result duplicates of `2`; In addition, if we add `2` to any number other than the biggest `10`, there will be duplicates also. The only option is adding `2` to the largest one, `10`, to avoid duplicates.

**Analysis:**

Assume there are totally `i` iterations, so `2 + 4 + ... + 2 * i = (2 + 2 * i) * i / 2 =  i * (i + 1) = i + i`<sup>2</sup> `~ finalSum`, get rid of the minor term `i`, we have `i`<sup>2</sup> `~ finalSum`, which means `i ~ finalSum`<sup>0.5</sup>; therefore

Time: `O(n`<sup>0.5</sup>`)`, where `n = finalSum`, space: `O(1)`- excluding return space.

_Explanation source: [original post](https://leetcode.com/problems/maximum-split-of-positive-even-integers/solutions/1783317/)_

```java
import java.util.*;

public class Solution2178_MaximumSplitOfPositiveEvenIntegers {
    public List<Long> maximumEvenSplit(long finalSum) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2178_MaximumSplitOfPositiveEvenIntegersTest.java`](../../../../../../test/java/leetcode/backtracking/lc_2178_maximum_split_of_positive_even_integers/java/Solution2178_MaximumSplitOfPositiveEvenIntegersTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
