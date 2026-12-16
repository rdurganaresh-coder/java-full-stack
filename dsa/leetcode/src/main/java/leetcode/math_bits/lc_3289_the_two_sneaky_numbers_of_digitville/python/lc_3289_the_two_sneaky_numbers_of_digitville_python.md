[← Back to Bit Manipulation & Math](../../README.md)

# 🧩 #3289 — The Two Sneaky Numbers of Digitville (Python)

## 📖 Problem Statement

In the town of Digitville, there was a list of numbers called `nums` containing integers from `0` to `n - 1`. Each number was supposed to appear **exactly once** in the list, however, **two** mischievous numbers sneaked in an _additional time_ , making the list longer than usual.

As the town detective, your task is to find these two sneaky numbers. Return an array of size **two** containing the two numbers (in _any order_), so peace can return to Digitville.

**Example 1:**

**Input:** nums = [0,1,1,0]

**Output:** [0,1]

**Explanation:**

The numbers 0 and 1 each appear twice in the array.

**Example 2:**

**Input:** nums = [0,3,2,1,3,2]

**Output:** [2,3]

**Explanation:**

The numbers 2 and 3 each appear twice in the array.

**Example 3:**

**Input:** nums = [7,1,5,4,3,4,6,0,9,5,8,2]

**Output:** [4,5]

**Explanation:**

The numbers 4 and 5 each appear twice in the array.

**Constraints:**

  * `2 <= n <= 100`
  * `nums.length == n + 2`
  * `0 <= nums[i] < n`
  * The input is generated such that `nums` contains **exactly** two repeated elements.

---

## 🐍 Python Solutions

**Python tests:** [`Solution3289_TheTwoSneakyNumbersOfDigitville_Approach1_test.py`](../../../../../../test/python/math_bits/lc_3289_the_two_sneaky_numbers_of_digitville/Solution3289_TheTwoSneakyNumbersOfDigitville_Approach1_test.py) · [`Solution3289_TheTwoSneakyNumbersOfDigitville_Approach2_test.py`](../../../../../../test/python/math_bits/lc_3289_the_two_sneaky_numbers_of_digitville/Solution3289_TheTwoSneakyNumbersOfDigitville_Approach2_test.py) · [`Solution3289_TheTwoSneakyNumbersOfDigitville_Approach3_test.py`](../../../../../../test/python/math_bits/lc_3289_the_two_sneaky_numbers_of_digitville/Solution3289_TheTwoSneakyNumbersOfDigitville_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution3289_TheTwoSneakyNumbersOfDigitville_Approach1.py`](./Solution3289_TheTwoSneakyNumbersOfDigitville_Approach1.py)

```python
class Solution3289_TheTwoSneakyNumbersOfDigitville_Approach1:
    def getSneakyNumbers(self, nums: List[int]) -> List[int]:
        res = []
        count = {}
        for x in nums:
            count[x] = count.get(x, 0) + 1
            if count[x] == 2:
                res.append(x)
        return res
```

### 🐍 Python 2: Official Editorial #2 — [`Solution3289_TheTwoSneakyNumbersOfDigitville_Approach2.py`](./Solution3289_TheTwoSneakyNumbersOfDigitville_Approach2.py)

```python
class Solution3289_TheTwoSneakyNumbersOfDigitville_Approach2:
    def getSneakyNumbers(self, nums: List[int]) -> List[int]:
        n = len(nums) - 2
        y = 0
        for x in nums:
            y ^= x
        for i in range(n):
            y ^= i
        lowBit = y & -y
        x1 = x2 = 0
        for x in nums:
            if x & lowBit:
                x1 ^= x
            else:
                x2 ^= x
        for i in range(n):
            if i & lowBit:
                x1 ^= i
            else:
                x2 ^= i
        return [x1, x2]
```

### 🐍 Python 3: Official Editorial #3 — [`Solution3289_TheTwoSneakyNumbersOfDigitville_Approach3.py`](./Solution3289_TheTwoSneakyNumbersOfDigitville_Approach3.py)

```python
class Solution3289_TheTwoSneakyNumbersOfDigitville_Approach3:
    def getSneakyNumbers(self, nums: List[int]) -> List[int]:
        n = len(nums) - 2
        sum_ = sum(nums)
        squared_sum = sum(x * x for x in nums)
        sum2 = sum_ - n * (n - 1) // 2
        squared_sum2 = squared_sum - n * (n - 1) * (2 * n - 1) // 6
        x1 = (sum2 - math.sqrt(2 * squared_sum2 - sum2 * sum2)) / 2
        x2 = (sum2 + math.sqrt(2 * squared_sum2 - sum2 * sum2)) / 2
        return [int(x1), int(x2)]
```
