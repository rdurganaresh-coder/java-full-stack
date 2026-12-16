[← Back to Bit Manipulation & Math](../../README.md)

# 🧩 #1969 — Minimum Non-Zero Product of the Array Elements (Python)

## 📖 Problem Statement

You are given a positive integer `p`. Consider an array `nums` (**1-indexed**) that consists of the integers in the **inclusive** range `[1, 2^p - 1]` in their binary representations. You are allowed to do the following operation **any** number of times:

  * Choose two elements `x` and `y` from `nums`.
  * Choose a bit in `x` and swap it with its corresponding bit in `y`. Corresponding bit refers to the bit that is in the **same position** in the other integer.



For example, if `x = 11 _0_ 1` and `y = 00 _1_ 1`, after swapping the `2^nd` bit from the right, we have `x = 11 _1_ 1` and `y = 00 _0_ 1`.

Find the **minimum non-zero** product of `nums` after performing the above operation **any** number of times. Return _this product_ _**modulo** _`10^9 + 7`.

**Note:** The answer should be the minimum product **before** the modulo operation is done.

**Example 1:**
    
    
    **Input:** p = 1
    **Output:** 1
    **Explanation:** nums = [1].
    There is only one element, so the product equals that element.
    

**Example 2:**
    
    
    **Input:** p = 2
    **Output:** 6
    **Explanation:** nums = [01, 10, 11].
    Any swap would either make the product 0 or stay the same.
    Thus, the array product of 1 * 2 * 3 = 6 is already minimized.
    

**Example 3:**
    
    
    **Input:** p = 3
    **Output:** 1512
    **Explanation:** nums = [001, 010, 011, 100, 101, 110, 111]
    - In the first operation we can swap the leftmost bit of the second and fifth elements.
        - The resulting array is [001, _1_ 10, 011, 100, _0_ 01, 110, 111].
    - In the second operation we can swap the middle bit of the third and fourth elements.
        - The resulting array is [001, 110, 0 _0_ 1, 1 _1_ 0, 001, 110, 111].
    The array product is 1 * 6 * 1 * 6 * 1 * 6 * 7 = 1512, which is the minimum possible product.
    

**Constraints:**

  * `1 <= p <= 60`

---

## 🐍 Python Solutions

**Python tests:** [`Solution1969_MinimumNonZeroProductOfTheArrayElements_Approach1_test.py`](../../../../../../test/python/math_bits/lc_1969_minimum_non_zero_product_of_the_array_elements/Solution1969_MinimumNonZeroProductOfTheArrayElements_Approach1_test.py) · [`Solution1969_MinimumNonZeroProductOfTheArrayElements_Approach2_test.py`](../../../../../../test/python/math_bits/lc_1969_minimum_non_zero_product_of_the_array_elements/Solution1969_MinimumNonZeroProductOfTheArrayElements_Approach2_test.py)

### 🐍 Python 1: first — [`Solution1969_MinimumNonZeroProductOfTheArrayElements_Approach1.py`](./Solution1969_MinimumNonZeroProductOfTheArrayElements_Approach1.py)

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

_Explanation source: [original post](https://leetcode.com/problems/minimum-non-zero-product-of-the-array-elements/solutions/6238252/)_

```python
class Solution1969_MinimumNonZeroProductOfTheArrayElements_Approach1:
    def minNonZeroProduct(self, p):
        return (pow(2**p -2, 2**(p-1) - 1, 10**9 + 7) * (2**p - 1)) % (10**9 + 7)
```

### 🐍 Python 2: Recursion — [`Solution1969_MinimumNonZeroProductOfTheArrayElements_Approach2.py`](./Solution1969_MinimumNonZeroProductOfTheArrayElements_Approach2.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
Notice how the third example's pattern goes like:
1 * 6 * 1 * 6 * 1 * 6 * 7

1 = minimum number
7 = the number in mid ( max value // 2) i.e max value = 2 ** p -1
6 = max value -1
 meaning if we multiply smartly everytime we will minimize it.

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
$$O(log(y))$$ y being the number we keep dividing

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
$$O(P)$$

_Explanation source: [original post](https://leetcode.com/problems/minimum-non-zero-product-of-the-array-elements/solutions/7024466/)_

```python
class Solution1969_MinimumNonZeroProductOfTheArrayElements_Approach2:
    def minNonZeroProduct(self, p: int) -> int:
        MOD = 10**9 + 7
        max_val = 2**p - 1

        def rec(x, y):
            if y == 0:
                return 1
            half = rec(x, y//2)
            if y % 2 == 0:
                return (half * half) % MOD
            else:
                return (half * half * x) % MOD

        mid = max_val // 2
        return (rec(max_val - 1, mid) * max_val) % MOD
```
