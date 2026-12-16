[← Back to Arrays, Hashing & Greedy](../../README.md)

# 🧩 #2553 — Separate the Digits in an Array (Python)

## 📖 Problem Statement

Given an array of positive integers `nums`, return _an array_`answer` _that consists of the digits of each integer in_`nums` _after separating them in**the same order** they appear in _`nums`.

To separate the digits of an integer is to get all the digits it has in the same order.

  * For example, for the integer `10921`, the separation of its digits is `[1,0,9,2,1]`.



**Example 1:**
    
    
    **Input:** nums = [13,25,83,77]
    **Output:** [1,3,2,5,8,3,7,7]
    **Explanation:** 
    - The separation of 13 is [1,3].
    - The separation of 25 is [2,5].
    - The separation of 83 is [8,3].
    - The separation of 77 is [7,7].
    answer = [1,3,2,5,8,3,7,7]. Note that answer contains the separations in the same order.
    

**Example 2:**
    
    
    **Input:** nums = [7,1,3,9]
    **Output:** [7,1,3,9]
    **Explanation:** The separation of each integer in nums is itself.
    answer = [7,1,3,9].
    

**Constraints:**

  * `1 <= nums.length <= 1000`
  * `1 <= nums[i] <= 10^5`

---

## 🐍 Python Solutions

**Python tests:** [`Solution2553_SeparateTheDigitsInAnArray_Approach1_test.py`](../../../../../../test/python/arrays/lc_2553_separate_the_digits_in_an_array/Solution2553_SeparateTheDigitsInAnArray_Approach1_test.py) · [`Solution2553_SeparateTheDigitsInAnArray_Approach2_test.py`](../../../../../../test/python/arrays/lc_2553_separate_the_digits_in_an_array/Solution2553_SeparateTheDigitsInAnArray_Approach2_test.py) · [`Solution2553_SeparateTheDigitsInAnArray_Approach3_test.py`](../../../../../../test/python/arrays/lc_2553_separate_the_digits_in_an_array/Solution2553_SeparateTheDigitsInAnArray_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution2553_SeparateTheDigitsInAnArray_Approach1.py`](./Solution2553_SeparateTheDigitsInAnArray_Approach1.py)

```python
class Solution2553_SeparateTheDigitsInAnArray_Approach1:
    def separateDigits(self, nums: List[int]) -> List[int]:
        res = []
        for x in nums:
            tmp = []
            while x > 0:
                tmp.append(x % 10)
                x //= 10
            res.extend(tmp[::-1])
        return res
```

### 🐍 Python 2: Official Editorial #2 — [`Solution2553_SeparateTheDigitsInAnArray_Approach2.py`](./Solution2553_SeparateTheDigitsInAnArray_Approach2.py)

```python
class Solution2553_SeparateTheDigitsInAnArray_Approach2:
    def separateDigits(self, nums: List[int]) -> List[int]:
        res = []
        for i in range(len(nums) - 1, -1, -1):
            x = nums[i]
            while x > 0:
                res.append(x % 10)
                x //= 10
        res.reverse()
        return res
```

### 🐍 Python 3: 0ms | Beats 100.00% 👏 || Easy Approach and Step-by-Step Breakdown 💯🔥 — [`Solution2553_SeparateTheDigitsInAnArray_Approach3.py`](./Solution2553_SeparateTheDigitsInAnArray_Approach3.py)

#### 📝 Explanation

---

**Approach**

I created an empty result array.

Then I looped through every number in `nums`.

For each number:

1. I converted the number into a string.
2. I looped through every character of that string.
3. I converted the character back into an integer digit.
4. I added that digit into the result array.

At the end, I returned the final array containing all separated digits.

---

_Explanation source: [original post](https://leetcode.com/problems/separate-the-digits-in-an-array/solutions/8186207/)_

```python
class Solution2553_SeparateTheDigitsInAnArray_Approach3:
    def separateDigits(self, nums: List[int]) -> List[int]:

        result = []

        for num in nums:

            s = str(num)

            for ch in s:

                result.append(int(ch))

        return result
```
