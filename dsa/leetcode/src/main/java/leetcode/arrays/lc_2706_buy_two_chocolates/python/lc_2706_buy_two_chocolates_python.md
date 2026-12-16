[← Back to Arrays, Hashing & Greedy](../../README.md)

# 🧩 #2706 — Buy Two Chocolates (Python)

## 📖 Problem Statement

You are given an integer array `prices` representing the prices of various chocolates in a store. You are also given a single integer `money`, which represents your initial amount of money.

You must buy **exactly** two chocolates in such a way that you still have some **non-negative** leftover money. You would like to minimize the sum of the prices of the two chocolates you buy.

Return _the amount of money you will have leftover after buying the two chocolates_. If there is no way for you to buy two chocolates without ending up in debt, return `money`. Note that the leftover must be non-negative.

**Example 1:**
    
    
    **Input:** prices = [1,2,2], money = 3
    **Output:** 0
    **Explanation:** Purchase the chocolates priced at 1 and 2 units respectively. You will have 3 - 3 = 0 units of money afterwards. Thus, we return 0.
    

**Example 2:**
    
    
    **Input:** prices = [3,2,3], money = 3
    **Output:** 3
    **Explanation:** You cannot buy 2 chocolates without going in debt, so we return 3.
    

**Constraints:**

  * `2 <= prices.length <= 50`
  * `1 <= prices[i] <= 100`
  * `1 <= money <= 100`

---

## 🐍 Python Solutions

**Python tests:** [`Solution2706_BuyTwoChocolates_Approach1_test.py`](../../../../../../test/python/arrays/lc_2706_buy_two_chocolates/Solution2706_BuyTwoChocolates_Approach1_test.py) · [`Solution2706_BuyTwoChocolates_Approach2_test.py`](../../../../../../test/python/arrays/lc_2706_buy_two_chocolates/Solution2706_BuyTwoChocolates_Approach2_test.py) · [`Solution2706_BuyTwoChocolates_Approach3_test.py`](../../../../../../test/python/arrays/lc_2706_buy_two_chocolates/Solution2706_BuyTwoChocolates_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution2706_BuyTwoChocolates_Approach1.py`](./Solution2706_BuyTwoChocolates_Approach1.py)

```python
class Solution2706_BuyTwoChocolates_Approach1:
    def buyChoco(self, prices: List[int], money: int) -> int:
        # Assume the Minimum Cost to be Infinity
        min_cost = float('inf')

        # Number of Chocolates
        n = len(prices)

        # Check Every Pair of Chocolates
        for first_choco in range(n):
            for second_choco in range(first_choco + 1, n):
                # Sum of Prices of the Two Chocolates
                cost = prices[first_choco] + prices[second_choco]

                # If the Sum of Prices is Less than the Minimum Cost
                if cost < min_cost:
                    # Update the Minimum Cost
                    min_cost = cost

        # We can buy chocolates only if we have enough money
        if min_cost <= money:
            # Return the Amount of Money Left
            return money - min_cost
        else:
            # We cannot buy chocolates. Return the initial amount of money
            return money
```

### 🐍 Python 2: Official Editorial #2 — [`Solution2706_BuyTwoChocolates_Approach2.py`](./Solution2706_BuyTwoChocolates_Approach2.py)

```python
class Solution2706_BuyTwoChocolates_Approach2:
    def buyChoco(self, prices: List[int], money: int) -> int:
        # Sort the Array in Increasing Order
        prices.sort()

        # Minimum Cost
        min_cost = prices[0] + prices[1]

        # We can buy chocolates only if we have enough money
        if min_cost <= money:
            # Return the Amount of Money Left
            return money - min_cost
        else:
            # We cannot buy chocolates. Return the initial amount of money
            return money
```

### 🐍 Python 3: Official Editorial #3 — [`Solution2706_BuyTwoChocolates_Approach3.py`](./Solution2706_BuyTwoChocolates_Approach3.py)

```python
class Solution2706_BuyTwoChocolates_Approach3:
    def buyChoco(self, prices: List[int], money: int) -> int:
        prices.sort()
        min_cost = prices[0] + prices[1]

        if min_cost <= money:
            return money - min_cost
        return money
```
