[← Back to Bit Manipulation & Math](../../README.md)

# 🧩 #2864 — Maximum Odd Binary Number (Python)

## 📖 Problem Statement

You are given a **binary** string `s` that contains at least one `'1'`.

You have to **rearrange** the bits in such a way that the resulting binary number is the **maximum odd binary number** that can be created from this combination.

Return _a string representing the maximum odd binary number that can be created from the given combination._

**Note** that the resulting string **can** have leading zeros.

**Example 1:**
    
    
    **Input:** s = "010"
    **Output:** "001"
    **Explanation:** Because there is just one '1', it must be in the last position. So the answer is "001".
    

**Example 2:**
    
    
    **Input:** s = "0101"
    **Output:** "1001"
    **Explanation:** One of the '1's must be in the last position. The maximum number that can be made with the remaining digits is "100". So the answer is "1001".
    

**Constraints:**

  * `1 <= s.length <= 100`
  * `s` consists only of `'0'` and `'1'`.
  * `s` contains at least one `'1'`.

---

## 🐍 Python Solutions

**Python tests:** [`Solution2864_MaximumOddBinaryNumber_Approach1_test.py`](../../../../../../test/python/math_bits/lc_2864_maximum_odd_binary_number/Solution2864_MaximumOddBinaryNumber_Approach1_test.py) · [`Solution2864_MaximumOddBinaryNumber_Approach2_test.py`](../../../../../../test/python/math_bits/lc_2864_maximum_odd_binary_number/Solution2864_MaximumOddBinaryNumber_Approach2_test.py) · [`Solution2864_MaximumOddBinaryNumber_Approach3_test.py`](../../../../../../test/python/math_bits/lc_2864_maximum_odd_binary_number/Solution2864_MaximumOddBinaryNumber_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution2864_MaximumOddBinaryNumber_Approach1.py`](./Solution2864_MaximumOddBinaryNumber_Approach1.py)

```python
class Solution2864_MaximumOddBinaryNumber_Approach1:
    def maximumOddBinaryNumber(self, s: str) -> str:

        arr = sorted(s)

        # Reverse order for the first N - 1 elements of the array
        # Because we want to keep a 1 at the last index
        # The last element of the array is index N - 1, the second the last is at N - 2
        secondLast = len(arr) - 2
        for i in range(len(arr) // 2):
            arr[i], arr[secondLast - i] = arr[secondLast - i], arr[i]

        # Return result
        return "".join(arr)
```

### 🐍 Python 2: Official Editorial #2 — [`Solution2864_MaximumOddBinaryNumber_Approach2.py`](./Solution2864_MaximumOddBinaryNumber_Approach2.py)

```python
class Solution2864_MaximumOddBinaryNumber_Approach2:
    def maximumOddBinaryNumber(self, s: str) -> str:
        # Get n and ones_cnt
        n = len(s)
        ones_cnt = s.count('1')

        # Construct the resulting string
        return '1' * (ones_cnt - 1) + '0' * (n - ones_cnt) + '1'
```

### 🐍 Python 3: Official Editorial #3 — [`Solution2864_MaximumOddBinaryNumber_Approach3.py`](./Solution2864_MaximumOddBinaryNumber_Approach3.py)

```python
class Solution2864_MaximumOddBinaryNumber_Approach3:
    def maximumOddBinaryNumber(self, s: str) -> str:
        # Get n and char array
        N = len(s)
        arr = [char for char in s]

        left = 0
        right = N - 1
        while left <= right:

            # Increment left if equals 1
            if arr[left] == '1':
                left += 1
            # Decrement right if equals 0
            if arr[right] == '0':
                right -= 1
            # Swap if neither pointer can be iterated
            if left <= right and arr[left] == '0' and arr[right] == '1':
                arr[left] = '1'
                arr[right] = '0'

        # Swap rightmost 1 bit to the end
        arr[left - 1] = '0'
        arr[N - 1] = '1'

        return "".join(arr)
```
