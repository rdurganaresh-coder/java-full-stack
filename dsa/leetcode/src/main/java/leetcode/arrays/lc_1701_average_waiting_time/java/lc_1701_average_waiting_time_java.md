<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #1701 — Average Waiting Time

### *Arrays, Hashing & Greedy · Array, Simulation*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1701** | 🟡 Medium | Array, Simulation | [`Solution1701_AverageWaitingTime.java`](./Solution1701_AverageWaitingTime.java) | [Open Problem](https://leetcode.com/problems/average-waiting-time/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

There is a restaurant with a single chef. You are given an array `customers`, where `customers[i] = [arrival_i, time_i]:`

  * `arrival_i` is the arrival time of the `i^th` customer. The arrival times are sorted in **non-decreasing** order.
  * `time_i` is the time needed to prepare the order of the `i^th` customer.



When a customer arrives, he gives the chef his order, and the chef starts preparing it once he is idle. The customer waits till the chef finishes preparing his order. The chef does not prepare food for more than one customer at a time. The chef prepares food for customers **in the order they were given in the input**.

Return _the**average** waiting time of all customers_. Solutions within `10^-5` from the actual answer are considered accepted.

**Example 1:**
    
    
    **Input:** customers = [[1,2],[2,5],[4,3]]
    **Output:** 5.00000
    **Explanation:** 1) The first customer arrives at time 1, the chef takes his order and starts preparing it immediately at time 1, and finishes at time 3, so the waiting time of the first customer is 3 - 1 = 2.
    2) The second customer arrives at time 2, the chef takes his order and starts preparing it at time 3, and finishes at time 8, so the waiting time of the second customer is 8 - 2 = 6.
    3) The third customer arrives at time 4, the chef takes his order and starts preparing it at time 8, and finishes at time 11, so the waiting time of the third customer is 11 - 4 = 7.
    So the average waiting time = (2 + 6 + 7) / 3 = 5.
    

**Example 2:**
    
    
    **Input:** customers = [[5,2],[5,4],[10,3],[20,1]]
    **Output:** 3.25000
    **Explanation:** 1) The first customer arrives at time 5, the chef takes his order and starts preparing it immediately at time 5, and finishes at time 7, so the waiting time of the first customer is 7 - 5 = 2.
    2) The second customer arrives at time 5, the chef takes his order and starts preparing it at time 7, and finishes at time 11, so the waiting time of the second customer is 11 - 5 = 6.
    3) The third customer arrives at time 10, the chef takes his order and starts preparing it at time 11, and finishes at time 14, so the waiting time of the third customer is 14 - 10 = 4.
    4) The fourth customer arrives at time 20, the chef takes his order and starts preparing it immediately at time 20, and finishes at time 21, so the waiting time of the fourth customer is 21 - 20 = 1.
    So the average waiting time = (2 + 6 + 4 + 1) / 4 = 3.25.
    

