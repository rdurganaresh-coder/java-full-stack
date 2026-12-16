[← Back to Arrays, Hashing & Greedy](../../README.md)

# 🧩 #2144 — Minimum Cost of Buying Candies With Discount (Python)

## 📖 Problem Statement

A shop is selling candies at a discount. For **every two** candies sold, the shop gives a **third** candy for **free**.

The customer can choose **any** candy to take away for free as long as the cost of the chosen candy is less than or equal to the **minimum** cost of the two candies bought.

  * For example, if there are `4` candies with costs `1`, `2`, `3`, and `4`, and the customer buys candies with costs `2` and `3`, they can take the candy with cost `1` for free, but not the candy with cost `4`.



Given a **0-indexed** integer array `cost`, where `cost[i]` denotes the cost of the `i^th` candy, return _the**minimum cost** of buying **all** the candies_.

**Example 1:**
    
    
    **Input:** cost = [1,2,3]
    **Output:** 5
    **Explanation:** We buy the candies with costs 2 and 3, and take the candy with cost 1 for free.
    The total cost of buying all candies is 2 + 3 = 5. This is the **only** way we can buy the candies.
    Note that we cannot buy candies with costs 1 and 3, and then take the candy with cost 2 for free.
    The cost of the free candy has to be less than or equal to the minimum cost of the purchased candies.
    

**Example 2:**
    
    
    **Input:** cost = [6,5,7,9,2,2]
    **Output:** 23
    **Explanation:** The way in which we can get the minimum cost is described below:
    - Buy candies with costs 9 and 7
    - Take the candy with cost 6 for free
    - We buy candies with costs 5 and 2
    - Take the last remaining candy with cost 2 for free
    Hence, the minimum cost to buy all candies is 9 + 7 + 5 + 2 = 23.
    

**Example 3:**
    
    
    **Input:** cost = [5,5]
    **Output:** 10
    **Explanation:** Since there are only 2 candies, we buy both of them. There is not a third candy we can take for free.
    Hence, the minimum cost to buy all candies is 5 + 5 = 10.
    

**Constraints:**

  * `1 <= cost.length <= 100`
  * `1 <= cost[i] <= 100`

---

## 🐍 Python Solutions

**Python tests:** [`Solution2144_MinimumCostOfBuyingCandiesWithDiscount_Approach1_test.py`](../../../../../../test/python/arrays/lc_2144_minimum_cost_of_buying_candies_with_discount/Solution2144_MinimumCostOfBuyingCandiesWithDiscount_Approach1_test.py) · [`Solution2144_MinimumCostOfBuyingCandiesWithDiscount_Approach2_test.py`](../../../../../../test/python/arrays/lc_2144_minimum_cost_of_buying_candies_with_discount/Solution2144_MinimumCostOfBuyingCandiesWithDiscount_Approach2_test.py) · [`Solution2144_MinimumCostOfBuyingCandiesWithDiscount_Approach3_test.py`](../../../../../../test/python/arrays/lc_2144_minimum_cost_of_buying_candies_with_discount/Solution2144_MinimumCostOfBuyingCandiesWithDiscount_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution2144_MinimumCostOfBuyingCandiesWithDiscount_Approach1.py`](./Solution2144_MinimumCostOfBuyingCandiesWithDiscount_Approach1.py)

```python
class Solution2144_MinimumCostOfBuyingCandiesWithDiscount_Approach1:
    def minimumCost(self, cost: List[int]) -> int:
        cost.sort(key=lambda x: -x)
        res = 0
        n = len(cost)
        for i in range(n):
            if i % 3 != 2:
                res += cost[i]
        return res
```

### 🐍 Python 2: 🛍️ 100% RT Greedy In-Place Sorting Strategy | O(N log N) Time, O(1) Space — [`Solution2144_MinimumCostOfBuyingCandiesWithDiscount_Approach2.py`](./Solution2144_MinimumCostOfBuyingCandiesWithDiscount_Approach2.py)

#### 📝 Explanation

**Intuition**

The problem allows us to get a free candy for every two candies we buy, provided that the free candy's cost is less than or equal to the minimum cost of the two purchased candies.

To minimize our total expenditure, we want to maximize the value of the candies we get for free. The best way to do this is to group the most expensive available candies together. By sorting the candies in descending order, we can greedily pick the two most expensive items, automatically claim the third most expensive one for free, and skip its cost entirely.

**Step-by-Step Breakdown**

1.** Sort in Descending Order**: We modify the `cost` array in place using `cost.sort(reverse=True)`. This aligns the items from highest to lowest value.
2. **Batch Processing (Groups of 3)**: We calculate how many complete triplets (`num_three`) we can form. For each triplet, we sum the first two candies and advance our pointer past the third one (since it costs less than or equal to the first two, we take it for free).
3. **Handle Remainder Elements**: Any leftover candies (`mod_three`) that cannot form a complete group of three must be paid for in full. We iterate through the remaining elements and add them to our total.

**Complexity**

- **Time complexity:** $\mathcal{O}(N \log N)$ where $N$ is the number of candies. The runtime is dominated by the in-place sort. The subsequent linear scans through the triplets and remainders take $\mathcal{O}(N)$ time.
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- **Space complexity:** $\mathcal{O}(1)$ auxiliary space if we disregard the internal stack space required by Timsort, as the modification is done completely in place on the input array.
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/minimum-cost-of-buying-candies-with-discount/solutions/8305241/)_

```python
class Solution2144_MinimumCostOfBuyingCandiesWithDiscount_Approach2:
    def minimumCost(self, cost: List[int]) -> int:
        total_cost = 0
        cost.sort(reverse=True)

        l = len(cost)

        num_three = l // 3
        mod_three = l % 3

        pos = 0
        for i in range(0, num_three):
            first_candy = cost[pos]
            total_cost = total_cost + first_candy
            pos+=1
            second_candy = cost[pos]
            total_cost = total_cost + second_candy 
            pos+=2
            # third candy is free

        for i in range(0, mod_three):
            candy = cost[pos]
            total_cost = total_cost + candy
            pos+=1

        return total_cost
```

### 🐍 Python 3: greedy + sorting | video solution available — [`Solution2144_MinimumCostOfBuyingCandiesWithDiscount_Approach3.py`](./Solution2144_MinimumCostOfBuyingCandiesWithDiscount_Approach3.py)

#### 📝 Explanation

**Intuition**

steps:
1. suppose we have 3 candies then we cannot get the largest and second largest candy for free but when we buy largest and 2nd largest candy then we can get the 3rd largest candy for free
2. so we sort the array
3. divide the array into triplets from last
4. then buy the largest, 2nd largest candy from the triplet and get the 3rd largest for free.

_Explanation source: [original post](https://leetcode.com/problems/minimum-cost-of-buying-candies-with-discount/solutions/8305265/)_

```python
class Solution2144_MinimumCostOfBuyingCandiesWithDiscount_Approach3:
    def minimumCost(self, cost: List[int]) -> int:
        cost.sort()
        total = 0

        i = len(cost) - 1

        while i >= 0:
            total += cost[i]
            if i - 1 >= 0:
                total += cost[i - 1]

            i -= 3

        return total
```
