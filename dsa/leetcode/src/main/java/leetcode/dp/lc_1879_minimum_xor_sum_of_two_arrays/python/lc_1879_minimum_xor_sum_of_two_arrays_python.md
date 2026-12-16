[← Back to Dynamic Programming](../../README.md)

# 🧩 #1879 — Minimum XOR Sum of Two Arrays (Python)

## 📖 Problem Statement

You are given two integer arrays `nums1` and `nums2` of length `n`.

The **XOR sum** of the two integer arrays is `(nums1[0] XOR nums2[0]) + (nums1[1] XOR nums2[1]) + ... + (nums1[n - 1] XOR nums2[n - 1])` (**0-indexed**).

  * For example, the **XOR sum** of `[1,2,3]` and `[3,2,1]` is equal to `(1 XOR 3) + (2 XOR 2) + (3 XOR 1) = 2 + 0 + 2 = 4`.



Rearrange the elements of `nums2` such that the resulting **XOR sum** is **minimized**.

Return _the**XOR sum** after the rearrangement_.

**Example 1:**
    
    
    **Input:** nums1 = [1,2], nums2 = [2,3]
    **Output:** 2
    **Explanation:** Rearrange nums2 so that it becomes [3,2].
    The XOR sum is (1 XOR 3) + (2 XOR 2) = 2 + 0 = 2.

**Example 2:**
    
    
    **Input:** nums1 = [1,0,3], nums2 = [5,3,4]
    **Output:** 8
    **Explanation:** Rearrange nums2 so that it becomes [5,4,3]. 
    The XOR sum is (1 XOR 5) + (0 XOR 4) + (3 XOR 3) = 4 + 4 + 0 = 8.
    

**Constraints:**

  * `n == nums1.length`
  * `n == nums2.length`
  * `1 <= n <= 14`
  * `0 <= nums1[i], nums2[i] <= 10^7`

---

## 🐍 Python Solutions

**Python tests:** [`Solution1879_MinimumXorSumOfTwoArrays_test.py`](../../../../../../test/python/dp/lc_1879_minimum_xor_sum_of_two_arrays/Solution1879_MinimumXorSumOfTwoArrays_test.py)

### 🐍 Python 1: Minimum Xor sum of two arrays function - Python3 — [`Solution1879_MinimumXorSumOfTwoArrays.py`](./Solution1879_MinimumXorSumOfTwoArrays.py)

#### 📝 Explanation

---
**Intuition**

Each element in `nums1` must be paired with exactly one unused element in `nums2`.
The total xor sum depends only on which pairs are chosen, not on their order.
Enumerating all pairings can be done incrementally by tracking used elements with a bitmask.

---
**Approach**

* use dynamic programming over bitmasks, where each mask represents which elements of `nums2` are already used ;
* let `dp[mask]` be the minimum xor sum achievable for the current mask ;
* the number of set bits in `mask` determines the index in `nums1` to be paired next ;
* for every unset bit in the mask, try pairing the next `nums1` element with the corresponding `nums2` element ;
* update the next mask with the minimal accumulated cost ;
* the final answer is stored in the full mask state.

---
**Complexity**

* **time:** $$O(n \times 2^n)$$ ;
* **space:** $$O(2^n)$$.

_Explanation source: [original post](https://leetcode.com/problems/minimum-xor-sum-of-two-arrays/solutions/7476055/)_

```python
class Solution1879_MinimumXorSumOfTwoArrays :
    def minimumXORSum( self, nums1 : List[int], nums2 : List[int] ) -> int :
        fullMask = 1 << len(nums1)
        dp = [2147483647 for mask in range(fullMask)]
        dp[0] = 0
        for mask in range(fullMask) :
            index = bin(mask).count("1")
            if index >= len(nums1) :
                continue
            for jndex in range(len(nums1)) :
                if (mask & (1 << jndex)) == 0 :
                    nextMask = mask | (1 << jndex)
                    cost = dp[mask] + (nums1[index] ^ nums2[jndex])
                    if cost < dp[nextMask] :
                        dp[nextMask] = cost
        return dp[fullMask - 1]
```
