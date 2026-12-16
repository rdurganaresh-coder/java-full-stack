<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #983 — Minimum Cost For Tickets

### *Dynamic Programming · Array, Dynamic Programming*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#983** | 🟡 Medium | Array, Dynamic Programming | [`Solution0983_MinimumCostForTickets_Approach1.java`](./Solution0983_MinimumCostForTickets_Approach1.java) · [`Solution0983_MinimumCostForTickets_Approach2.java`](./Solution0983_MinimumCostForTickets_Approach2.java) · [`Solution0983_MinimumCostForTickets_Approach3.java`](./Solution0983_MinimumCostForTickets_Approach3.java) | [Open Problem](https://leetcode.com/problems/minimum-cost-for-tickets/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You have planned some train traveling one year in advance. The days of the year in which you will travel are given as an integer array `days`. Each day is an integer from `1` to `365`.

Train tickets are sold in **three different ways** :

  * a **1-day** pass is sold for `costs[0]` dollars,
  * a **7-day** pass is sold for `costs[1]` dollars, and
  * a **30-day** pass is sold for `costs[2]` dollars.



The passes allow that many days of consecutive travel.

  * For example, if we get a **7-day** pass on day `2`, then we can travel for `7` days: `2`, `3`, `4`, `5`, `6`, `7`, and `8`.



Return _the minimum number of dollars you need to travel every day in the given list of days_.

**Example 1:**
    
    
    **Input:** days = [1,4,6,7,8,20], costs = [2,7,15]
    **Output:** 11
    **Explanation:** For example, here is one way to buy passes that lets you travel your travel plan:
    On day 1, you bought a 1-day pass for costs[0] = $2, which covered day 1.
    On day 3, you bought a 7-day pass for costs[1] = $7, which covered days 3, 4, ..., 9.
    On day 20, you bought a 1-day pass for costs[0] = $2, which covered day 20.
    In total, you spent $11 and covered all the days of your travel.
    

**Example 2:**
    
    
    **Input:** days = [1,2,3,4,5,6,7,8,9,10,30,31], costs = [2,7,15]
    **Output:** 17
    **Explanation:** For example, here is one way to buy passes that lets you travel your travel plan:
    On day 1, you bought a 30-day pass for costs[2] = $15 which covered days 1, 2, ..., 30.
    On day 31, you bought a 1-day pass for costs[0] = $2 which covered day 31.
    In total, you spent $17 and covered all the days of your travel.
    

**Constraints:**

  * `1 <= days.length <= 365`
  * `1 <= days[i] <= 365`
  * `days` is in strictly increasing order.
  * `costs.length == 3`
  * `1 <= costs[i] <= 1000`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution0983_MinimumCostForTickets_Approach1.java`](./Solution0983_MinimumCostForTickets_Approach1.java)

```java
import java.util.*;

public class Solution0983_MinimumCostForTickets_Approach1 {
    HashSet<Integer> isTravelNeeded = new HashSet<>();

    private int solve(int[] dp, int[] days, int[] costs, int currDay) {
        // If we have iterated over travel days, return 0.
        if (currDay > days[days.length - 1]) {
            return 0;
        }

        // If we don't need to travel on this day, move on to next day.
        if (!isTravelNeeded.contains(currDay)) {
            return solve(dp, days, costs, currDay + 1);
        }

        // If already calculated, return from here with the stored answer.
        if (dp[currDay] != -1) {
            return dp[currDay];
        }

        int oneDay = costs[0] + solve(dp, days, costs, currDay + 1);
        int sevenDay = costs[1] + solve(dp, days, costs, currDay + 7);
        int thirtyDay = costs[2] + solve(dp, days, costs, currDay + 30);

        // Store the cost with the minimum of the three options.
        return dp[currDay] = Math.min(oneDay, Math.min(sevenDay, thirtyDay));
    }

