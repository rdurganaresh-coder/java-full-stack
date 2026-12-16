<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #1833 — Maximum Ice Cream Bars

### *Arrays, Hashing & Greedy · Array, Greedy, Sorting, Counting Sort*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1833** | 🟡 Medium | Array, Greedy, Sorting, Counting Sort | [`Solution1833_MaximumIceCreamBars.java`](./Solution1833_MaximumIceCreamBars.java) | [Open Problem](https://leetcode.com/problems/maximum-ice-cream-bars/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

It is a sweltering summer day, and a boy wants to buy some ice cream bars.

At the store, there are `n` ice cream bars. You are given an array `costs` of length `n`, where `costs[i]` is the price of the `i^th` ice cream bar in coins. The boy initially has `coins` coins to spend, and he wants to buy as many ice cream bars as possible. 

**Note:** The boy can buy the ice cream bars in any order.

Return _the**maximum** number of ice cream bars the boy can buy with _`coins` _coins._

You must solve the problem by counting sort.

**Example 1:**
    
    
    **Input:** costs = [1,3,2,4,1], coins = 7
    **Output:** 4
    **Explanation:** The boy can buy ice cream bars at indices 0,1,2,4 for a total price of 1 + 3 + 2 + 1 = 7.
    

**Example 2:**
    
    
    **Input:** costs = [10,6,8,7,7,8], coins = 5
    **Output:** 0
    **Explanation:** The boy cannot afford any of the ice cream bars.
    

**Example 3:**
    
    
    **Input:** costs = [1,6,3,1,2,5], coins = 20
    **Output:** 6
    **Explanation:** The boy can buy all the ice cream bars for a total price of 1 + 6 + 3 + 1 + 2 + 5 = 18.
    

**Constraints:**

  * `costs.length == n`
  * `1 <= n <= 10^5`
  * `1 <= costs[i] <= 10^5`
  * `1 <= coins <= 10^8`

---

## ☕ Java Solutions

### 💡 Approach 1: 19ms | Beats 75.68% 👏 || Easy Approach and Step-by-Step Breakdown 💯🔥 — [`Solution1833_MaximumIceCreamBars.java`](./Solution1833_MaximumIceCreamBars.java)

#### 📝 Explanation

---

**Approach**

1. Create a frequency array where `freq[x]` stores how many ice cream bars cost `x`.
2. Traverse the `costs` array and fill this frequency array.
3. Start checking prices from `1` to `100000`.
4. For every price:

   * If no ice cream bar has that price, skip it.
   * Calculate how many bars of that price I can afford.
   * Buy as many as possible.
   * Update the remaining coins.
5. Keep counting purchased bars.
6. Return the total number of bars bought.

This works because buying cheaper bars first always maximizes the number of bars purchased.

---

_Explanation source: [original post](https://leetcode.com/problems/maximum-ice-cream-bars/solutions/8348565/)_

```java
import java.util.*;

public class Solution1833_MaximumIceCreamBars {
    public int maxIceCream(int[] costs, int coins) {

        final int MAX_COST = 100000;

        int[] freq = new int[MAX_COST + 1];

        for (int cost : costs) {
            freq[cost]++;
        }

        int answer = 0;

        for (int cost = 1; cost <= MAX_COST; cost++) {

            if (freq[cost] == 0) {
                continue;
            }

            int canBuy = Math.min(freq[cost], coins / cost);

            answer += canBuy;

            coins -= canBuy * cost;
        }

        return answer;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1833_MaximumIceCreamBarsTest.java`](../../../../../../test/java/leetcode/arrays/lc_1833_maximum_ice_cream_bars/java/Solution1833_MaximumIceCreamBarsTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
