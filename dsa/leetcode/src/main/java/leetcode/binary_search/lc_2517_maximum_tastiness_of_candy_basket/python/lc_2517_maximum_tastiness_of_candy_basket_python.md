[← Back to Binary Search](../../README.md)

# 🧩 #2517 — Maximum Tastiness of Candy Basket (Python)

## 📖 Problem Statement

You are given an array of positive integers `price` where `price[i]` denotes the price of the `i^th` candy and a positive integer `k`.

The store sells baskets of `k` **distinct** candies. The **tastiness** of a candy basket is the smallest absolute difference of the **prices** of any two candies in the basket.

Return _the**maximum** tastiness of a candy basket._

**Example 1:**
    
    
    **Input:** price = [13,5,1,8,21,2], k = 3
    **Output:** 8
    **Explanation:** Choose the candies with the prices [13,5,21].
    The tastiness of the candy basket is: min(|13 - 5|, |13 - 21|, |5 - 21|) = min(8, 8, 16) = 8.
    It can be proven that 8 is the maximum tastiness that can be achieved.
    

**Example 2:**
    
    
    **Input:** price = [1,3,1], k = 2
    **Output:** 2
    **Explanation:** Choose the candies with the prices [1,3].
    The tastiness of the candy basket is: min(|1 - 3|) = min(2) = 2.
    It can be proven that 2 is the maximum tastiness that can be achieved.
    

**Example 3:**
    
    
    **Input:** price = [7,7,7,7], k = 2
    **Output:** 0
    **Explanation:** Choosing any two distinct candies from the candies we have will result in a tastiness of 0.
    

**Constraints:**

  * `2 <= k <= price.length <= 10^5`
  * `1 <= price[i] <= 10^9`

---

## 🐍 Python Solutions

**Python tests:** [`Solution2517_MaximumTastinessOfCandyBasket_test.py`](../../../../../../test/python/binary_search/lc_2517_maximum_tastiness_of_candy_basket/Solution2517_MaximumTastinessOfCandyBasket_test.py)

### 🐍 Python 1: Most Optimal || Binary Search — [`Solution2517_MaximumTastinessOfCandyBasket.py`](./Solution2517_MaximumTastinessOfCandyBasket.py)

#### 📝 Explanation

**Intuition**

1️⃣ Intuition
We need to select `k` candies such that the minimum difference between any two chosen prices is maximized.
2️⃣ If we fix a minimum difference `d`, we can greedily check if it’s possible to pick `k` candies with at least `d` apart.
3️⃣ If it’s feasible, we try larger `d`; if not, we reduce `d`.
4️⃣ This is a monotonic property problem, so binary search on the answer works perfectly.
5️⃣ The largest feasible `d` found during binary search is the maximum tastiness.

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

1️⃣ Approach
1. Sort the array of prices.
2. Define search space: start = 1, end = max possible difference (last − first).
3. While start ≤ end:
   • Compute mid = (start + end) // 2.
   • Greedily select candies ensuring each is at least `mid` apart from the last chosen.
   • Count how many candies can be selected.
4. If count ≥ k, update answer = mid and move start = mid + 1.
5. Else move end = mid − 1.
6. Return the best answer found.

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity:O(n log(maxDifference))

<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O(1)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/maximum-tastiness-of-candy-basket/solutions/8453143/)_

```python
class Solution2517_MaximumTastinessOfCandyBasket:
    def maximumTastiness(self, price: list[int], k: int) -> int:
        price.sort()
        n = len(price)
        start, end = 1, price[-1] - price[0]
        ans = 0

        while start <= end:
            mid = start + (end - start) // 2
            count, currPrice = 1, price[0]

            for i in range(1, n):
                if price[i] >= currPrice + mid:
                    count += 1
                    currPrice = price[i]

            if count >= k:
                ans = mid
                start = mid + 1
            else:
                end = mid - 1

        return ans
```
