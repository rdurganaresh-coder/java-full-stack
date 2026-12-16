[← Back to Bit Manipulation & Math](../../README.md)

# 🧩 #2980 — Check if Bitwise OR Has Trailing Zeros (Python)

## 📖 Problem Statement

You are given an array of **positive** integers `nums`.

You have to check if it is possible to select **two or more** elements in the array such that the bitwise `OR` of the selected elements has **at least** one trailing zero in its binary representation.

For example, the binary representation of `5`, which is `"101"`, does not have any trailing zeros, whereas the binary representation of `4`, which is `"100"`, has two trailing zeros.

Return `true` _if it is possible to select two or more elements whose bitwise_ `OR` _has trailing zeros, return_ `false` _otherwise_.

**Example 1:**
    
    
    **Input:** nums = [1,2,3,4,5]
    **Output:** true
    **Explanation:** If we select the elements 2 and 4, their bitwise OR is 6, which has the binary representation "110" with one trailing zero.
    

**Example 2:**
    
    
    **Input:** nums = [2,4,8,16]
    **Output:** true
    **Explanation:** If we select the elements 2 and 4, their bitwise OR is 6, which has the binary representation "110" with one trailing zero.
    Other possible ways to select elements to have trailing zeroes in the binary representation of their bitwise OR are: (2, 8), (2, 16), (4, 8), (4, 16), (8, 16), (2, 4, 8), (2, 4, 16), (2, 8, 16), (4, 8, 16), and (2, 4, 8, 16).
    

**Example 3:**
    
    
    **Input:** nums = [1,3,5,7,9]
    **Output:** false
    **Explanation:** There is no possible way to select two or more elements to have trailing zeros in the binary representation of their bitwise OR.
    

**Constraints:**

  * `2 <= nums.length <= 100`
  * `1 <= nums[i] <= 100`

---

## 🐍 Python Solutions

**Python tests:** [`Solution2980_CheckIfBitwiseOrHasTrailingZeros_Approach1_test.py`](../../../../../../test/python/math_bits/lc_2980_check_if_bitwise_or_has_trailing_zeros/Solution2980_CheckIfBitwiseOrHasTrailingZeros_Approach1_test.py) · [`Solution2980_CheckIfBitwiseOrHasTrailingZeros_Approach2_test.py`](../../../../../../test/python/math_bits/lc_2980_check_if_bitwise_or_has_trailing_zeros/Solution2980_CheckIfBitwiseOrHasTrailingZeros_Approach2_test.py) · [`Solution2980_CheckIfBitwiseOrHasTrailingZeros_Approach3_test.py`](../../../../../../test/python/math_bits/lc_2980_check_if_bitwise_or_has_trailing_zeros/Solution2980_CheckIfBitwiseOrHasTrailingZeros_Approach3_test.py)

### 🐍 Python 1: Check if bitwise or has trailing zeros sol. in py — [`Solution2980_CheckIfBitwiseOrHasTrailingZeros_Approach1.py`](./Solution2980_CheckIfBitwiseOrHasTrailingZeros_Approach1.py)

```python
class Solution2980_CheckIfBitwiseOrHasTrailingZeros_Approach1:
    def hasTrailingZeros(self, nums: List[int]) -> bool:
        for i in range(len(nums)):
            for j in range(i+1,len(nums)):
                a=nums[i] | nums[j]
                if bin(a)[-1]=='0':
                    return True
        return False
```

### 🐍 Python 2: Pairwise OR Parity Check | C++ Java Python JS — [`Solution2980_CheckIfBitwiseOrHasTrailingZeros_Approach2.py`](./Solution2980_CheckIfBitwiseOrHasTrailingZeros_Approach2.py)

#### 📝 Explanation

**Intuition**

**A trailing zero means the lowest bit is 0, and an OR's lowest bit is 0 only when every number in it has lowest bit 0.** So a valid selection is any set of at least two even numbers, and if such a set exists, any two of its members already work.

That reduces "two or more elements" to "some pair".

**Approach**

Try every pair `i < j` and return `true` as soon as `(nums[i] | nums[j]) % 2 == 0`. If no pair works, return `false`.

For `nums = [1,2,3,4,5]`: every pair with 1 is odd (`1|2 = 3`, `1|3 = 3`, `1|4 = 5`, `1|5 = 5`), `2|3 = 3` is odd, and `2|4 = 6` is `110` in binary. The answer is **true**.

*Why are pairs enough?* If a bigger selection has an even OR, all its members are even, so any two of them also have an even OR.

*Is there a faster way?* Yes: count the even numbers and check that there are at least 2, in $O(n)$. With `n <= 100` the pair loop is at most 4,950 checks, so both are instant.

**Complexity**

- Time complexity: $O(n^2)$ -- every pair in the worst case
- Space complexity: $O(1)$

_Explanation source: [original post](https://leetcode.com/problems/check-if-bitwise-or-has-trailing-zeros/solutions/8591904/)_

```python
class Solution2980_CheckIfBitwiseOrHasTrailingZeros_Approach2:
    def hasTrailingZeros(self, nums: List[int]) -> bool:
        n = len(nums)
        for i in range(n):
            for j in range(i + 1, n):
                if (nums[i] | nums[j]) % 2 == 0:
                    return True
        return False
```

### 🐍 Python 3: Pure observation question | Easiest most optimal approach — [`Solution2980_CheckIfBitwiseOrHasTrailingZeros_Approach3.py`](./Solution2980_CheckIfBitwiseOrHasTrailingZeros_Approach3.py)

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

_Explanation source: [original post](https://leetcode.com/problems/check-if-bitwise-or-has-trailing-zeros/solutions/8536782/)_

```python
class Solution2980_CheckIfBitwiseOrHasTrailingZeros_Approach3:
    def hasTrailingZeros(self, nums: List[int]) -> bool:
        count_even = 0
        for i in range(len(nums)):
            if nums[i]%2==0:
                count_even += 1

        if count_even > 1:
            return True
        else:
            return False
```
