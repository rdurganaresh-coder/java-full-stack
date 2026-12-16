[← Back to Arrays, Hashing & Greedy](../../README.md)

# 🧩 #2561 — Rearranging Fruits (Python)

## 📖 Problem Statement

You have two fruit baskets containing `n` fruits each. You are given two **0-indexed** integer arrays `basket1` and `basket2` representing the cost of fruit in each basket. You want to make both baskets **equal**. To do so, you can use the following operation as many times as you want:

  * Choose two indices `i` and `j`, and swap the `i^th` fruit of `basket1` with the `j^th` fruit of `basket2`.
  * The cost of the swap is `min(basket1[i], basket2[j])`.



Two baskets are considered equal if sorting them according to the fruit cost makes them exactly the same baskets.

Return _the minimum cost to make both the baskets equal or_`-1` _if impossible._

**Example 1:**
    
    
    **Input:** basket1 = [4,2,2,2], basket2 = [1,4,1,2]
    **Output:** 1
    **Explanation:** Swap index 1 of basket1 with index 0 of basket2, which has cost 1. Now basket1 = [4,1,2,2] and basket2 = [2,4,1,2]. Rearranging both the arrays makes them equal.
    

**Example 2:**
    
    
    **Input:** basket1 = [2,3,4,1], basket2 = [3,2,5,1]
    **Output:** -1
    **Explanation:** It can be shown that it is impossible to make both the baskets equal.
    

**Constraints:**

  * `basket1.length == basket2.length`
  * `1 <= basket1.length <= 10^5`
  * `1 <= basket1[i], basket2[i] <= 10^9`

---

## 🐍 Python Solutions

