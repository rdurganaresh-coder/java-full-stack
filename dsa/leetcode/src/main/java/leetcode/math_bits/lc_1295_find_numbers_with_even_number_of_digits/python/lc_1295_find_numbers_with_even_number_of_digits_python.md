[← Back to Bit Manipulation & Math](../../README.md)

# 🧩 #1295 — Find Numbers with Even Number of Digits (Python)

## 📖 Problem Statement

Given an array `nums` of integers, return how many of them contain an **even number** of digits.

**Example 1:**
    
    
    **Input:** nums = [12,345,2,6,7896]
    **Output:** 2
    **Explanation:** 12 contains 2 digits (even number of digits). 
    345 contains 3 digits (odd number of digits). 
    2 contains 1 digit (odd number of digits). 
    6 contains 1 digit (odd number of digits). 
    7896 contains 4 digits (even number of digits). 
    Therefore only 12 and 7896 contain an even number of digits.
    

**Example 2:**
    
    
    **Input:** nums = [555,901,482,1771]
    **Output:** 1 
    **Explanation:**
    Only 1771 contains an even number of digits.
    

**Constraints:**

  * `1 <= nums.length <= 500`
  * `1 <= nums[i] <= 10^5`

---

## 🐍 Python Solutions

**Python tests:** [`Solution1295_FindNumbersWithEvenNumberOfDigits_Approach1_test.py`](../../../../../../test/python/math_bits/lc_1295_find_numbers_with_even_number_of_digits/Solution1295_FindNumbersWithEvenNumberOfDigits_Approach1_test.py) · [`Solution1295_FindNumbersWithEvenNumberOfDigits_Approach2_test.py`](../../../../../../test/python/math_bits/lc_1295_find_numbers_with_even_number_of_digits/Solution1295_FindNumbersWithEvenNumberOfDigits_Approach2_test.py) · [`Solution1295_FindNumbersWithEvenNumberOfDigits_Approach3_test.py`](../../../../../../test/python/math_bits/lc_1295_find_numbers_with_even_number_of_digits/Solution1295_FindNumbersWithEvenNumberOfDigits_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution1295_FindNumbersWithEvenNumberOfDigits_Approach1.py`](./Solution1295_FindNumbersWithEvenNumberOfDigits_Approach1.py)

```python
class Solution1295_FindNumbersWithEvenNumberOfDigits_Approach1:
    # Helper function to check if the number of digits is even
    def hasEvenDigits(self, num: int) -> bool:
        digit_count = 0
        while num:
            digit_count += 1
            num //= 10
        return digit_count & 1 == 0

    def findNumbers(self, nums: List[int]) -> int:
        # Counter to count the number of even digit integers
        even_digit_count = 0

        for num in nums:
            if self.hasEvenDigits(num):
                even_digit_count += 1

        return even_digit_count
```

### 🐍 Python 2: Official Editorial #2 — [`Solution1295_FindNumbersWithEvenNumberOfDigits_Approach2.py`](./Solution1295_FindNumbersWithEvenNumberOfDigits_Approach2.py)

```python
class Solution1295_FindNumbersWithEvenNumberOfDigits_Approach2:
    def findNumbers(self, nums: List[int]) -> int:
        # Counter to count the number of even digit integers
        even_digit_count = 0

        for num in nums:
            # Convert num to string and find its length
            length = len(str(num))
            if length % 2 == 0:
                even_digit_count += 1

        return even_digit_count
```

### 🐍 Python 3: Official Editorial #3 — [`Solution1295_FindNumbersWithEvenNumberOfDigits_Approach3.py`](./Solution1295_FindNumbersWithEvenNumberOfDigits_Approach3.py)

```python
class Solution1295_FindNumbersWithEvenNumberOfDigits_Approach3:
    def findNumbers(self, nums: List[int]) -> int:
        # Counter to count the number of even digit integers
        even_digit_count = 0

        for num in nums:
            # Compute the number of digits in num
            digit_count = int(math.floor(math.log10(num))) + 1
            if digit_count % 2 == 0:
                even_digit_count += 1

        return even_digit_count
```
