<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #2008 — Maximum Earnings From Taxi

### *Dynamic Programming · Array, Hash Table, Binary Search, Dynamic Programming, Sorting*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2008** | 🟡 Medium | Array, Hash Table, Binary Search, Dynamic Programming, Sorting | [`Solution2008_MaximumEarningsFromTaxi.java`](./Solution2008_MaximumEarningsFromTaxi.java) | [Open Problem](https://leetcode.com/problems/maximum-earnings-from-taxi/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

There are `n` points on a road you are driving your taxi on. The `n` points on the road are labeled from `1` to `n` in the direction you are going, and you want to drive from point `1` to point `n` to make money by picking up passengers. You cannot change the direction of the taxi.

The passengers are represented by a **0-indexed** 2D integer array `rides`, where `rides[i] = [start_i, end_i, tip_i]` denotes the `i^th` passenger requesting a ride from point `start_i` to point `end_i` who is willing to give a `tip_i` dollar tip.

For**each** passenger `i` you pick up, you **earn** `end_i - start_i + tip_i` dollars. You may only drive **at most one** passenger at a time.

Given `n` and `rides`, return _the**maximum** number of dollars you can earn by picking up the passengers optimally._

**Note:** You may drop off a passenger and pick up a different passenger at the same point.

**Example 1:**
    
    
    **Input:** n = 5, rides = [_[2,5,4]_ ,[1,5,1]]
    **Output:** 7
    **Explanation:** We can pick up passenger 0 to earn 5 - 2 + 4 = 7 dollars.
    

**Example 2:**
    
    
    **Input:** n = 20, rides = [[1,6,1],_[3,10,2]_ ,_[10,12,3]_ ,[11,12,2],[12,15,2],_[13,18,1]_]
    **Output:** 20
    **Explanation:** We will pick up the following passengers:
    - Drive passenger 1 from point 3 to point 10 for a profit of 10 - 3 + 2 = 9 dollars.
    - Drive passenger 2 from point 10 to point 12 for a profit of 12 - 10 + 3 = 5 dollars.
    - Drive passenger 5 from point 13 to point 18 for a profit of 18 - 13 + 1 = 6 dollars.
    We earn 9 + 5 + 6 = 20 dollars in total.

**Constraints:**

  * `1 <= n <= 10^5`
  * `1 <= rides.length <= 3 * 10^4`
  * `rides[i].length == 3`
  * `1 <= start_i < end_i <= n`
  * `1 <= tip_i <= 10^5`

---

## ☕ Java Solutions

### 💡 Approach 1: 97.62% Beats | ✅ Fast and Clear with Iterations in Tables and Step-by-Step Explanations — [`Solution2008_MaximumEarningsFromTaxi.java`](./Solution2008_MaximumEarningsFromTaxi.java)

#### 📝 Explanation

> Important: When solving logical problems, especially on LeetCode, it is extremely important to understand every detail of the condition and keep all the necessary information in memory throughout the solution. This is the key to finding the right approach.
**Approach**

**🎯 The Gist of the Task:**

Imagine you're running a taxi service, and you want to maximize your earnings along a route with `n` stops. You're given a list of potential rides (`rides`) with their start, end locations, and tip. This code figures out the best combination of rides to take to make the most money. It's like planning the perfect taxi route to become the richest driver in town! 🚕💰

**📜 Code with Comments:**

**✨ Iteration Table:**

Let's say: `n = 5, rides = [[1, 2, 3], [2, 3, 4], [1, 4, 2], [3, 5, 1]]`

| Stop (i) | endI[i]      | dp[i-1] | ride (r)      | Profit (r[1] - r[0] + r[2]) | dp[r[0]] | dp[i] (Math.max) |
| :------- | :------------- | :------ | :------------ | :------------------------- | :------- | :--------------- |
| 1        | []             | 0       | -            | -                          | -        | 0                |
| 2        | \[1, 2, 3]    | 0       | \[1, 2, 3]   | 2 - 1 + 3 = 4              | 0        | 4                |
| 3        | \[2, 3, 4]    | 4       | \[2, 3, 4]   | 3 - 2 + 4 = 5              | 4        | 9                |
| 4        | \[1, 4, 2]    | 9       | \[1, 4, 2]   | 4 - 1 + 2 = 5              | 0        | 9                |
| 5        | \[3, 5, 1]    | 9       | \[3, 5, 1]   | 5 - 3 + 1 = 3              | 9        | 12               |

**⏱️ Time and Space Complexity (Simplified):**

*   **Time Complexity:** O(N + M), where N is the number of stops (`n`) and M is the number of rides (`rides.length`).  We iterate through the stops once (O(N)) and for each stop, we iterate through the rides ending at that stop (O(M) in total across all stops).  It's like visiting each city on your route once and checking the rides that end there. 🗺️
*   **Space Complexity:** O(N + M). We use O(N) space for the `dp` array and O(M) space for the `endI` list (in the worst case, where all rides end at different stops). It's like having a map with the cities and a list of all the taxi rides. 🗺️📝

**Actions:**

1.  **Initialization:** Sets up the `dp` array and `endI` list.
2.  **Ride Grouping:** Organizes rides by their end locations.
3.  **Dynamic Programming:** Iterates through each stop, calculating the maximum earnings possible by either continuing from the previous stop or ending a ride at the current stop.
4.  **Return Result:** Returns the maximum earnings at the final stop.

_Explanation source: [original post](https://leetcode.com/problems/maximum-earnings-from-taxi/solutions/6934142/)_

```java
import java.util.*;

public class Solution2008_MaximumEarningsFromTaxi {  
    public long maxTaxiEarnings(int n, int[][] rides) {  
        long[] dp = new long[n + 1];  // 🏦 Create a DP array to store max earnings at each stop.
        // dp[i] will store the maximum earnings at stop 'i'.

        List<int[]>[] endI = new List[n + 1];  // 🚏 Create an array of lists to store rides ending at each stop.
        // endI[i] will store all rides ending at stop 'i'.
        Arrays.setAll(endI, i -> i == 0 ? null : new ArrayList<>()); // 🛠️ Initialize the array of lists.
        // Except for index 0 (which we don't use), create an empty ArrayList for each stop.

        for (int[] r : rides) endI[r[1]].add(r);  // 📝 Populate the array of lists with the rides.
        // For each ride, add it to the list of rides ending at its end location.

        for (int i = 1; i <= n; i++) {  // 📍 Loop through each stop from 1 to n.
            dp[i] = dp[i - 1];  // 🚶‍♀️ Initialize the earnings at this stop to be the same as the previous stop.
            // If we don't end any ride at this stop, our earnings remain the same.
            for (int[] r : endI[i]) {  // 🔄 Loop through each ride ending at this stop.
                dp[i] = Math.max(dp[i], dp[r[0]] + r[1] - r[0] + r[2]);  // 💰 Update the maximum earnings if we end a ride here.
                // dp[r[0]] is the max earnings at the start of this ride.
                // r[1] - r[0] + r[2] is the profit we make from this ride.
                // We take the maximum of the current earnings and the earnings from ending the ride here.
            }
        }

        return dp[n];  // ✅ Return the maximum earnings at the final stop (n).
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2008_MaximumEarningsFromTaxiTest.java`](../../../../../../test/java/leetcode/dp/lc_2008_maximum_earnings_from_taxi/java/Solution2008_MaximumEarningsFromTaxiTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
