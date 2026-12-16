[← Back to Dynamic Programming](../../README.md)

# 🧩 #983 — Minimum Cost For Tickets (Python)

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

## 🐍 Python Solutions

**Python tests:** [`Solution0983_MinimumCostForTickets_test.py`](../../../../../../test/python/dp/lc_0983_minimum_cost_for_tickets/Solution0983_MinimumCostForTickets_test.py)

### 🐍 Python 1: Pointer With Dp Approach 100% Beats — [`Solution0983_MinimumCostForTickets.py`](./Solution0983_MinimumCostForTickets.py)

#### 📝 Explanation

**🧠 Intuition**

The problem is about minimizing travel costs by choosing between 1-day, 7-day, and 30-day passes. Each pass covers specific durations, and we aim to find the cheapest way to cover all travel days. A **dynamic programming (DP)** approach works well as we can compute the minimum cost incrementally, considering all options for each day.

---

**🛠️ Approach**

1. **📅 Sliding Window for Pass Validity**:
   - Use two pointers, `left7` and `left30`, to track the start of the valid period for 7-day and 30-day passes.
   - Adjust these pointers to ensure they include only the days covered by their respective passes.

2. **📊 Dynamic Programming to Compute Costs**:
   - Create a `dp` array where `dp[i]` represents the minimum cost to cover all travel up to `days[i]`.
   - For each travel day:
     - Calculate the cost of using a **1-day pass**.
     - Calculate the cost of using a **7-day pass**, accounting for all days within the last 7 days.
     - Calculate the cost of using a **30-day pass**, accounting for all days within the last 30 days.
   - Update `dp[i]` with the minimum of these three costs.

3. **🔗 Transition Formula**:
   - If `dp[i]` represents the cost for the day `days[i]`:
     - `cost1 = dp[i-1] + costs[0]` (1-day pass)
     - `cost7 = dp[left7-1] + costs[1]` (7-day pass)
     - `cost30 = dp[left30-1] + costs[2]` (30-day pass)

4. **🧾 Final Answer**:
   - The result is stored in `dp[n-1]`, where `n` is the total number of travel days.

---

**⏱️ Complexity**

- **Time Complexity**:
  $$O(n)$$, where \(n\) is the number of travel days. Each day involves constant-time pointer adjustments and DP updates.

- **Space Complexity**:
  $$O(n)$$, for the `dp` array storing the minimum costs.

_Explanation source: [original post](https://leetcode.com/problems/minimum-cost-for-tickets/solutions/6207507/)_

```python
class Solution0983_MinimumCostForTickets:
    def mincostTickets(self, days: List[int], costs: List[int]) -> int:
        n = len(days)
        left7 = 0
        left30 = 0
        dp = [0] * n

        for right in range(n):
            while days[right] - days[left7] >= 7:
                left7 += 1
            while days[right] - days[left30] >= 30:
                left30 += 1

            cost1 = (dp[right - 1] if right > 0 else 0) + costs[0]
            cost7 = (dp[left7 - 1] if left7 > 0 else 0) + costs[1]
            cost30 = (dp[left30 - 1] if left30 > 0 else 0) + costs[2]

            dp[right] = min(cost1, cost7, cost30)

        return dp[n - 1]
```
