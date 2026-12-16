[← Back to Bit Manipulation & Math](../../README.md)

# 🧩 #2028 — Find Missing Observations (Python)

## 📖 Problem Statement

You have observations of `n + m` **6-sided** dice rolls with each face numbered from `1` to `6`. `n` of the observations went missing, and you only have the observations of `m` rolls. Fortunately, you have also calculated the **average value** of the `n + m` rolls.

You are given an integer array `rolls` of length `m` where `rolls[i]` is the value of the `i^th` observation. You are also given the two integers `mean` and `n`.

Return _an array of length_`n` _containing the missing observations such that the**average value** of the _`n + m` _rolls is**exactly** _`mean`. If there are multiple valid answers, return _any of them_. If no such array exists, return _an empty array_.

The **average value** of a set of `k` numbers is the sum of the numbers divided by `k`.

Note that `mean` is an integer, so the sum of the `n + m` rolls should be divisible by `n + m`.

**Example 1:**
    
    
    **Input:** rolls = [3,2,4,3], mean = 4, n = 2
    **Output:** [6,6]
    **Explanation:** The mean of all n + m rolls is (3 + 2 + 4 + 3 + 6 + 6) / 6 = 4.
    

**Example 2:**
    
    
    **Input:** rolls = [1,5,6], mean = 3, n = 4
    **Output:** [2,3,2,2]
    **Explanation:** The mean of all n + m rolls is (1 + 5 + 6 + 2 + 3 + 2 + 2) / 7 = 3.
    

**Example 3:**
    
    
    **Input:** rolls = [1,2,3,4], mean = 6, n = 4
    **Output:** []
    **Explanation:** It is impossible for the mean to be 6 no matter what the 4 missing rolls are.
    

**Constraints:**

  * `m == rolls.length`
  * `1 <= n, m <= 10^5`
  * `1 <= rolls[i], mean <= 6`

---

## 🐍 Python Solutions

**Python tests:** [`Solution2028_FindMissingObservations_test.py`](../../../../../../test/python/math_bits/lc_2028_find_missing_observations/Solution2028_FindMissingObservations_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution2028_FindMissingObservations.py`](./Solution2028_FindMissingObservations.py)

```python
class Solution2028_FindMissingObservations:
    def missingRolls(self, rolls: List[int], mean: int, n: int) -> List[int]:
        sum_rolls = sum(rolls)
        # Find the remaining sum.
        remaining_sum = mean * (n + len(rolls)) - sum_rolls
        # Check if sum is valid or not.
        if remaining_sum > 6 * n or remaining_sum < n:
            return []
        distribute_mean = remaining_sum // n
        mod = remaining_sum % n
        # Distribute the remaining mod elements in n_elements list.
        n_elements = [distribute_mean] * n
        for i in range(mod):
            n_elements[i] += 1
        return n_elements
```
