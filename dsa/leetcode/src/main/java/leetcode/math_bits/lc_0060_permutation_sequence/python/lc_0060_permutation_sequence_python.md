[← Back to Bit Manipulation & Math](../../README.md)

# 🧩 #60 — Permutation Sequence (Python)

## 📖 Problem Statement

The set `[1, 2, 3, ..., n]` contains a total of `n!` unique permutations.

By listing and labeling all of the permutations in order, we get the following sequence for `n = 3`:

  1. `"123"`
  2. `"132"`
  3. `"213"`
  4. `"231"`
  5. `"312"`
  6. `"321"`



Given `n` and `k`, return the `k^th` permutation sequence.

**Example 1:**
    
    
    **Input:** n = 3, k = 3
    **Output:** "213"
    

**Example 2:**
    
    
    **Input:** n = 4, k = 9
    **Output:** "2314"
    

**Example 3:**
    
    
    **Input:** n = 3, k = 1
    **Output:** "123"
    

**Constraints:**

  * `1 <= n <= 9`
  * `1 <= k <= n!`

---

## 🐍 Python Solutions

**Python tests:** [`Solution0060_PermutationSequence_test.py`](../../../../../../test/python/math_bits/lc_0060_permutation_sequence/Solution0060_PermutationSequence_test.py)

### 🐍 Python 1: Mathematical Approach |⚡CLEAN CODE⚡| ✅✅BEATS 94.83%🍨| 🗝️ EASY EXPLANATION🧊 | — [`Solution0060_PermutationSequence.py`](./Solution0060_PermutationSequence.py)

#### 📝 Explanation

**Intuition**

The set [1, 2, 3, ..., n] contains a total of n! unique permutations.
We need to get kth permutation.

**Approach**

1. Initialize a list to store the no of permutation digits.
2. Initialize fact to count overall permutations possible and a stringbuilder for storing numbers.
3. Operation :
*  Add numbers to list and calculate factorial.
*  Divide fact by n, to get permutations for n-1 digits.
*  Decrement k for 0 indexed calculations.
4. While loop :
   *  Traverse in a endless while loop with base condition, untill list get empty.
   * Append (k / fact)th indexed number from list(e.g 16/6) to the stringbuilder.
   * Remove that number which is appended from list.
   *  Update k as (k % fact) and fact as (fact / list.size()).
5. Return string value of stringbuilder.

**Complexity**

- Time complexity:
O(n)

- Space complexity:
O(n)

_Explanation source: [original post](https://leetcode.com/problems/permutation-sequence/solutions/6604582/)_

```python
class Solution0060_PermutationSequence:
    def getPermutation(self, n: int, k: int) -> str:
        from math import factorial
        nums = list(range(1, n + 1))
        fact = factorial(n) // n
        k -= 1
        res = []
        while nums:
            res.append(str(nums[k // fact]))
            nums.pop(k // fact)
            if not nums:
                break
            k %= fact
            fact //= len(nums)
        return "".join(res)
```
