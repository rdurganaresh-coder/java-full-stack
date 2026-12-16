[← Back to Dynamic Programming](../../README.md)

# 🧩 #2320 — Count Number of Ways to Place Houses (Python)

## 📖 Problem Statement

There is a street with `n * 2` **plots** , where there are `n` plots on each side of the street. The plots on each side are numbered from `1` to `n`. On each plot, a house can be placed.

Return _the number of ways houses can be placed such that no two houses are adjacent to each other on the same side of the street_. Since the answer may be very large, return it **modulo** `10^9 + 7`.

Note that if a house is placed on the `i^th` plot on one side of the street, a house can also be placed on the `i^th` plot on the other side of the street.

**Example 1:**
    
    
    **Input:** n = 1
    **Output:** 4
    **Explanation:** 
    Possible arrangements:
    1. All plots are empty.
    2. A house is placed on one side of the street.
    3. A house is placed on the other side of the street.
    4. Two houses are placed, one on each side of the street.
    

**Example 2:**

![](../java/images/lc_2320_count_number_of_ways_to_place_houses_img1.png)
    
    
    **Input:** n = 2
    **Output:** 9
    **Explanation:** The 9 possible arrangements are shown in the diagram above.
    

**Constraints:**

  * `1 <= n <= 10^4`

---

## 🐍 Python Solutions

**Python tests:** [`Solution2320_CountNumberOfWaysToPlaceHouses_Approach1_test.py`](../../../../../../test/python/dp/lc_2320_count_number_of_ways_to_place_houses/Solution2320_CountNumberOfWaysToPlaceHouses_Approach1_test.py) · [`Solution2320_CountNumberOfWaysToPlaceHouses_Approach2_test.py`](../../../../../../test/python/dp/lc_2320_count_number_of_ways_to_place_houses/Solution2320_CountNumberOfWaysToPlaceHouses_Approach2_test.py)

### 🐍 Python 1: ✅ One Line Solution — [`Solution2320_CountNumberOfWaysToPlaceHouses_Approach1.py`](./Solution2320_CountNumberOfWaysToPlaceHouses_Approach1.py)

#### 📝 Explanation

(Disclaimer: this is not an example to follow in a real project - it is written for fun and training mostly)

**Code #1.1 - One Line**

Time complexity: $$O(n)$$. Space complexity: $$O(n)$$.

**Code #1.2 - Unwrapped**

(Disclaimer 2: code above is just a product of fantasy packed into one line, it is not declared to be 'true' oneliners - please, remind about drawbacks only if you know how to make it better)

_Explanation source: [original post](https://leetcode.com/problems/count-number-of-ways-to-place-houses/solutions/5448135/)_

```python
class Solution2320_CountNumberOfWaysToPlaceHouses_Approach1:
    def countHousePlacements(self, n: int) -> int:
        return pow((f:=cache(lambda i:i>=n or (f(i+1)+f(i+2))%(10**9+7)))(0),2,10**9+7)
```

### 🐍 Python 2: DP Explained — [`Solution2320_CountNumberOfWaysToPlaceHouses_Approach2.py`](./Solution2320_CountNumberOfWaysToPlaceHouses_Approach2.py)

#### 📝 Explanation

**Approach**

Maintain the number of placements for houses and spaces upto current i for i in 1 to n. For each i, the total will be houses[i] + spaces[i]. Remember that new placement of house requires previous empty space, while space cane be placed anywhere

**Complexity**

- Time complexity: $$O(n)$$

- Space complexity: $$O(N)$$ for 1st Approach & $$O(1)$$ for the alternative

_Explanation source: [original post](https://leetcode.com/problems/count-number-of-ways-to-place-houses/solutions/7008256/)_

```python
class Solution2320_CountNumberOfWaysToPlaceHouses_Approach2:
    def countHousePlacements(self, n: int) -> int:
        mod = 10 ** 9 + 7
        # house[i] = Number of valid arrangements for positions 1 to i, where position i has a house
        # space[i] = Number of valid arrangements for positions 1 to i, where position i is empty
        house = [0] * n
        space = [0] * n
        # for n = 1, only one arrangement with house and one arrangement with space
        house[0] = 1
        space[0] = 1
        total = 2
        for i in range(1, n):
            # space[i - 1] means previous space is empty which is required for current house
            house[i] = space[i - 1]
            # previous house/space does not matter for space
            space[i] = total
            total = (space[i] + house[i]) % mod

        return pow(total, 2, mod)
```
