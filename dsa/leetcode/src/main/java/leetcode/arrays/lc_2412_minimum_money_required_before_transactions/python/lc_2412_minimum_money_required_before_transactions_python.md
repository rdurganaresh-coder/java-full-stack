[← Back to Arrays, Hashing & Greedy](../../README.md)

# 🧩 #2412 — Minimum Money Required Before Transactions (Python)

## 📖 Problem Statement

You are given a **0-indexed** 2D integer array `transactions`, where `transactions[i] = [cost_i, cashback_i]`.

The array describes transactions, where each transaction must be completed exactly once in **some order**. At any given moment, you have a certain amount of `money`. In order to complete transaction `i`, `money >= cost_i` must hold true. After performing a transaction, `money` becomes `money - cost_i + cashback_i`.

Return _the minimum amount of_`money` _required before any transaction so that all of the transactions can be completed**regardless of the order** of the transactions._

**Example 1:**
    
    
    **Input:** transactions = [[2,1],[5,0],[4,2]]
    **Output:** 10
    **Explanation:** Starting with money = 10, the transactions can be performed in any order.
    It can be shown that starting with money < 10 will fail to complete all transactions in some order.
    

**Example 2:**
    
    
    **Input:** transactions = [[3,0],[0,3]]
    **Output:** 3
    **Explanation:**
    - If transactions are in the order [[3,0],[0,3]], the minimum money required to complete the transactions is 3.
    - If transactions are in the order [[0,3],[3,0]], the minimum money required to complete the transactions is 0.
    Thus, starting with money = 3, the transactions can be performed in any order.
    

**Constraints:**

  * `1 <= transactions.length <= 10^5`
  * `transactions[i].length == 2`
  * `0 <= cost_i, cashback_i <= 10^9`

---

## 🐍 Python Solutions

**Python tests:** [`Solution2412_MinimumMoneyRequiredBeforeTransactions_Approach1_test.py`](../../../../../../test/python/arrays/lc_2412_minimum_money_required_before_transactions/Solution2412_MinimumMoneyRequiredBeforeTransactions_Approach1_test.py) · [`Solution2412_MinimumMoneyRequiredBeforeTransactions_Approach2_test.py`](../../../../../../test/python/arrays/lc_2412_minimum_money_required_before_transactions/Solution2412_MinimumMoneyRequiredBeforeTransactions_Approach2_test.py)

### 🐍 Python 1: Minimum Money Required Before Transactions — Greedy Ordering & Resource Minimization Optimization. — [`Solution2412_MinimumMoneyRequiredBeforeTransactions_Approach1.py`](./Solution2412_MinimumMoneyRequiredBeforeTransactions_Approach1.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/minimum-money-required-before-transactions/solutions/8181956/)_

```python
class Solution2412_MinimumMoneyRequiredBeforeTransactions_Approach1:
    def minimumMoney(self, transactions: List[List[int]]) -> int:
        maxInNegDiff = 0
        maxCashback = 0
        minMoney = 0

        for cost,cashback in transactions:
            if cashback >= cost:
                maxInNegDiff = max(maxInNegDiff,cost)
                continue

            minMoney += cost - cashback
            maxCashback = max(maxCashback, cashback)


        return minMoney + max(maxInNegDiff ,maxCashback)
```

### 🐍 Python 2: Python Hard — [`Solution2412_MinimumMoneyRequiredBeforeTransactions_Approach2.py`](./Solution2412_MinimumMoneyRequiredBeforeTransactions_Approach2.py)

```python
class Solution2412_MinimumMoneyRequiredBeforeTransactions_Approach2:
    def minimumMoney(self, transactions: List[List[int]]) -> int:
        '''
        regardless of the order of the transactions.

        meaning we want the worst order possible

        then binary search on ans

        [[2,1],[5,0],[4,2]]

        worst way

        $10

        5, 3, 

        [5,0], [2,1], [4,2]







        '''



        def good(target):
            money = target



            for c, t in A:
                money -= c
                if money < 0:
                    return False
                money += t
            return money >= mx





        mx = 0

        A = []

        for v, t in transactions:
            if v <= t:
                mx = max(mx, v)

            else:
                A.append((v, t))

        A.sort(key=lambda x: (x[1], -x[0]))








        l, r = 0, 10 ** 15
        best = 0
        while l <= r:
            mid = (l + r) // 2
            if good(mid):
                best = mid
                r = mid - 1
            else:
                l = mid + 1

        return best
```
