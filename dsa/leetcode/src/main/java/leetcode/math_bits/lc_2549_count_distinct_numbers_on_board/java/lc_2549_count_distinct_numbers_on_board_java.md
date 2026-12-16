<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #2549 — Count Distinct Numbers on Board

### *Bit Manipulation & Math · Array, Hash Table, Math, Simulation*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2549** | 🟢 Easy | Array, Hash Table, Math, Simulation | [`Solution2549_CountDistinctNumbersOnBoard.java`](./Solution2549_CountDistinctNumbersOnBoard.java) | [Open Problem](https://leetcode.com/problems/count-distinct-numbers-on-board/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a positive integer `n`, that is initially placed on a board. Every day, for `10^9` days, you perform the following procedure:

  * For each number `x` present on the board, find all numbers `1 <= i <= n` such that `x % i == 1`.
  * Then, place those numbers on the board.



Return _the number of**distinct** integers present on the board after_ `10^9` _days have elapsed_.

**Note:**

  * Once a number is placed on the board, it will remain on it until the end.
  * `%` stands for the modulo operation. For example, `14 % 3` is `2`.



**Example 1:**
    
    
    **Input:** n = 5
    **Output:** 4
    **Explanation:** Initially, 5 is present on the board. 
    The next day, 2 and 4 will be added since 5 % 2 == 1 and 5 % 4 == 1. 
    After that day, 3 will be added to the board because 4 % 3 == 1. 
    At the end of a billion days, the distinct numbers on the board will be 2, 3, 4, and 5. 
    

**Example 2:**
    
    
    **Input:** n = 3
    **Output:** 2
    **Explanation:** 
    Since 3 % 2 == 1, 2 will be added to the board. 
    After a billion days, the only two distinct numbers on the board are 2 and 3. 
    

**Constraints:**

  * `1 <= n <= 100`

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution2549_CountDistinctNumbersOnBoard.java`](./Solution2549_CountDistinctNumbersOnBoard.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Conclusion**

If `n > 1`, we can get 2,3,4...n finally.
If `n == 1`, we can only get 1.
<br>

**Intuition**

"for 10^9 days", it\'s quite a long duration.
And `n` is much smaller than the number of days.

It\'s a brain-teaser,
the duration is long enough to generate all cards.
<br>

**Prove**

Assume `n` is on the board,
`n % (n - 1) == 1` if `n > 2`,
so `n - 1` will be on the board,
then `n - 2` will be on the board,
same for `n - 3`,`n - 4` .... `3`, `2`.

So for any `n > 1`,
`2,3,4...n` will be on the board finally,
we return `n - 1`

For `n = 1` at first,
nothing happens,
we return 1.

So we can `return n > 1 ? n - 1 : 1;`
also we can `return max(n - 1, 1);`
<br>

**Complexity**

Time `O(1)`
Space `O(1)`
<br>

**Java**

**C++**

**Python**

_Explanation source: [original post](https://leetcode.com/problems/count-distinct-numbers-on-board/solutions/3111651/)_

```java
import java.util.*;

public class Solution2549_CountDistinctNumbersOnBoard {
    public int distinctIntegers(int n) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2549_CountDistinctNumbersOnBoardTest.java`](../../../../../../test/java/leetcode/math_bits/lc_2549_count_distinct_numbers_on_board/java/Solution2549_CountDistinctNumbersOnBoardTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
