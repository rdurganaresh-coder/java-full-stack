[← Back to Bit Manipulation & Math](../../README.md)

# 🧩 #2584 — Split the Array to Make Coprime Products (Python)

## 📖 Problem Statement

You are given a **0-indexed** integer array `nums` of length `n`.

A **split** at an index `i` where `0 <= i <= n - 2` is called **valid** if the product of the first `i + 1` elements and the product of the remaining elements are coprime.

  * For example, if `nums = [2, 3, 3]`, then a split at the index `i = 0` is valid because `2` and `9` are coprime, while a split at the index `i = 1` is not valid because `6` and `3` are not coprime. A split at the index `i = 2` is not valid because `i == n - 1`.



Return _the smallest index_`i` _at which the array can be split validly or_`-1` _if there is no such split_.

Two values `val1` and `val2` are coprime if `gcd(val1, val2) == 1` where `gcd(val1, val2)` is the greatest common divisor of `val1` and `val2`.

**Example 1:**

![](../java/images/lc_2584_split_the_array_to_make_coprime_products_img1.png)
    
    
    **Input:** nums = [4,7,8,15,3,5]
    **Output:** 2
    **Explanation:** The table above shows the values of the product of the first i + 1 elements, the remaining elements, and their gcd at each index i.
    The only valid split is at index 2.
    

**Example 2:**

![](../java/images/lc_2584_split_the_array_to_make_coprime_products_img2.png)
    
    
    **Input:** nums = [4,7,15,8,3,5]
    **Output:** -1
    **Explanation:** The table above shows the values of the product of the first i + 1 elements, the remaining elements, and their gcd at each index i.
    There is no valid split.
    

**Constraints:**

  * `n == nums.length`
  * `1 <= n <= 10^4`
  * `1 <= nums[i] <= 10^6`

---

## 🐍 Python Solutions

**Python tests:** [`Solution2584_SplitTheArrayToMakeCoprimeProducts_test.py`](../../../../../../test/python/math_bits/lc_2584_split_the_array_to_make_coprime_products/Solution2584_SplitTheArrayToMakeCoprimeProducts_test.py)

### 🐍 Python 1: Beats 100% | O(M log log M + n * (log M / log log M)) — [`Solution2584_SplitTheArrayToMakeCoprimeProducts.py`](./Solution2584_SplitTheArrayToMakeCoprimeProducts.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity:
Precomputation: O(M log log M)
Per test case: O(n * number_of_distinct_prime_factors)

- Worst case:
O(M log log M + n * (log M / log log M))

- Practical:
O(M log log M + n log log M)

- Space complexity:
O(M log log M) From sieve

_Explanation source: [original post](https://leetcode.com/problems/split-the-array-to-make-coprime-products/solutions/8297858/)_

```python
# Precompute distinct prime factors for every number up to 10^6
MAXN = 10**6 + 1

sieve = [[] for _ in range(MAXN)]

for i in range(2, MAXN):
    if not sieve[i]:                     # i is prime
        for j in range(i, MAXN, i):
            sieve[j].append(i)


class Solution2584_SplitTheArrayToMakeCoprimeProducts:
    def findValidSplit(self, nums: List[int]) -> int:
        """
        Idea:
        A split is invalid if some prime factor appears on both sides.

        We greedily maintain the farthest index 'ans' that must belong
        to the left side because of shared prime factors.

        For every prime:
        - first time seen -> store its first index
        - seen again while its first occurrence is inside current left segment
          -> we must extend the segment to current index

        Similar to interval merging / partition labels.
        """

        firstIndex = {}
        ans = 0

        for i, num in enumerate(nums):

            for prime in sieve[num]:

                # First occurrence of this prime
                if prime not in firstIndex:
                    firstIndex[prime] = i

                # Prime already exists in current left segment,
                # so current index must also stay in left segment
                elif firstIndex[prime] <= ans:
                    ans = i

        return -1 if ans == len(nums) - 1 else ans
```
