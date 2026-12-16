[← Back to Sliding Window & Two Pointers](../../README.md)

# 🧩 #3411 — Maximum Subarray With Equal Products (Python)

## 📖 Problem Statement

You are given an array of **positive** integers `nums`.

An array `arr` is called **product equivalent** if `prod(arr) == lcm(arr) * gcd(arr)`, where:

  * `prod(arr)` is the product of all elements of `arr`.
  * `gcd(arr)` is the GCD of all elements of `arr`.
  * `lcm(arr)` is the LCM of all elements of `arr`.



Return the length of the **longest** **product equivalent** subarray of `nums`.

**Example 1:**

**Input:** nums = [1,2,1,2,1,1,1]

**Output:** 5

**Explanation:**

The longest product equivalent subarray is `[1, 2, 1, 1, 1]`, where `prod([1, 2, 1, 1, 1]) = 2`, `gcd([1, 2, 1, 1, 1]) = 1`, and `lcm([1, 2, 1, 1, 1]) = 2`.

**Example 2:**

**Input:** nums = [2,3,4,5,6]

**Output:** 3

**Explanation:**

The longest product equivalent subarray is `[3, 4, 5].`

**Example 3:**

**Input:** nums = [1,2,3,1,4,5,1]

**Output:** 5

**Constraints:**

  * `2 <= nums.length <= 100`
  * `1 <= nums[i] <= 10`

---

## 🐍 Python Solutions

**Python tests:** [`Solution3411_MaximumSubarrayWithEqualProducts_Approach1_test.py`](../../../../../../test/python/two_pointers/lc_3411_maximum_subarray_with_equal_products/Solution3411_MaximumSubarrayWithEqualProducts_Approach1_test.py) · [`Solution3411_MaximumSubarrayWithEqualProducts_Approach2_test.py`](../../../../../../test/python/two_pointers/lc_3411_maximum_subarray_with_equal_products/Solution3411_MaximumSubarrayWithEqualProducts_Approach2_test.py) · [`Solution3411_MaximumSubarrayWithEqualProducts_Approach3_test.py`](../../../../../../test/python/two_pointers/lc_3411_maximum_subarray_with_equal_products/Solution3411_MaximumSubarrayWithEqualProducts_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution3411_MaximumSubarrayWithEqualProducts_Approach1.py`](./Solution3411_MaximumSubarrayWithEqualProducts_Approach1.py)

```python
class Solution3411_MaximumSubarrayWithEqualProducts_Approach1:
    def maxLength(self, nums: List[int]) -> int:
        res = 0
        for i in range(len(nums)):
            prod_val = nums[i]
            gcd_val = nums[i]
            lcm_val = nums[i]
            for j in range(i + 1, len(nums)):
                prod_val = prod_val * nums[j]
                gcd_val = gcd(gcd_val, nums[j])
                lcm_val = lcm(lcm_val, nums[j])
                if prod_val > gcd_val * lcm_val:
                    break
                if prod_val == gcd_val * lcm_val:
                    res = max(res, j - i + 1)
        return res
```

### 🐍 Python 2: Official Editorial #2 — [`Solution3411_MaximumSubarrayWithEqualProducts_Approach2.py`](./Solution3411_MaximumSubarrayWithEqualProducts_Approach2.py)

```python
class Solution3411_MaximumSubarrayWithEqualProducts_Approach2:
    def maxLength(self, nums: List[int]) -> int:
        from math import gcd

        res = 2
        prod_val = 1
        n = len(nums)
        start, end = 0, 0

        while end < n:
            while gcd(prod_val, nums[end]) > 1:
                prod_val //= nums[start]
                start += 1
            prod_val *= nums[end]
            res = max(res, end - start + 1)
            end += 1

        return res
```

### 🐍 Python 3: ✅ Two Can Share a Prime, Three Can't | Proof | One Pass | O(nlogv) — [`Solution3411_MaximumSubarrayWithEqualProducts_Approach3.py`](./Solution3411_MaximumSubarrayWithEqualProducts_Approach3.py)

#### 📝 Explanation

**Intuition**

We need the longest subarray whose product equals . Try a few:

**Two numbers always work. Three or more work exactly when no two of them share a factor.**

**Why: One Prime at a Time**

Look only at the s inside each number, like  and :

The product gets every . The lcm gets only the largest group and the gcd only the smallest, so  gets two groups.

**Two numbers.**
Two groups are all there is, so the two sides always match.

**Three or more.**
The other groups are lost, so they must be empty. The smallest group can't be bigger than them, so it's empty too, and only one number has any s.

The same holds for every prime. Formal proof is at the end.

**Approach: Window Without Shared Factors**

**Start from 2.**
Any two neighbours work, so the answer is at least .

**The product knows every factor in the window.**
A new number  shares a factor with some number in the window exactly when it shares one with their product. While it does, drop numbers from the left:

**Then x joins, and we measure the window.**

**The product stays small.**
Numbers up to  that share no factors multiply to at most .

**Complexity**

$$O(nlogv)$$ Time and $$O(1)$$ Space

**Proof**

Take a prime $$p$$ and let $$e_1 \le e_2 \le \dots \le e_k$$ be its exponents in the $$k$$ numbers, in sorted order. The exponent of $$p$$ is $$e_1 + \dots + e_k$$ in the product, $$e_1$$ in the gcd and $$e_k$$ in the lcm. So the product equals  exactly when, for every prime,

$$e_1 + e_2 + \dots + e_k = e_1 + e_k$$

For $$k = 2$$ both sides are $$e_1 + e_2$$, so it always holds.
For $$k \ge 3$$ it says $$e_2 = \dots = e_{k-1} = 0$$, and then $$e_1 = 0$$ as well, because $$e_1 \le e_2$$. So $$p$$ divides at most one of the numbers. Conversely, if $$p$$ divides at most one number, then $$e_1 = \dots = e_{k-1} = 0$$ and both sides are $$e_k$$.
This holds for every prime exactly when no two numbers share a factor.

_Explanation source: [original post](https://leetcode.com/problems/maximum-subarray-with-equal-products/solutions/8622781/)_

```python
class Solution3411_MaximumSubarrayWithEqualProducts_Approach3:
    def maxLength(self, nums: list[int]) -> int:
        best, left, product = 2, 0, 1
        for right, x in enumerate(nums):
            while gcd(product, x) > 1:
                product //= nums[left]
                left += 1
            product *= x
            best = max(best, right - left + 1)
        return best
```