    public int mincostTickets(int[] days, int[] costs) {
        // The last day on which we need to travel.
        int lastDay = days[days.length - 1];
        int dp[] = new int[lastDay + 1];
        Arrays.fill(dp, -1);

        // Mark the days on which we need to travel.
        for (int day : days) {
            isTravelNeeded.add(day);
        }

        return solve(dp, days, costs, 1);
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution0983_MinimumCostForTickets_Approach2.java`](./Solution0983_MinimumCostForTickets_Approach2.java)

```java
import java.util.*;

public class Solution0983_MinimumCostForTickets_Approach2 {
    public int mincostTickets(int[] days, int[] costs) {
        // The last day on which we need to travel.
        int lastDay = days[days.length - 1];
        int dp[] = new int[lastDay + 1];
        Arrays.fill(dp, 0);

        int i = 0;
        for (int day = 1; day <= lastDay; day++) {
            // If we don't need to travel on this day, the cost won't change.
            if (day < days[i]) {
                dp[day] = dp[day - 1];
            } else {
                // Buy a pass on this day, and move on to the next travel day.
                i++;
                // Store the cost with the minimum of the three options.
                dp[day] = Math.min(dp[day - 1] + costs[0],
                        Math.min(dp[Math.max(0, day - 7)] + costs[1],
                                dp[Math.max(0, day - 30)] + costs[2]));
            }
        }

        return dp[lastDay];
    }
}
```

### 💡 Approach 3: ✅EASY 100% BEATS PROOF🔥 || 🌟JAVA DETAILED EXPLAINED ||💡CONCISE CODE FOR BEGINNERS — [`Solution0983_MinimumCostForTickets_Approach3.java`](./Solution0983_MinimumCostForTickets_Approach3.java)

#### 📝 Explanation

---
**Proof 📝**

---
**Problem Analysis 🧠**

We want to minimize the cost of train travel based on specific days (`days` array) and ticket types (1-day, 7-day, 30-day passes with costs in the `costs` array). Each ticket allows traveling for its duration, and the goal is to calculate the minimum amount required to cover all travel days.

---

**Intuition 💡**

This is a classic **Dynamic Programming** problem:
- Each travel day has a "cost state" influenced by the costs of previous days.
- We need to decide, for each travel day, which ticket (1-day, 7-day, or 30-day) provides the lowest cost.
By building up the solution iteratively using a `dp` array, we ensure we make optimal decisions for all travel days.

---

**Approach 🛠️**

**1. **Preprocessing**

   - Use a `boolean[] travelDay` to mark the days you will travel for quick lookup.
   - Create a `dp` array where `dp[i]` represents the minimum cost to cover up to day `i`.

**2. **Dynamic Programming Transition**

   - For each day `i`:
     - If it's not a travel day, the cost is the same as the previous day: `dp[i] = dp[i-1]`.
     - Otherwise:
       - Consider a 1-day pass: `dp[i] = dp[i-1] + costs[0]`.
       - Consider a 7-day pass: `dp[i] = dp[max(0, i-7)] + costs[1]`.
       - Consider a 30-day pass: `dp[i] = dp[max(0, i-30)] + costs[2]`.
     - Take the **minimum of these three options**.

**3. **Final Result**

   - Return `dp[maxDay]`, where `maxDay` is the last travel day.

---

**Complexity Analysis 📊**

- ### Time Complexity:
  - O(n + d), where `n = maxDay` (maximum day value in `days`) and `d = days.length`.
  - This includes marking travel days (`O(d)`) and iterating through all days up to `maxDay` (`O(n)`).

- ### Space Complexity:
  - O(n), due to the `dp` array and the `travelDay` array of size `maxDay + 1`.

---

**Concept of Tags Used 🔖**

1. **Dynamic Programming**:
   - We use a `dp` array to compute the minimum cost iteratively.
2. **Array Manipulation**:
   - `travelDay` is used to efficiently check travel days.
3. **Greedy Decisions**:
   - Choosing the minimum cost at each step is a form of greedy optimization combined with DP.

---

**Code 📝**

_Explanation source: [original post](https://leetcode.com/problems/minimum-cost-for-tickets/solutions/6207059/)_

```java
import java.util.*;

public class Solution0983_MinimumCostForTickets_Approach3 {
    public int mincostTickets(int[] days, int[] costs) {
        int maxDay = days[days.length - 1];
        boolean[] travelDay = new boolean[maxDay + 1];

        for (int day : days)
            travelDay[day] = true;

        int[] dp = new int[maxDay + 1];
        dp[0] = 0;

        for (int i = 1; i <= maxDay; i++) {
            if (!travelDay[i]) {
                dp[i] = dp[i - 1];
                continue;
            }

            dp[i] = costs[0] + dp[i - 1];
            dp[i] = Math.min(dp[Math.max(0, i - 7)] + costs[1], dp[i]);
            dp[i] = Math.min(dp[Math.max(0, i - 30)] + costs[2], dp[i]);
        }

        return dp[maxDay];
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0983_MinimumCostForTickets_Approach1Test.java`](../../../../../../test/java/leetcode/dp/lc_0983_minimum_cost_for_tickets/java/Solution0983_MinimumCostForTickets_Approach1Test.java)
- [`Solution0983_MinimumCostForTickets_Approach2Test.java`](../../../../../../test/java/leetcode/dp/lc_0983_minimum_cost_for_tickets/java/Solution0983_MinimumCostForTickets_Approach2Test.java)
- [`Solution0983_MinimumCostForTickets_Approach3Test.java`](../../../../../../test/java/leetcode/dp/lc_0983_minimum_cost_for_tickets/java/Solution0983_MinimumCostForTickets_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