**Python tests:** [`Solution2561_RearrangingFruits_Approach1_test.py`](../../../../../../test/python/arrays/lc_2561_rearranging_fruits/Solution2561_RearrangingFruits_Approach1_test.py) · [`Solution2561_RearrangingFruits_Approach2_test.py`](../../../../../../test/python/arrays/lc_2561_rearranging_fruits/Solution2561_RearrangingFruits_Approach2_test.py) · [`Solution2561_RearrangingFruits_Approach3_test.py`](../../../../../../test/python/arrays/lc_2561_rearranging_fruits/Solution2561_RearrangingFruits_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution2561_RearrangingFruits_Approach1.py`](./Solution2561_RearrangingFruits_Approach1.py)

```python
class Solution2561_RearrangingFruits_Approach1:
    def minCost(self, basket1: List[int], basket2: List[int]) -> int:
        freq = Counter()
        m = float("inf")
        for b1 in basket1:
            freq[b1] += 1
            m = min(m, b1)
        for b2 in basket2:
            freq[b2] -= 1
            m = min(m, b2)

        merge = []
        for k, c in freq.items():
            if c % 2 != 0:
                return -1
            merge.extend([k] * (abs(c) // 2))

        if not merge:
            return 0
        merge.sort()
        return sum(min(2 * m, x) for x in merge[: len(merge) // 2])
```

### 🐍 Python 2: The Greedy Fruit Swap: A Simple Trick for a Hard Problem [Python/C++/Java] — [`Solution2561_RearrangingFruits_Approach2.py`](./Solution2561_RearrangingFruits_Approach2.py)

#### 📝 Explanation

**The Greedy Fruit Swap: A Simple Trick for a Hard Problem [Python/C++/Java]**

---
**Intuition**

The first step is a quick sanity check: for the baskets to become identical, the combined total for every fruit type must be an even number. If any fruit has an odd total count, it's impossible to split them evenly, so we can stop right there.

Assuming it's possible, our goal is to fix the imbalance. We identify all the "surplus" fruits—the ones a basket has too many of compared to its final, ideal share. These are the fruits that need to be moved.

The core of the problem is finding the cheapest way to swap these surplus fruits. For any cheap fruit `x` that we need to move, we have two plays:
1.  A **direct swap** with a more expensive surplus fruit, which costs `x`.
2.  An **indirect swap** using the absolute cheapest fruit available (`min_val`) as a helper. This costs `2 * min_val`.

The final strategy is greedy: for every fruit we need to move, we simply pick the cheaper of these two options.

---
**Approach**

**Step 1: The Feasibility Check (Are Equal Baskets Possible?)**

Before we calculate any costs, we must be sure the task is possible.
-   Combine all fruits from `basket1` and `basket2` to get a `total_counts` map.
-   For each fruit, if its total count is **odd**, we can never split it evenly between two baskets. It's like trying to split 3 apples between 2 people—someone's getting short-changed.
-   If we find any fruit with an odd count, we immediately know it's **impossible**, so we return `-1`.

**Step 2: Defining the Goal (What Should the Baskets Look Like?)**

If all counts are even, we can proceed. The ideal, final state for each basket is what we'll call the **target**.
-   The target count for any fruit `x` is simply `total_counts[x] / 2`.
-   For example, if we have 6 apples and 4 bananas in total, the target for each basket is to have 3 apples and 2 bananas.

**Step 3: Finding the Surplus (Which Fruits are in the Wrong Place?)**

"Surplus" is just a fancy word for "extra". A fruit is in surplus if a basket has *more* of it than the target amount.
-   Compare `basket1`'s current fruit counts to the target counts. If `basket1` has 5 apples but the target is 3, it has a surplus of 2 apples.
-   Crucially, if `basket1` has a surplus of a fruit, `basket2` must have a deficit of that same fruit and thus a surplus of something else.
-   We create a single list, let's call it `fruits_to_swap`, and put *all* the surplus fruits from *both* baskets into it. This list represents every single fruit that needs to be moved out of its current basket.

**Step 4: The Swap Strategy (How to Move Fruits Cheaply?)**

This is the most important part. We have our list of `fruits_to_swap` and we need to perform swaps to fix the imbalance. To keep the cost minimal, we should always focus on moving the **cheapest** fruits from our `fruits_to_swap` list.

For any cheap fruit `x` we need to move, we have two distinct strategies:

* **Strategy A: The Direct Swap**
    * To move a cheap fruit `x` out of its current basket, we must swap it with an expensive fruit `y` that also needs to be moved (from the other basket).
    * The cost of this operation is `min(x, y)`. Since `x` is the cheaper fruit, the cost is simply `x`.

* **Strategy B: The "Helper" Swap**
    * Is there a sneakier way? Yes. Let's find the absolute cheapest fruit available in the entire problem. We'll call its cost `min_val`. We can use this fruit as a helper.
    * **Move 1:** Swap our fruit `x` with the helper `min_val`. The cost is `min(x, min_val)`. Since `min_val` is the absolute minimum, this cost is just `min_val`.
    * **Move 2:** This leaves an unwanted `min_val` in our basket. We can now swap this `min_val` with the expensive fruit `y` from the other basket. The cost is `min(y, min_val)`, which is again `min_val`.
    * The total cost for this two-step helper strategy is `min_val + min_val = 2 * min_val`.

For every fruit we need to move, we can choose the cheaper of these two strategies. The cost will be `min(cost_of_the_fruit, 2 * min_val)`.

**Step 5: The Final Calculation (Putting it all Together)**

1.  **Sort `fruits_to_swap`**: To execute our greedy strategy, we sort this list to easily access the cheapest fruits.
2.  **Count Swaps**: If our list has `k` fruits, we need to perform `k / 2` swaps. This means we only need to calculate the cost for moving the cheapest `k / 2` fruits.
3.  **Sum the Costs**: Iterate through the first half (the cheapest fruits) of our sorted list. For each fruit `x`, calculate its minimum swap cost using `min(x, 2 * min_val)` and add it to our `total_cost`.
4.  Return `total_cost`.

---
**Example**

Let's use the example: `basket1 = [8, 8, 2, 2]`, `basket2 = [1, 1, 8, 8]`

| Step | Action & Details | Result |
| :--- | :--- | :--- |
| **1. Feasibility** | Combined counts are `{8:4, 2:2, 1:2}`. All are even. ✅ | **Possible** |
| **2. Find Min** | The minimum fruit value in all baskets is `1`. | `min_val = 1` |
| **3. Surplus** | `basket1` has one extra `2`. `basket2` has one extra `1`. | `fruits_to_swap = [1, 2]` |
| **4. Sort** | Sort the surplus list. | `fruits_to_swap = [1, 2]` |
| **5. Cost** | Swaps needed: `2 / 2 = 1`. Consider the first half of the list (just the `1`). Cost is `min(fruit, 2 * min_val)`. | `cost = min(1, 2 * 1) = 1` |

The final minimum cost is **1**.

---
**TC SC**

* **Time Complexity (TC)**: $O(N \log N)$
    * Dominated by sorting the `fruits_to_swap` list, where `$N$` is the number of fruits in a basket.

* **Space Complexity (SC)**: $O(N)$
    * Required for the frequency maps and the `fruits_to_swap` list.

---
**Codes**

---

I hope this explanation made the solution clear! If it did, please consider upvoting this post to help other developers find it. Thank you and happy coding! 🚀

_Explanation source: [original post](https://leetcode.com/problems/rearranging-fruits/solutions/7034081/)_

```python
from collections import Counter

class Solution2561_RearrangingFruits_Approach2:
    def minCost(self, basket1: list[int], basket2: list[int]) -> int:
        total_counts = Counter(basket1) + Counter(basket2)

        for count in total_counts.values():
            if count % 2 != 0:
                return -1

        fruits_to_swap = []
        count1 = Counter(basket1)
        for fruit, total_count in total_counts.items():
            target = total_count // 2
            diff = count1.get(fruit, 0) - target

            # if diff > 0, b1 has a surplus. if diff < 0, b2 has a surplus.
            # abs(diff) is the number of items of this fruit type in the wrong basket.
            # since each misplaced fruit corresponds to another, we add half.
            for _ in range(abs(diff)):
                fruits_to_swap.append(fruit)

        fruits_to_swap.sort()

        min_val = min(total_counts.keys())
        total_cost = 0
        swaps_to_make = len(fruits_to_swap) // 2
        for i in range(swaps_to_make):
            # Cost is min(direct swap cost, helper swap cost)
            total_cost += min(fruits_to_swap[i], 2 * min_val)

        return total_cost
```

### 🐍 Python 3: Simplest Solution of the day — [`Solution2561_RearrangingFruits_Approach3.py`](./Solution2561_RearrangingFruits_Approach3.py)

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

_Explanation source: [original post](https://leetcode.com/problems/rearranging-fruits/solutions/7034172/)_

```python
class Solution2561_RearrangingFruits_Approach3:
    def minCost(self, basket1: List[int], basket2: List[int]) -> int:
        cnt = Counter(basket1)
        for x in basket2: cnt[x] -= 1
        last = []
        for k, v in cnt.items():
            # if v is odd, an even distribution is never possible
            if v % 2 != 0:
                return -1
            # the count of transferred k is |v|/2
            last += [k] * abs(v // 2)
        # find the min of two input arrays as the intermediate
        minx = min(basket1 + basket2)
        # Use quickselect instead of sort can get a better complexity
        last.sort()
        # The first half may be the cost
        return sum(min(2*minx, x) for x in last[0:len(last)//2])
```
