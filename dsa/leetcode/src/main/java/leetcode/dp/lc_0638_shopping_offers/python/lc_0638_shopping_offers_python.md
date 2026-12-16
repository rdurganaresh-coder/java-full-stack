[← Back to Dynamic Programming](../../README.md)

# 🧩 #638 — Shopping Offers (Python)

## 📖 Problem Statement

In LeetCode Store, there are `n` items to sell. Each item has a price. However, there are some special offers, and a special offer consists of one or more different kinds of items with a sale price.

You are given an integer array `price` where `price[i]` is the price of the `i^th` item, and an integer array `needs` where `needs[i]` is the number of pieces of the `i^th` item you want to buy.

You are also given an array `special` where `special[i]` is of size `n + 1` where `special[i][j]` is the number of pieces of the `j^th` item in the `i^th` offer and `special[i][n]` (i.e., the last integer in the array) is the price of the `i^th` offer.

Return _the lowest price you have to pay for exactly certain items as given, where you could make optimal use of the special offers_. You are not allowed to buy more items than you want, even if that would lower the overall price. You could use any of the special offers as many times as you want.

**Example 1:**
    
    
    **Input:** price = [2,5], special = [[3,0,5],[1,2,10]], needs = [3,2]
    **Output:** 14
    **Explanation:** There are two kinds of items, A and B. Their prices are $2 and $5 respectively. 
    In special offer 1, you can pay $5 for 3A and 0B
    In special offer 2, you can pay $10 for 1A and 2B. 
    You need to buy 3A and 2B, so you may pay $10 for 1A and 2B (special offer #2), and $4 for 2A.
    

**Example 2:**
    
    
    **Input:** price = [2,3,4], special = [[1,1,0,4],[2,2,1,9]], needs = [1,2,1]
    **Output:** 11
    **Explanation:** The price of A is $2, and $3 for B, $4 for C. 
    You may pay $4 for 1A and 1B, and $9 for 2A ,2B and 1C. 
    You need to buy 1A ,2B and 1C, so you may pay $4 for 1A and 1B (special offer #1), and $3 for 1B, $4 for 1C. 
    You cannot add more items, though only $9 for 2A ,2B and 1C.
    

**Constraints:**

  * `n == price.length == needs.length`
  * `1 <= n <= 6`
  * `0 <= price[i], needs[i] <= 10`
  * `1 <= special.length <= 100`
  * `special[i].length == n + 1`
  * `0 <= special[i][j] <= 50`
  * The input is generated that at least one of `special[i][j]` is non-zero for `0 <= j <= n - 1`.

---

## 🐍 Python Solutions

**Python tests:** [`Solution0638_ShoppingOffers_test.py`](../../../../../../test/python/dp/lc_0638_shopping_offers/Solution0638_ShoppingOffers_test.py)

### 🐍 Python 1: Python3 | Dynamic Programming | Recursive Memoization 🔥🔥🔥 — [`Solution0638_ShoppingOffers.py`](./Solution0638_ShoppingOffers.py)

#### 📝 Explanation

**Approach**

<!-- Describe your approach to solving the problem. -->
This is a tricky question, both with its description and its solution, but it can be solved with recursive memoization.

Our base case is if all values in our `curr` list is 0, we return 0 because that's all need to do. Because `curr` is a list, so to make it hashable, we need to turn it into a tuple.

At each level of recursion, we initialize the value we'll be storing into `memo` to the sum of proper price we'll be paying without the special offers. Then for each special offer, we check if the current amount we still need is still more than the amount in each of the special offers, as we know we can only purchase to the needed amount. If that is true, we calculate how much more we'll need if we take the special offer. Our final answer we store in memo is the minimum between paying the proper cost, or taking the offer.
**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
$$O(s × p × (need + 1)^p)$$
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
$$O((need + 1)^p)$$
**PLEASE UPVOTE IF YOU FOUND THIS HELPFUL!!!**

_Explanation source: [original post](https://leetcode.com/problems/shopping-offers/solutions/7423061/)_

```python
class Solution0638_ShoppingOffers:
    def shoppingOffers(self, price: List[int], special: List[List[int]], needs: List[int]) -> int:
        p = len(price)

        def dp(curr, memo):
            if all(i == 0 for i in curr):
                return 0
            key = tuple(curr)
            if key not in memo:
                n = len(curr)
                memo[key] = sum(curr[i] * price[i] for i in range(p))
                for offer in special:
                    if all(curr[i] >= offer[i] for i in range(n)):
                        new = [curr[i] - offer[i] for i in range(n)]
                        memo[key] = min(memo[key], offer[-1] + dp(new, memo))
            return memo[key]
        return dp(needs, {})
```
