[← Back to Arrays, Hashing & Greedy](../../README.md)

# 🧩 #1711 — Count Good Meals (Python)

## 📖 Problem Statement

A **good meal** is a meal that contains **exactly two different food items** with a sum of deliciousness equal to a power of two.

You can pick **any** two different foods to make a good meal.

Given an array of integers `deliciousness` where `deliciousness[i]` is the deliciousness of the `i^​​​​​​th​​​​`​​​​ item of food, return _the number of different**good meals** you can make from this list modulo_ `10^9 + 7`.

Note that items with different indices are considered different even if they have the same deliciousness value.

**Example 1:**
    
    
    **Input:** deliciousness = [1,3,5,7,9]
    **Output:** 4
    **Explanation:** The good meals are (1,3), (1,7), (3,5) and, (7,9).
    Their respective sums are 4, 8, 8, and 16, all of which are powers of 2.
    

**Example 2:**
    
    
    **Input:** deliciousness = [1,1,1,3,3,3,7]
    **Output:** 15
    **Explanation:** The good meals are (1,1) with 3 ways, (1,3) with 9 ways, and (1,7) with 3 ways.

**Constraints:**

  * `1 <= deliciousness.length <= 10^5`
  * `0 <= deliciousness[i] <= 2^20`

---

## 🐍 Python Solutions

**Python tests:** [`Solution1711_CountGoodMeals_test.py`](../../../../../../test/python/arrays/lc_1711_count_good_meals/Solution1711_CountGoodMeals_test.py)

### 🐍 Python 1: Simple Two-Sum Approach with Python — [`Solution1711_CountGoodMeals.py`](./Solution1711_CountGoodMeals.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
Treat this problem as the two sum problem but solve for every power of 2 (up to $$2^{21}$$)
**Approach**

<!-- Describe your approach to solving the problem. -->
1. Create a frequency dictionary `counts` for $$\{\text{num} \mapsto \text{frequency}\}$$

1. Solve the two-sum for each power of 2 `twoPower`
    - For each number, check if its complement (`twoPower-num`) exists in the dictionary `counts`
    - If `num = complement` and the frequency is $$f$$ the number of availble pairs that can be made is $$\dfrac{f \times (f-1)}{2}$$. Add this to the number of possible solutions
    - If `num != complement` the number of possible solutions are $$f_{num} * f_{complement}$$.
    - Modulo the number of solutions by $$10^9 + 7$$ after each addition as the question asks
    - Mark each of `num` and `complement` as visited so we do not double count them
**Complexity**

- Time complexity: $$O(n)$$ within the question constraints but $$O(n \log m)$$ generically where $$m$$ is the maximum element in `deliciousness`
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: $$O(n)$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/count-good-meals/solutions/6207079/)_

```python
from collections import defaultdict
class Solution1711_CountGoodMeals:
    def countPairs(self, deliciousness: List[int]) -> int:
        #Create frequency dictionary
        counts = defaultdict(int)
        for num in deliciousness:
            counts[num] += 1

        #For each power of 2
        numSolutions = 0
        for i in range(22):
            twoPower = 2**i

            #Do the Two-Sum problem
            visited = set()
            for num in deliciousness:
                if num in visited:
                    continue

                complement = twoPower - num
                complementCount = counts[complement]
                if complementCount == 0:
                    continue  
                if num == complement:
                    numSolutions += (complementCount * (complementCount - 1)) // 2
                else:
                    numSolutions += complementCount * counts[num]
                numSolutions %= (10**9) + 7

                visited.add(num)
                visited.add(complement)

        return numSolutions
```
