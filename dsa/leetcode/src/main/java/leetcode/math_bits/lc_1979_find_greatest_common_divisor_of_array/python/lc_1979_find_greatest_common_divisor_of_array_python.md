[← Back to Bit Manipulation & Math](../../README.md)

# 🧩 #1979 — Find Greatest Common Divisor of Array (Python)

## 📖 Problem Statement

Given an integer array `nums`, return****_the**greatest common divisor** of the smallest number and largest number in _`nums`.

The **greatest common divisor** of two numbers is the largest positive integer that evenly divides both numbers.

**Example 1:**
    
    
    **Input:** nums = [2,5,6,9,10]
    **Output:** 2
    **Explanation:**
    The smallest number in nums is 2.
    The largest number in nums is 10.
    The greatest common divisor of 2 and 10 is 2.
    

**Example 2:**
    
    
    **Input:** nums = [7,5,6,8,3]
    **Output:** 1
    **Explanation:**
    The smallest number in nums is 3.
    The largest number in nums is 8.
    The greatest common divisor of 3 and 8 is 1.
    

**Example 3:**
    
    
    **Input:** nums = [3,3]
    **Output:** 3
    **Explanation:**
    The smallest number in nums is 3.
    The largest number in nums is 3.
    The greatest common divisor of 3 and 3 is 3.
    

**Constraints:**

  * `2 <= nums.length <= 1000`
  * `1 <= nums[i] <= 1000`

---

## 🐍 Python Solutions

**Python tests:** [`Solution1979_FindGreatestCommonDivisorOfArray_Approach1_test.py`](../../../../../../test/python/math_bits/lc_1979_find_greatest_common_divisor_of_array/Solution1979_FindGreatestCommonDivisorOfArray_Approach1_test.py) · [`Solution1979_FindGreatestCommonDivisorOfArray_Approach2_test.py`](../../../../../../test/python/math_bits/lc_1979_find_greatest_common_divisor_of_array/Solution1979_FindGreatestCommonDivisorOfArray_Approach2_test.py) · [`Solution1979_FindGreatestCommonDivisorOfArray_Approach3_test.py`](../../../../../../test/python/math_bits/lc_1979_find_greatest_common_divisor_of_array/Solution1979_FindGreatestCommonDivisorOfArray_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution1979_FindGreatestCommonDivisorOfArray_Approach1.py`](./Solution1979_FindGreatestCommonDivisorOfArray_Approach1.py)

```python
import math


class Solution1979_FindGreatestCommonDivisorOfArray_Approach1:
    def findGCD(self, nums: List[int]) -> int:
        mx, mn = max(nums), min(nums)
        return math.gcd(mx, mn)
```

### 🐍 Python 2: Eucledian Algorithm | explained everything about it, how it works and why | video solution available — [`Solution1979_FindGreatestCommonDivisorOfArray_Approach2.py`](./Solution1979_FindGreatestCommonDivisorOfArray_Approach2.py)

#### 📝 Explanation

**Intuition**

**steps**

1. iterate over the array and find the min element and the max element
2. return gcd(min,max)

**Eucledian algorithm**

example:
a=36 and b=24

code of Eucledian Algorithm:
iterative:

Recursive:

**if you have to understand about eucledian algorithm, please watch out the video.**

_Explanation source: [original post](https://leetcode.com/problems/find-greatest-common-divisor-of-array/solutions/8403991/)_

```python
class Solution1979_FindGreatestCommonDivisorOfArray_Approach2:
    def findGCD(self, nums: List[int]) -> int:
        return gcd(min(nums), max(nums))
```

### 🐍 Python 3: 0ms | Beats 100.00% 👏 || Easy Approach and Step-by-Step Breakdown 💯🔥 — [`Solution1979_FindGreatestCommonDivisorOfArray_Approach3.py`](./Solution1979_FindGreatestCommonDivisorOfArray_Approach3.py)

#### 📝 Explanation

---

**Approach**

First, I scan the entire array once to find the smallest and largest numbers.

After I have both values, I use the Euclidean Algorithm.

The Euclidean Algorithm works like this:

* While the second number is not `0`,
* Replace the first number with the second.
* Replace the second number with the remainder of the first divided by the second.
* When the second number becomes `0`, the first number is the GCD.

Finally, I return that value.

---

_Explanation source: [original post](https://leetcode.com/problems/find-greatest-common-divisor-of-array/solutions/8404057/)_

```python
class Solution1979_FindGreatestCommonDivisorOfArray_Approach3:
    def gcd(self, a, b):
        while b:
            a, b = b, a % b

        return a

    def findGCD(self, nums: List[int]) -> int:

        minimum = min(nums)

        maximum = max(nums)

        return self.gcd(minimum, maximum)
```
