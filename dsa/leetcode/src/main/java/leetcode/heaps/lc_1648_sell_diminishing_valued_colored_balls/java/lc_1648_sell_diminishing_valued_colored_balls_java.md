<a id="top"></a>

[← Back to Heaps & Priority Queues](../../README.md)

<div align="center">

# 🧩 #1648 — Sell Diminishing-Valued Colored Balls

### *Heaps & Priority Queues · Array, Math, Binary Search, Greedy, Sorting, Heap (Priority Queue)*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1648** | 🟡 Medium | Array, Math, Binary Search, Greedy, Sorting, Heap (Priority Queue) | [`Solution1648_SellDiminishingValuedColoredBalls.java`](./Solution1648_SellDiminishingValuedColoredBalls.java) | [Open Problem](https://leetcode.com/problems/sell-diminishing-valued-colored-balls/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You have an `inventory` of different colored balls, and there is a customer that wants `orders` balls of **any** color.

The customer weirdly values the colored balls. Each colored ball's value is the number of balls **of that color** you currently have in your `inventory`. For example, if you own `6` yellow balls, the customer would pay `6` for the first yellow ball. After the transaction, there are only `5` yellow balls left, so the next yellow ball is then valued at `5` (i.e., the value of the balls decreases as you sell more to the customer).

You are given an integer array, `inventory`, where `inventory[i]` represents the number of balls of the `i^th` color that you initially own. You are also given an integer `orders`, which represents the total number of balls that the customer wants. You can sell the balls **in any order**.

Return _the**maximum** total value that you can attain after selling _`orders` _colored balls_. As the answer may be too large, return it **modulo**`10^9 + 7`.

**Example 1:**

![](./images/lc_1648_sell_diminishing_valued_colored_balls_img1.gif)
    
    
    **Input:** inventory = [2,5], orders = 4
    **Output:** 14
    **Explanation:** Sell the 1st color 1 time (2) and the 2nd color 3 times (5 + 4 + 3).
    The maximum total value is 2 + 5 + 4 + 3 = 14.
    

**Example 2:**
    
    
    **Input:** inventory = [3,5], orders = 6
    **Output:** 19
    **Explanation:** Sell the 1st color 2 times (3 + 2) and the 2nd color 4 times (5 + 4 + 3 + 2).
    The maximum total value is 3 + 2 + 5 + 4 + 3 + 2 = 19.
    

**Constraints:**

  * `1 <= inventory.length <= 10^5`
  * `1 <= inventory[i] <= 10^9`
  * `1 <= orders <= min(sum(inventory[i]), 10^9)`

---

## ☕ Java Solutions

### 💡 Approach 1: Sell in Layers: Greedy + Math Optimization (O(n log n)) — [`Solution1648_SellDiminishingValuedColoredBalls.java`](./Solution1648_SellDiminishingValuedColoredBalls.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
Instead of selling balls one by one, we sell them in groups of equal values.

- Each color represents a stack, and its size is the current value.

- Selling one ball decreases its value by 1.

- To maximize profit, we always sell the highest value balls first.

So the idea is:

- Sort the inventory

- Traverse from largest to smallest

- Treat values as levels and process them in batches

**Approach**

<!-- Describe your approach to solving the problem. -->
We process the inventory from right to left (largest values first).

At index i:

- Current value = inventory[i]

- Next smaller value = inventory[i-1] (or 0 if i == 0)

- Number of colors at this level = (n - i)

Step 1: Compute full level size

Let:

This means we can reduce all (n - i) colors down by d levels.

Step 2: Two cases
✅ Case 1: Full level can be sold

If x <= orders, we sell all these values.

Profit is:

Update:

❌ Case 2: Partial level

If x > orders, we cannot consume the entire level.

- Full rows we can take:

- Remaining extra balls:

- Profit:

Then stop.

Step 3: Arithmetic Sum Optimization

To compute:

We use:

So:

This avoids iteration and keeps computation O(1) per step.

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
        O(nlogn)

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
        O(1)

_Explanation source: [original post](https://leetcode.com/problems/sell-diminishing-valued-colored-balls/solutions/7654050/)_

```java
import java.util.*;

public class Solution1648_SellDiminishingValuedColoredBalls {
    public int maxProfit(int[] inventory, int orders) {
        Arrays.sort(inventory);
        int n = inventory.length;
        long ans = 0;
        final long MOD = (long)(1e9 + 7);

        for(int i=n-1 ; i>=0 && orders > 0; i--){

            int d = inventory[i] - (i > 0 ? inventory[i-1] : 0);
            long x = 1l*d*(n-i);

            if(x <= orders){
                orders -= x;

                long v = sum(inventory[i]) - sum(inventory[i]-d);

                v = (v*(n-i))%MOD;

                ans = (ans + v)%MOD;
            }
            else{
                int r = orders/(n-i);
                long ext = orders%(n-i);


                long v = sum(inventory[i]) - sum(inventory[i]-r);
                v = (v*(n-i))%MOD;

                ans = (ans + v)%MOD;

                long e = (ext*(inventory[i]-r))%MOD;

                ans = (ans + e)%MOD;

                orders = 0;
            }
        }

        return (int)ans;
    }

    public long sum(int x){
        return ((1l*x)*(x+1))/2;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1648_SellDiminishingValuedColoredBallsTest.java`](../../../../../../test/java/leetcode/heaps/lc_1648_sell_diminishing_valued_colored_balls/java/Solution1648_SellDiminishingValuedColoredBallsTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
