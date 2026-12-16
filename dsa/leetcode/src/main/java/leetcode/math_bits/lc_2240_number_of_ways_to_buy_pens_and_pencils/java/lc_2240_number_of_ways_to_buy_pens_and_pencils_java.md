<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #2240 — Number of Ways to Buy Pens and Pencils

### *Bit Manipulation & Math · Math, Enumeration*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2240** | 🟡 Medium | Math, Enumeration | [`Solution2240_NumberOfWaysToBuyPensAndPencils.java`](./Solution2240_NumberOfWaysToBuyPensAndPencils.java) | [Open Problem](https://leetcode.com/problems/number-of-ways-to-buy-pens-and-pencils/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an integer `total` indicating the amount of money you have. You are also given two integers `cost1` and `cost2` indicating the price of a pen and pencil respectively. You can spend **part or all** of your money to buy multiple quantities (or none) of each kind of writing utensil.

Return _the**number of distinct ways** you can buy some number of pens and pencils._

**Example 1:**
    
    
    **Input:** total = 20, cost1 = 10, cost2 = 5
    **Output:** 9
    **Explanation:** The price of a pen is 10 and the price of a pencil is 5.
    - If you buy 0 pens, you can buy 0, 1, 2, 3, or 4 pencils.
    - If you buy 1 pen, you can buy 0, 1, or 2 pencils.
    - If you buy 2 pens, you cannot buy any pencils.
    The total number of ways to buy pens and pencils is 5 + 3 + 1 = 9.
    

**Example 2:**
    
    
    **Input:** total = 5, cost1 = 10, cost2 = 10
    **Output:** 1
    **Explanation:** The price of both pens and pencils are 10, which cost more than total, so you cannot buy any writing utensils. Therefore, there is only 1 way: buy 0 pens and 0 pencils.
    

**Constraints:**

  * `1 <= total, cost1, cost2 <= 10^6`

---

## ☕ Java Solutions

### 💡 Approach 1: Java Solution in single loop — [`Solution2240_NumberOfWaysToBuyPensAndPencils.java`](./Solution2240_NumberOfWaysToBuyPensAndPencils.java)

#### 📝 Explanation

**Intuition**

We are given a total amount of money and the cost of pens and pencils.

We need to count all possible combinations such that:

   - (pens×cost1)+(pencils×cost2)≤total

Instead of trying every possible pair, we can:

- Fix the number of pens.

- For each valid number of pens, calculate how many pencils we can buy with the remaining money.

This avoids nested loops and keeps the solution efficient.

**Approach**

1) Initialize pens = 0.
2) While the total cost of pens (pens * cost1) is within the budget:
   - Calculate the remaining money:
       - remaining = total - (pens * cost1)
   - The maximum pencils we can buy:
       - remaining / cost2
   - Since we can also buy 0 pencils, we add:
       - (remaining / cost2) + 1
   - Add this to the result.
3) Increment pens and repeat.

4) Return the total count.
**Complexity**

- Time complexity:
    - O(total/cost1​)
- Space complexity:
    - O(1)

_Explanation source: [original post](https://leetcode.com/problems/number-of-ways-to-buy-pens-and-pencils/solutions/7621783/)_

```java
import java.util.*;

public class Solution2240_NumberOfWaysToBuyPensAndPencils {
    public long waysToBuyPensPencils(int total, int cost1, int cost2) {
        long res = 0;
        int pens = 0;
        while(pens*cost1 <= total)
        {
            res += (total-(pens*cost1))/cost2+1;
            pens++;
        }
        return res;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2240_NumberOfWaysToBuyPensAndPencilsTest.java`](../../../../../../test/java/leetcode/math_bits/lc_2240_number_of_ways_to_buy_pens_and_pencils/java/Solution2240_NumberOfWaysToBuyPensAndPencilsTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
