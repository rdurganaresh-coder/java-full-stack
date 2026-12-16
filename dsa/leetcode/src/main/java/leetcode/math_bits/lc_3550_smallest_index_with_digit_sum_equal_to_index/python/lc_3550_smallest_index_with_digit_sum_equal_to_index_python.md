[← Back to Bit Manipulation & Math](../../README.md)

# 🧩 #3550 — Smallest Index With Digit Sum Equal to Index (Python)

## 📖 Problem Statement

You are given an integer array `nums`.

Return the **smallest** index `i` such that the sum of the digits of `nums[i]` is equal to `i`.

If no such index exists, return `-1`.

**Example 1:**

**Input:** nums = [1,3,2]

**Output:** 2

**Explanation:**

  * For `nums[2] = 2`, the sum of digits is 2, which is equal to index `i = 2`. Thus, the output is 2.



**Example 2:**

**Input:** nums = [1,10,11]

**Output:** 1

**Explanation:**

  * For `nums[1] = 10`, the sum of digits is `1 + 0 = 1`, which is equal to index `i = 1`.
  * For `nums[2] = 11`, the sum of digits is `1 + 1 = 2`, which is equal to index `i = 2`.
  * Since index 1 is the smallest, the output is 1.



**Example 3:**

**Input:** nums = [1,2,3]

**Output:** -1

**Explanation:**

  * Since no index satisfies the condition, the output is -1.



**Constraints:**

  * `1 <= nums.length <= 100`
  * `0 <= nums[i] <= 1000`

---

## 🐍 Python Solutions

**Python tests:** [`Solution3550_SmallestIndexWithDigitSumEqualToIndex_Approach1_test.py`](../../../../../../test/python/math_bits/lc_3550_smallest_index_with_digit_sum_equal_to_index/Solution3550_SmallestIndexWithDigitSumEqualToIndex_Approach1_test.py) · [`Solution3550_SmallestIndexWithDigitSumEqualToIndex_Approach2_test.py`](../../../../../../test/python/math_bits/lc_3550_smallest_index_with_digit_sum_equal_to_index/Solution3550_SmallestIndexWithDigitSumEqualToIndex_Approach2_test.py) · [`Solution3550_SmallestIndexWithDigitSumEqualToIndex_Approach3_test.py`](../../../../../../test/python/math_bits/lc_3550_smallest_index_with_digit_sum_equal_to_index/Solution3550_SmallestIndexWithDigitSumEqualToIndex_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution3550_SmallestIndexWithDigitSumEqualToIndex_Approach1.py`](./Solution3550_SmallestIndexWithDigitSumEqualToIndex_Approach1.py)

```python
class Solution3550_SmallestIndexWithDigitSumEqualToIndex_Approach1:
    def smallestIndex(self, nums: list[int]) -> int:
        def get_digit_sum(num: int) -> int:
            total = 0

            while num:
                num, digit = divmod(num, 10)
                total += digit

            return total

        for i, num in enumerate(nums):
            if get_digit_sum(num) == i:
                return i

        return -1
```

### 🐍 Python 2: Nested loop for digit sums|0ms — [`Solution3550_SmallestIndexWithDigitSumEqualToIndex_Approach2.py`](./Solution3550_SmallestIndexWithDigitSumEqualToIndex_Approach2.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
Compute digit sum for every nums[i] in a nested loop until `digit sum==i`.
**Approach**

<!-- Describe your approach to solving the problem. -->
1. Let `n=|nums|`
2. Proceed the loop as follows:

3. when the loop is through, there is no such i, return -1
4. Python code is implemented in a similar way by using while loop with `divmod` for inner loop.
5. Thanks to @Jordinario & @eunice, due to constaints `digitSum<=27`, it is sufficient only to check `i<28`. An optimized version is done.
**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
$O(n\log_{10} \max(x))\to O(\min(n, 28) \log_{10}\max(x))$
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
$O(1)$
**Code |C++ 0ms**

**Python |0ms**

_Explanation source: [original post](https://leetcode.com/problems/smallest-index-with-digit-sum-equal-to-index/solutions/8536991/)_

```python
class Solution3550_SmallestIndexWithDigitSumEqualToIndex_Approach2:
    def smallestIndex(self, nums: List[int]) -> int:
        for i, x in enumerate(nums):
            digitSum=0
            while x>0:
                x, r=divmod(x, 10)
                digitSum+=r
            if digitSum==i: return i
        return -1
```

### 🐍 Python 3: ᯓ★ 100% Beats ⚡︎ • Easy Approach ★ Less Theory • Pookie POTD! ✈︎ — [`Solution3550_SmallestIndexWithDigitSumEqualToIndex_Approach3.py`](./Solution3550_SmallestIndexWithDigitSumEqualToIndex_Approach3.py)

#### 📝 Explanation

***All Life is Problem Solving!***

**⧉ Approach**

**ᯓ★ Complexity**

**Time complexity : O(n × d)**

**Space complexity : O(1)**

---

***If you found this article helpful!***

***follow for more HighQuality articles!***

_Explanation source: [original post](https://leetcode.com/problems/smallest-index-with-digit-sum-equal-to-index/solutions/8537026/)_

```python
class Solution3550_SmallestIndexWithDigitSumEqualToIndex_Approach3:
    def smallestIndex(self, nums):

        for i in range(len(nums)):
            x = nums[i]
            total = 0

            while x > 0:
                total += x % 10
                x //= 10

            if total == i:
                return i

        return -1
```
