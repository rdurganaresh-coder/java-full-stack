[← Back to Bit Manipulation & Math](../../README.md)

# 🧩 #628 — Maximum Product of Three Numbers (Python)

## 📖 Problem Statement

You are given an integer array `nums`.

Find three numbers whose product is **maximum** and return the **maximum** product.

**Example 1:**

**Input:** nums = [1,2,-3]

**Output:** -6

**Explanation:**

The only three numbers are 1, 2, and -3, so the maximum product is `1 * 2 * -3 = -6`.

**Example 2:**

**Input:** nums = [1,2,3,4]

**Output:** 24

**Explanation:**

The largest product comes from the three greatest numbers: `2 * 3 * 4 = 24`.

**Example 3:**

**Input:** nums = [-1,-2,-3]

**Output:** -6

**Explanation:**

The only three numbers are -1, -2, and -3, so the maximum product is `(-1) * (-2) * (-3) = -6`.

**Constraints:**

  * `3 <= nums.length <= 10^4`
  * `-1000 <= nums[i] <= 1000`

---

## 🐍 Python Solutions

**Python tests:** [`Solution0628_MaximumProductOfThreeNumbers_Approach1_test.py`](../../../../../../test/python/math_bits/lc_0628_maximum_product_of_three_numbers/Solution0628_MaximumProductOfThreeNumbers_Approach1_test.py) · [`Solution0628_MaximumProductOfThreeNumbers_Approach2_test.py`](../../../../../../test/python/math_bits/lc_0628_maximum_product_of_three_numbers/Solution0628_MaximumProductOfThreeNumbers_Approach2_test.py) · [`Solution0628_MaximumProductOfThreeNumbers_Approach3_test.py`](../../../../../../test/python/math_bits/lc_0628_maximum_product_of_three_numbers/Solution0628_MaximumProductOfThreeNumbers_Approach3_test.py)

### 🐍 Python 1: Clean ✅ | Simple ✨ | Beats 💯% | 2-Liner 📝| Easy to Understand 💡  — [`Solution0628_MaximumProductOfThreeNumbers_Approach1.py`](./Solution0628_MaximumProductOfThreeNumbers_Approach1.py)

#### 📝 Explanation

**Intuition**

This problem asks us to find the maximum product of any three numbers in an array. The key insight is that the maximum product can come from either the three largest numbers (all positive or mixed), or the two smallest numbers (most negative) multiplied by the largest number (negative × negative × positive = large positive). Sorting helps identify these extremes.

**Approach**

We'll use a sorting with extreme comparison strategy:
1. **Sorting**: Arrange array in ascending order to access extremes easily
2. **Case 1 - Three largest**: Product of last three elements (nums[-1] × nums[-2] × nums[-3])
3. **Case 2 - Two smallest + largest**: Product of first two and last (nums[0] × nums[1] × nums[-1])
4. **Maximum selection**: Return the larger of these two products
5. **Edge handling**: This approach handles negative numbers, zeros, and all-positive arrays

This approach considers both scenarios where maximum product can occur.

**Complexity**

- Time complexity: $$O(n \log n)$$
  Where n is the array length, dominated by the sorting operation.

- Space complexity: $$O(1)$$
  We use constant extra space (sorting is typically in-place).

_Explanation source: [original post](https://leetcode.com/problems/maximum-product-of-three-numbers/solutions/7561765/)_

```python
class Solution0628_MaximumProductOfThreeNumbers_Approach1(object):
    def maximumProduct(self, nums):
        nums.sort()
        return max(nums[-1]*nums[-2]*nums[-3], nums[-1]*nums[0]*nums[1])
```

### 🐍 Python 2: 1ms | Beats 71.43% 👏 || Easy Approach and Step-by-Step Breakdown 💯🔥 — [`Solution0628_MaximumProductOfThreeNumbers_Approach2.py`](./Solution0628_MaximumProductOfThreeNumbers_Approach2.py)

#### 📝 Explanation

---

**Approach**

I iterate through the array only once.

While traversing, I keep track of:

* The three largest numbers.
* The two smallest numbers.

For every number:

* I update the three largest values if needed.
* I also update the two smallest values if needed.

After processing the entire array, I calculate:

* `largest1 * largest2 * largest3`
* `smallest1 * smallest2 * largest1`

The larger of these two products is the answer.

---

_Explanation source: [original post](https://leetcode.com/problems/maximum-product-of-three-numbers/solutions/8420625/)_

```python
class Solution0628_MaximumProductOfThreeNumbers_Approach2:
    def maximumProduct(self, nums: List[int]) -> int:

        max1 = float("-inf")
        max2 = float("-inf")
        max3 = float("-inf")

        min1 = float("inf")
        min2 = float("inf")

        for num in nums:

            if num >= max1:
                max3 = max2
                max2 = max1
                max1 = num
            elif num >= max2:
                max3 = max2
                max2 = num
            elif num >= max3:
                max3 = num

            if num <= min1:
                min2 = min1
                min1 = num
            elif num <= min2:
                min2 = num

        product1 = max1 * max2 * max3

        product2 = min1 * min2 * max1

        return max(product1, product2)
```

### 🐍 Python 3: 🎯SUPER EASY FOR BEGINNERS 👏 — [`Solution0628_MaximumProductOfThreeNumbers_Approach3.py`](./Solution0628_MaximumProductOfThreeNumbers_Approach3.py)

```python
class Solution0628_MaximumProductOfThreeNumbers_Approach3:
    def maximumProduct(self, nums: List[int]) -> int:

        a = sorted(nums)
        return max(a[-1]*a[-2]*a[-3], a[0]*a[1]*a[-1])

        # nums[-1]*nums[-2]*nums[-3] gives the product of 3 maximum number (positive)

        # nums[0]*nums[1]*nums[-1] gives the product of 2 biggest negative number          not considering the negative sign and the biggest positive number.
```
