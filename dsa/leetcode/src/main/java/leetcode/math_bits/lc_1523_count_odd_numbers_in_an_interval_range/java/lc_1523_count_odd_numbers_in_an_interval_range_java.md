<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #1523 — Count Odd Numbers in an Interval Range

### *Bit Manipulation & Math · Math*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1523** | 🟢 Easy | Math | [`Solution1523_CountOddNumbersInAnIntervalRange_Approach1.java`](./Solution1523_CountOddNumbersInAnIntervalRange_Approach1.java) · [`Solution1523_CountOddNumbersInAnIntervalRange_Approach2.java`](./Solution1523_CountOddNumbersInAnIntervalRange_Approach2.java) · [`Solution1523_CountOddNumbersInAnIntervalRange_Approach3.java`](./Solution1523_CountOddNumbersInAnIntervalRange_Approach3.java) | [Open Problem](https://leetcode.com/problems/count-odd-numbers-in-an-interval-range/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given two non-negative integers `low` and `high`. Return the _count of odd numbers between_`low` _and_` high` _(inclusive)_.

**Example 1:**
    
    
    **Input:** low = 3, high = 7
    **Output:** 3
    **Explanation:** The odd numbers between 3 and 7 are [3,5,7].

**Example 2:**
    
    
    **Input:** low = 8, high = 10
    **Output:** 1
    **Explanation:** The odd numbers between 8 and 10 are [9].

**Constraints:**

  * `0 <= low <= high <= 10^9`

---

## ☕ Java Solutions

### 💡 Approach 1: O(1) Math trick | Python, C++, Java | with Illustration — [`Solution1523_CountOddNumbersInAnIntervalRange_Approach1.java`](./Solution1523_CountOddNumbersInAnIntervalRange_Approach1.java)

#### 📝 Explanation

**A simple pattern that makes the problem trivial**

Given two non-negative integers `low` and `high`, the task is to return the number of **odd integers** between them, inclusive.

This sounds like a loop problem at first like check every number, test for oddness, increase a counter. But in interviews and competitive programming, we aim for something cleaner, faster and more mathematical.

**Key Insight**

Odd numbers appear **every two steps**:

So, if we know **how many odds exist from 0 to x**, we can find odds in any range.

**Count of odd numbers from 0 to x**

For any integer `x`, the count of odds up to `x` is:

`(x + 1) // 2`

Why?
- If `x` is odd, say 7 → odds are 1,3,5,7 → 4 numbers = (7+1)//2
- If `x` is even, say 10 → odds are 1,3,5,7,9 → 5 numbers = (10+1)//2

This single observation is the heart of the solution.

**Count of odds between `low` and `high`**

To find odds in the range `[low, high]`, compute:

But there's an even cleaner equivalent expression:

This works because `low // 2` directly gives how many odds exist before `low`.

![New Project 91 \[E07EF79\].png](https://assets.leetcode.com/users/images/a108086e-191c-4343-87f3-3a10856b7802_1765070445.8358436.png)

**Final Code**

> ## Note:

* **Python**
  `/` → gives decimal
  `//` → gives integer (floor)

* **C++/Java**
  `/` with integers → already integer division
  No need for `//`

**Time Complexity**

> O(1)

no loops, no overhead, just pure arithmetic.

**Takeaways**

- Works in constant time
- Uses  number theory
- Avoids conditionals and branching

Sometimes the most beautiful solutions come from spotting a pattern, not brute force.

Happy coding!

_Explanation source: [original post](https://leetcode.com/problems/count-odd-numbers-in-an-interval-range/solutions/7396711/)_

```java
import java.util.*;

public class Solution1523_CountOddNumbersInAnIntervalRange_Approach1 {
    public int countOdds(int low, int high) {
        return (high + 1) / 2 - (low / 2);
    }
}
```

### 💡 Approach 2: Question is easy, don't downvote intentionally — [`Solution1523_CountOddNumbersInAnIntervalRange_Approach2.java`](./Solution1523_CountOddNumbersInAnIntervalRange_Approach2.java)

#### 📝 Explanation

Heavy downvotes from the beginning. Several posts on the top disappear if under "top". It seems the downvote-attack to happen.
===
**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
This problem is super easy, but not the reason to downvote others intensionally.
**Approach**

<!-- Describe your approach to solving the problem. -->
Just

rewrite it in 1-liner in different languages
**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
$O(1)$
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
$O(1)$
**Code |C, C++, Java, Rust 0ms**

_Explanation source: [original post](https://leetcode.com/problems/count-odd-numbers-in-an-interval-range/solutions/7396794/)_

```java
import java.util.*;

public class Solution1523_CountOddNumbersInAnIntervalRange_Approach2 {
    public int countOdds(int low, int high) {
         return (high+(high&1)-low+(low&1))>>1;
    }
}
```

### 💡 Approach 3: Count Odd Numbers in an Interval Range | 100% Beats | Java | C++ | Python3 — [`Solution1523_CountOddNumbersInAnIntervalRange_Approach3.java`](./Solution1523_CountOddNumbersInAnIntervalRange_Approach3.java)

#### 📝 Explanation

**Intuition**

In any continuous range of integers, roughly half of the numbers are odd.
We only get one extra odd number when both the starting and ending values are odd.
Using this observation, we can compute the count directly without looping.

**Approach**

1. Calculate how many numbers exist from `low` to `high` using `high - low + 1`.
2. Check if both `low` and `high` are odd.
3. If both are odd, the range contains one extra odd number → return `count/2 + 1`.
4. Otherwise, exactly half of the numbers are odd → return `count/2`.

**Complexity**

- Time complexity: $$O(1)$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: $$O(1)$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/count-odd-numbers-in-an-interval-range/solutions/7396708/)_

```java
import java.util.*;

public class Solution1523_CountOddNumbersInAnIntervalRange_Approach3 {
    public int countOdds(int low, int high) {
       int nums=high-low+1;
       if(low%2!=0 && high%2!=0) return nums/2 + 1;
       else return nums/2;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1523_CountOddNumbersInAnIntervalRange_Approach1Test.java`](../../../../../../test/java/leetcode/math_bits/lc_1523_count_odd_numbers_in_an_interval_range/java/Solution1523_CountOddNumbersInAnIntervalRange_Approach1Test.java)
- [`Solution1523_CountOddNumbersInAnIntervalRange_Approach2Test.java`](../../../../../../test/java/leetcode/math_bits/lc_1523_count_odd_numbers_in_an_interval_range/java/Solution1523_CountOddNumbersInAnIntervalRange_Approach2Test.java)
- [`Solution1523_CountOddNumbersInAnIntervalRange_Approach3Test.java`](../../../../../../test/java/leetcode/math_bits/lc_1523_count_odd_numbers_in_an_interval_range/java/Solution1523_CountOddNumbersInAnIntervalRange_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
