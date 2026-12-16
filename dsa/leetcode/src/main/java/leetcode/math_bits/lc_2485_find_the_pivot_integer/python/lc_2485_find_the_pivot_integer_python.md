[← Back to Bit Manipulation & Math](../../README.md)

# 🧩 #2485 — Find the Pivot Integer (Python)

## 📖 Problem Statement

Given a positive integer `n`, find the **pivot integer** `x` such that:

  * The sum of all elements between `1` and `x` inclusively equals the sum of all elements between `x` and `n` inclusively.



Return _the pivot integer_`x`. If no such integer exists, return `-1`. It is guaranteed that there will be at most one pivot index for the given input.

**Example 1:**
    
    
    **Input:** n = 8
    **Output:** 6
    **Explanation:** 6 is the pivot integer since: 1 + 2 + 3 + 4 + 5 + 6 = 6 + 7 + 8 = 21.
    

**Example 2:**
    
    
    **Input:** n = 1
    **Output:** 1
    **Explanation:** 1 is the pivot integer since: 1 = 1.
    

**Example 3:**
    
    
    **Input:** n = 4
    **Output:** -1
    **Explanation:** It can be proved that no such integer exist.
    

**Constraints:**

  * `1 <= n <= 1000`

---

## 🐍 Python Solutions

**Python tests:** [`Solution2485_FindThePivotInteger_Approach1_test.py`](../../../../../../test/python/math_bits/lc_2485_find_the_pivot_integer/Solution2485_FindThePivotInteger_Approach1_test.py) · [`Solution2485_FindThePivotInteger_Approach2_test.py`](../../../../../../test/python/math_bits/lc_2485_find_the_pivot_integer/Solution2485_FindThePivotInteger_Approach2_test.py) · [`Solution2485_FindThePivotInteger_Approach3_test.py`](../../../../../../test/python/math_bits/lc_2485_find_the_pivot_integer/Solution2485_FindThePivotInteger_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution2485_FindThePivotInteger_Approach1.py`](./Solution2485_FindThePivotInteger_Approach1.py)

```python
class Solution2485_FindThePivotInteger_Approach1:
    def pivotInteger(self, n: int) -> int:
        # Iterate through possible pivot values
        for i in range(1, n + 1):
            # Calculate the sum of elements on the left side of the pivot
            sum_left = sum(range(1, i + 1)) 
            # Calculate the sum of elements on the right side of the pivot
            sum_right = sum(range(i, n + 1)) 

            # Check if the sums on both sides are equal
            if sum_left == sum_right:
                return i  # Return the pivot value if found

        return -1  # Return -1 if no pivot is found
```

### 🐍 Python 2: Official Editorial #2 — [`Solution2485_FindThePivotInteger_Approach2.py`](./Solution2485_FindThePivotInteger_Approach2.py)

```python
class Solution2485_FindThePivotInteger_Approach2:
    def pivotInteger(self, n: int) -> int:
        left_value = 1
        right_value = n
        sum_left = left_value
        sum_right = right_value

        if n == 1:
            return n

        # Iterate until the pointers meet
        while left_value < right_value:
            # Adjust sums and pointers based on comparison
            if sum_left < sum_right:
                sum_left += left_value + 1
                left_value += 1
            else:
                sum_right += right_value - 1
                right_value -= 1

            # Check for pivot condition
            if sum_left == sum_right and left_value + 1 == right_value - 1:
                return left_value + 1

        return -1  # Return -1 if no pivot is found
```

### 🐍 Python 3: Official Editorial #3 — [`Solution2485_FindThePivotInteger_Approach3.py`](./Solution2485_FindThePivotInteger_Approach3.py)

```python
class Solution2485_FindThePivotInteger_Approach3:
    def pivotInteger(self, n: int) -> int:
        # Initialize left and right pointers for binary search
        left, right = 1, n

        # Calculate the total sum of the sequence
        total_sum = n * (n + 1) // 2

        # Binary search for the pivot point
        while left < right:
            # Calculate the mid-point
            mid = (left + right) // 2

            # Check if the difference between the square of mid and the total sum is negative
            if mid * mid - total_sum < 0:
                left = mid + 1  # Adjust the left bound if the sum is smaller
            else:
                right = mid  # Adjust the right bound if the sum is equal or greater

        # Check if the square of the left pointer minus the total sum is zero
        if left * left - total_sum == 0:
            return left
        else:
            return -1
```
