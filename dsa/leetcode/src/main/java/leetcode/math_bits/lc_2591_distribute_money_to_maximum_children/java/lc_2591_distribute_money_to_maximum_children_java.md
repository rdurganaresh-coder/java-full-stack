<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #2591 — Distribute Money to Maximum Children

### *Bit Manipulation & Math · Math, Greedy*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2591** | 🟢 Easy | Math, Greedy | [`Solution2591_DistributeMoneyToMaximumChildren.java`](./Solution2591_DistributeMoneyToMaximumChildren.java) | [Open Problem](https://leetcode.com/problems/distribute-money-to-maximum-children/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an integer `money` denoting the amount of money (in dollars) that you have and another integer `children` denoting the number of children that you must distribute the money to.

You have to distribute the money according to the following rules:

  * All money must be distributed.
  * Everyone must receive at least `1` dollar.
  * Nobody receives `4` dollars.



Return _the**maximum** number of children who may receive **exactly** _`8` _dollars if you distribute the money according to the aforementioned rules_. If there is no way to distribute the money, return `-1`.

**Example 1:**
    
    
    **Input:** money = 20, children = 3
    **Output:** 1
    **Explanation:** 
    The maximum number of children with 8 dollars will be 1. One of the ways to distribute the money is:
    - 8 dollars to the first child.
    - 9 dollars to the second child. 
    - 3 dollars to the third child.
    It can be proven that no distribution exists such that number of children getting 8 dollars is greater than 1.
    

**Example 2:**
    
    
    **Input:** money = 16, children = 2
    **Output:** 2
    **Explanation:** Each child can be given 8 dollars.
    

**Constraints:**

  * `1 <= money <= 200`
  * `2 <= children <= 30`

---

## ☕ Java Solutions

### 💡 Approach 1: Easy Solution | All Edge Cases Explained with Examples — [`Solution2591_DistributeMoneyToMaximumChildren.java`](./Solution2591_DistributeMoneyToMaximumChildren.java)

#### 📝 Explanation

**Approach**

<!-- Describe your approach to solving the problem. -->
- Initially, we compute the `moneyLeft = money - children`
- If `moneyLeft < 0` then we return -1
- Else if `(moneyLeft / 7 == children && moneyLeft % 7 == 0)` then we return `children`
- Else if `moneyLeft / 7 == children - 1 && moneyLeft % 7 == 3` then we return `children - 2`
- Else we return `min(children - 1, moneyLeft / 7)`

Scroll down to understand each condition with example-based explanation.

**Edge-Cases Explanation**

As per the requirements, every child must get some money, *i.e.,* every child must get at least 1 dollar.

So initially, we distribute 1 dollar to every child and then define the edge cases.

Let's discuss the possible edge cases after distributing 1 dollar to every child.

Note: These conditions are checked in an order such that once one condition is satisfied, the other conditions cannot be true.

- Edge Case - 1
    When money is less than the children we return -1. Money cannot be distributed at all

- Edge Case - 2
    When the remaining money can be distributed in a way that every child gets exactly 8 dollars and no money is left after that. In this case, the moneyLeft will be exactly divisble by 7 and the remainder will be 0. Thus, we return children since each children gets 8 dollars

- Edge Case - 3
    When the remaining money cannot be distributed in a way that every child gets exactly 8 dollars. But if the number of children getting 8 dollars is maximized, then at least one children gets exactly 4 dollars (not allowed as per the description). Since we have already distributed 1 dollar, we will consider 3 as the threshold value to check if a child gets exactly 4 dollars

- Edge Case - 4
    This edge case considers two situations. If not every child can get 8 dollars but nobody gets exactly 4 dollars as well. And the second situation is when no children can get exactly 8 dollars. In this case, we return the minimum value out of the two situation `return min(children - 1, moneyLeft / 7)`

_Explanation source: [original post](https://leetcode.com/problems/distribute-money-to-maximum-children/solutions/7516836/)_

```java
import java.util.*;

public class Solution2591_DistributeMoneyToMaximumChildren {
    public int distMoney(int money, int children) {
        // every child gets 1 dollar
        int moneyLeft = money - children; 

        // if money cannot be distributed to all children
        if(moneyLeft < 0) 
            return -1; 

        // if all children can get 8 dollars
        if(moneyLeft / 7 == children && moneyLeft % 7 == 0) 
            return children;

        // if a child can get 4 dollars 
        if(moneyLeft / 7 == children - 1 && moneyLeft % 7 == 3)
            return children - 2;
        
        // if not every child gets 8 dollars and nobody gets 4 dollars
        int count = (children - 1) < (moneyLeft / 7) ? (children - 1) : (moneyLeft / 7);
        return count;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2591_DistributeMoneyToMaximumChildrenTest.java`](../../../../../../test/java/leetcode/math_bits/lc_2591_distribute_money_to_maximum_children/java/Solution2591_DistributeMoneyToMaximumChildrenTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
