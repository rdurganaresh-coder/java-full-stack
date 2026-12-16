[← Back to Arrays, Hashing & Greedy](../../README.md)

# 🧩 #1798 — Maximum Number of Consecutive Values You Can Make (Python)

## 📖 Problem Statement

You are given an integer array `coins` of length `n` which represents the `n` coins that you own. The value of the `i^th` coin is `coins[i]`. You can **make** some value `x` if you can choose some of your `n` coins such that their values sum up to `x`.

Return the _maximum number of consecutive integer values that you**can** **make** with your coins **starting** from and **including** _`0`.

Note that you may have multiple coins of the same value.

**Example 1:**
    
    
    **Input:** coins = [1,3]
    **Output:** 2
    **Explanation:** You can make the following values:
    - 0: take []
    - 1: take [1]
    You can make 2 consecutive integer values starting from 0.

**Example 2:**
    
    
    **Input:** coins = [1,1,1,4]
    **Output:** 8
    **Explanation:** You can make the following values:
    - 0: take []
    - 1: take [1]
    - 2: take [1,1]
    - 3: take [1,1,1]
    - 4: take [4]
    - 5: take [4,1]
    - 6: take [4,1,1]
    - 7: take [4,1,1,1]
    You can make 8 consecutive integer values starting from 0.

**Example 3:**
    
    
    **Input:** coins = [1,4,10,3,1]
    **Output:** 20

**Constraints:**

  * `coins.length == n`
  * `1 <= n <= 4 * 10^4`
  * `1 <= coins[i] <= 4 * 10^4`

---

## 🐍 Python Solutions

**Python tests:** [`Solution1798_MaximumNumberOfConsecutiveValuesYouCanMake_Approach1_test.py`](../../../../../../test/python/arrays/lc_1798_maximum_number_of_consecutive_values_you_can_make/Solution1798_MaximumNumberOfConsecutiveValuesYouCanMake_Approach1_test.py) · [`Solution1798_MaximumNumberOfConsecutiveValuesYouCanMake_Approach2_test.py`](../../../../../../test/python/arrays/lc_1798_maximum_number_of_consecutive_values_you_can_make/Solution1798_MaximumNumberOfConsecutiveValuesYouCanMake_Approach2_test.py)

### 🐍 Python 1: Simple solution with comments — [`Solution1798_MaximumNumberOfConsecutiveValuesYouCanMake_Approach1.py`](./Solution1798_MaximumNumberOfConsecutiveValuesYouCanMake_Approach1.py)

```python
class Solution1798_MaximumNumberOfConsecutiveValuesYouCanMake_Approach1:
    def getMaximumConsecutive(self, A: List[int]) -> int:
        # Sort coins and keep trying to add possible values.

        # Previous interval.
        # [0, cur]

        # Next interval by adding e.
        # [e, e+cur]

        # If there is a gap, we just need to stop.

        A.sort()
        cur = 0
        for e in A:
            if cur + 1 < e:
                return cur+1
            cur += e

        return cur+1
```

### 🐍 Python 2: sort  — [`Solution1798_MaximumNumberOfConsecutiveValuesYouCanMake_Approach2.py`](./Solution1798_MaximumNumberOfConsecutiveValuesYouCanMake_Approach2.py)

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

_Explanation source: [original post](https://leetcode.com/problems/maximum-number-of-consecutive-values-you-can-make/solutions/8196120/)_

```python
class Solution1798_MaximumNumberOfConsecutiveValuesYouCanMake_Approach2:
    def getMaximumConsecutive(self, coins: List[int]) -> int:
        """
        For each coin value, we ask the question, what's the maximum range
        we can get using ONLY up to that coin value.

        For sorted coins: c0, c1, ..., cn, we get the range [0, max_val].
        Now adding new coin c_{n+1}, we should be able to get [c_{n+1}, c_{n+1} + max_val]
        If this new range doesn't overlap with previous range, meaning there's a break
        and hence the maximum we can return is max_val. If they do overlap, meaning
        we can get to c_{n+1} + max_val. Repeat.

        Time complexity = O(nlogn)
        """
        min_val = max_val = 0
        coins.sort()
        for c in coins:
            new_min, new_max = min_val + c, max_val + c
            if new_min > max_val + 1:
                break
            max_val = new_max
        return max_val + 1
```