**Constraints:**

  * `1 <= customers.length <= 10^5`
  * `1 <= arrival_i, time_i <= 10^4`
  * `arrival_i <= arrival_i+1`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution1701_AverageWaitingTime.java`](./Solution1701_AverageWaitingTime.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

<blockquote>
        <p>
            <b>
                Our greatest weakness lies in giving up. The most certain way to succeed is always to try just one more time.
            </b>
        </p>
        <p>
            --- Thomas A. Edison ---
        </p>
</blockquote>

**\uD83D\uDC51Problem Explanation and Understanding**

**\uD83C\uDFAF Problem Description**

You are given a list of lists that contains two elements. Each list represent customer where first element - time of customer arrival and the second - how much time we need to cook his order. We know that list sorted by arrival time in non-decreasing order and that chef can cook only 1 dish at once. So, we want to find average waiting time for customers (i.e. sum (`time_customer_received_order - time_customer_arrived`) / `len(customers)`)

**\uD83D\uDCE5\u2935\uFE0F Input**

- Array `customers` where every element - list of 2 elements.

**\uD83D\uDCE4\u2934\uFE0F Output**

Average waiting time for customers

---

**1\uFE0F\u20E3\uD83E\uDDE0 Approach: Greedy Simulation**

**\uD83E\uDD14 Intuition**

- The first thing I asked myself is how would I do it if I were this chef? When every customer arrives there\'s two options:
    - I am now cooking other order so I\'ll start this as soon as I do all others.
    - I am idle now so I imediately start this order
- We can actualy go through array of customers every time updating variable that keeps time when we\'ll finish previous order (and so by this time we\'ll already finished all others)
- We\'re starting prepare first order as soon as first customer arrive (so for first customer waiting time is `time_for_cooking_customer_order`)
- For every customer we want to start cook his dish at `MAX` between time he arrived and time we finish all other orders. If we finish all orders by time 5 and customer arrived at time 6 - well, we start cook his order at time six, if we finish all orders by time 6 and customer arrived at time 5 - well, we start cook his order at time 5.

**\uD83D\uDC69\uD83C\uDFFB\u200D\uD83D\uDCBB Coding**

- Initialize `n` with the length of the `customers` list, representing the number of customers.
- Initialize `time_waiting` with the cooking time of the first customer.
- Initialize `finished_prev` with the sum of the arrival time and cooking time of the first customer, representing the time the first dish is finished.
- Start a loop that iterates through the rest of the customers, starting from the second customer. In the loop:
    - Calculate the start cooking time as the maximum of the current customer\'s arrival time and the time the previous dish finished.
    - Calculate the end time of the current dish by adding the cooking time to the start cooking time.
    - Update `finished_prev` to the current dish\'s end time (we know for sure that before we started this dish we finished all others, so every time we use `finished_prev` we know we finish all previous orders).
    - Add the waiting time for the current customer (end time - arrival time) to `time_waiting`.
- Return the average waiting time by dividing the total waiting time by the number of customers.

**\uD83D\uDCD2 Complexity Analysis**

- \u23F0 Time complexity: O(n), since we ho through each element in `customers` once
- \uD83E\uDDFA Space complexity: O(1), since no extra space is used

**\uD83D\uDCBB Code**

**\uD83D\uDCA1\uD83D\uDCA1\uD83D\uDCA1I encourage you to check out [my profile](https://leetcode.com/heir-of-god/) and [Project-S](https://github.com/Heir-of-God/Project-S) project for detailed explanations and code for different problems (not only Leetcode). Happy coding and learning!\uD83D\uDCDA**

**Please consider *upvote*\u2B06\uFE0F\u2B06\uFE0F\u2B06\uFE0F because I try really hard not just to put here my code and rewrite testcase to show that it works but explain you WHY it works and HOW. Thank you\u2764\uFE0F**

**If you have any doubts or questions feel free to ask them in comments. I will be glad to help you with understanding\u2764\uFE0F\u2764\uFE0F\u2764\uFE0F**

_Explanation source: [original post](https://leetcode.com/problems/average-waiting-time/solutions/5444540/)_

```java
import java.util.*;

public class Solution1701_AverageWaitingTime {

    public double averageWaitingTime(int[][] customers) {
        int nextIdleTime = 0;
        long netWaitTime = 0;

        for (int i = 0; i < customers.length; i++) {
            // The next idle time for the chef is given by the time of delivery
            // of current customer's order.
            nextIdleTime = Math.max(customers[i][0], nextIdleTime) +
            customers[i][1];

            // The wait time for the current customer is the difference between
            // his delivery time and arrival time.
            netWaitTime += nextIdleTime - customers[i][0];
        }

        // Divide by total customers to get average.
        double averageWaitTime = (double) netWaitTime / customers.length;
        return averageWaitTime;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1701_AverageWaitingTimeTest.java`](../../../../../../test/java/leetcode/arrays/lc_1701_average_waiting_time/java/Solution1701_AverageWaitingTimeTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
