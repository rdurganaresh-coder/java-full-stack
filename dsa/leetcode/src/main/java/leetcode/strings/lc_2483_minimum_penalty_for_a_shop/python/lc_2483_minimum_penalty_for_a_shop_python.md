[← Back to Strings](../../README.md)

# 🧩 #2483 — Minimum Penalty for a Shop (Python)

## 📖 Problem Statement

You are given the customer visit log of a shop represented by a **0-indexed** string `customers` consisting only of characters `'N'` and `'Y'`:

  * if the `i^th` character is `'Y'`, it means that customers come at the `i^th` hour
  * whereas `'N'` indicates that no customers come at the `i^th` hour.



If the shop closes at the `j^th` hour (`0 <= j <= n`), the **penalty** is calculated as follows:

  * For every hour when the shop is open and no customers come, the penalty increases by `1`.
  * For every hour when the shop is closed and customers come, the penalty increases by `1`.



Return _the**earliest** hour at which the shop must be closed to incur a **minimum** penalty._

**Note** that if a shop closes at the `j^th` hour, it means the shop is closed at the hour `j`.

**Example 1:**
    
    
    **Input:** customers = "YYNY"
    **Output:** 2
    **Explanation:** 
    - Closing the shop at the 0^th hour incurs in 1+1+0+1 = 3 penalty.
    - Closing the shop at the 1^st hour incurs in 0+1+0+1 = 2 penalty.
    - Closing the shop at the 2^nd hour incurs in 0+0+0+1 = 1 penalty.
    - Closing the shop at the 3^rd hour incurs in 0+0+1+1 = 2 penalty.
    - Closing the shop at the 4^th hour incurs in 0+0+1+0 = 1 penalty.
    Closing the shop at 2^nd or 4^th hour gives a minimum penalty. Since 2 is earlier, the optimal closing time is 2.
    

**Example 2:**
    
    
    **Input:** customers = "NNNNN"
    **Output:** 0
    **Explanation:** It is best to close the shop at the 0^th hour as no customers arrive.

**Example 3:**
    
    
    **Input:** customers = "YYYY"
    **Output:** 4
    **Explanation:** It is best to close the shop at the 4^th hour as customers arrive at each hour.
    

**Constraints:**

  * `1 <= customers.length <= 10^5`
  * `customers` consists only of characters `'Y'` and `'N'`.

---

## 🐍 Python Solutions

**Python tests:** [`Solution2483_MinimumPenaltyForAShop_Approach1_test.py`](../../../../../../test/python/strings/lc_2483_minimum_penalty_for_a_shop/Solution2483_MinimumPenaltyForAShop_Approach1_test.py) · [`Solution2483_MinimumPenaltyForAShop_Approach2_test.py`](../../../../../../test/python/strings/lc_2483_minimum_penalty_for_a_shop/Solution2483_MinimumPenaltyForAShop_Approach2_test.py) · [`Solution2483_MinimumPenaltyForAShop_Approach3_test.py`](../../../../../../test/python/strings/lc_2483_minimum_penalty_for_a_shop/Solution2483_MinimumPenaltyForAShop_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution2483_MinimumPenaltyForAShop_Approach1.py`](./Solution2483_MinimumPenaltyForAShop_Approach1.py)

```python
class Solution2483_MinimumPenaltyForAShop_Approach1:
    def bestClosingTime(self, customers: str) -> int:
        curPenalty = sum(c == "Y" for c in customers)

        # Start with closing at hour 0, the penalty equals all 'Y' in closed hours.
        minPenalty = curPenalty
        earliestHour = 0

        for i, ch in enumerate(customers):
            # If status in hour i is 'Y', moving it to open hours decrement
            # penalty by 1. Otherwise, moving 'N' to open hours increment
            # penalty by 1.
            if ch == "Y":
                curPenalty -= 1
            else:
                curPenalty += 1

            # Update earliestHour if a smaller penalty is encountered.
            if curPenalty < minPenalty:
                earliestHour = i + 1
                minPenalty = curPenalty

        return earliestHour
```

### 🐍 Python 2: Official Editorial #2 — [`Solution2483_MinimumPenaltyForAShop_Approach2.py`](./Solution2483_MinimumPenaltyForAShop_Approach2.py)

```python
class Solution2483_MinimumPenaltyForAShop_Approach2:
    def bestClosingTime(self, customers: str) -> int:
        # Start with closing at hour 0 and assume the current penalty is 0.
        minPenalty = 0
        curPenalty = 0
        earliestHour = 0

        for i in range(len(customers)):
            ch = customers[i]

            # If status in hour i is 'Y', moving it to open hours decrement
            # penalty by 1. Otherwise, moving 'N' to open hours increment
            # penatly by 1.
            if ch == "Y":
                curPenalty -= 1
            else:
                curPenalty += 1

            # Update earliestHour if a smaller penatly is encountered.
            if curPenalty < minPenalty:
                earliestHour = i + 1
                minPenalty = curPenalty

        return earliestHour
```

### 🐍 Python 3: Single Pass with Running Score Approach | Explained — [`Solution2483_MinimumPenaltyForAShop_Approach3.py`](./Solution2483_MinimumPenaltyForAShop_Approach3.py)

#### 📝 Explanation

**Intuition**

The problem is about deciding the optimal hour to close a shop so that the total penalty is minimized:

* Each 'Y' (customer comes) adds penalty if the shop is closed before this hour.

* Each 'N' (no customer) reduces penalty if the shop is closed earlier.

We can track a running score:

* +1 for 'Y' - Waiting longer increases penalty.

* -1 for 'N' - Closing earlier is beneficial.

The hour where this score is maximized is the optimal closing time.

___

**Approach**

1. Initialize x = y = z = 0:

    * x - best closing hour

    * y - max score seen so far

    * z - current running score

2. Iterate through each hour (character in customer):

    * Update the running score: z += 1 if ch == 'Y' else -1

    * If the score exceeds the previous maximum y, update y and x

3. Return x as the earliest hour to close.

___

**Explanation**

    x = y = z = 0

Initialize best hour, max score, and current score to 0.

    for i, ch in enumerate(customer):
        z += 1 if ch == "Y" else -1

'Y' means the shop should stay open, so the score increases.

'N' means no customer, so the score decreases because closing earlier is better.

    if z > y:
        y, x = z, i + 1

If current score z is higher than y, update max score y and best closing hour x.

i + 1 because closing at the next hour includes the current hour.

    return x
Return the hour with the maximum net benefit.

___

**Complexity**

- Time complexity: O(n) - Single pass over the string.

- Space complexity: Space: O(1) - Only 3 variables used.

___

_Explanation source: [original post](https://leetcode.com/problems/minimum-penalty-for-a-shop/solutions/7439529/)_

```python
class Solution2483_MinimumPenaltyForAShop_Approach3:
    def bestClosingTime(self, customers: str) -> int:

        x = y = z = 0

        for i, ch in enumerate(customers):
            z += 1 if ch == "Y" else -1
            if z > y:
                y, x = z, i + 1 

        return x
```
