[← Back to Bit Manipulation & Math](../../README.md)

# 🧩 #1780 — Check if Number is a Sum of Powers of Three (Python)

## 📖 Problem Statement

Given an integer `n`, return `true` _if it is possible to represent_`n` _as the sum of distinct powers of three._ Otherwise, return `false`.

An integer `y` is a power of three if there exists an integer `x` such that `y == 3^x`.

**Example 1:**
    
    
    **Input:** n = 12
    **Output:** true
    **Explanation:** 12 = 3^1 + 3^2
    

**Example 2:**
    
    
    **Input:** n = 91
    **Output:** true
    **Explanation:** 91 = 3^0 + 3^2 + 3^4
    

**Example 3:**
    
    
    **Input:** n = 21
    **Output:** false
    

**Constraints:**

  * `1 <= n <= 10^7`

---

## 🐍 Python Solutions

**Python tests:** [`Solution1780_CheckIfNumberIsASumOfPowersOfThree_Approach1_test.py`](../../../../../../test/python/math_bits/lc_1780_check_if_number_is_a_sum_of_powers_of_three/Solution1780_CheckIfNumberIsASumOfPowersOfThree_Approach1_test.py) · [`Solution1780_CheckIfNumberIsASumOfPowersOfThree_Approach2_test.py`](../../../../../../test/python/math_bits/lc_1780_check_if_number_is_a_sum_of_powers_of_three/Solution1780_CheckIfNumberIsASumOfPowersOfThree_Approach2_test.py) · [`Solution1780_CheckIfNumberIsASumOfPowersOfThree_Approach3_test.py`](../../../../../../test/python/math_bits/lc_1780_check_if_number_is_a_sum_of_powers_of_three/Solution1780_CheckIfNumberIsASumOfPowersOfThree_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution1780_CheckIfNumberIsASumOfPowersOfThree_Approach1.py`](./Solution1780_CheckIfNumberIsASumOfPowersOfThree_Approach1.py)

```python
class Solution1780_CheckIfNumberIsASumOfPowersOfThree_Approach1:
    def checkPowersOfThree(self, n: int) -> bool:
        return self._check_powers_of_three_helper(0, n)

    def _check_powers_of_three_helper(self, power: int, n: int) -> bool:
        # Base case: if n becomes 0, we have successfully formed the sum
        if n == 0:
            return True

        # If the current power of 3 exceeds n, we can't use it, so return false
        if 3**power > n:
            return False

        # Option 1: Include the current power of 3 and subtract it from n
        add_power = self._check_powers_of_three_helper(power + 1, n - 3**power)

        # Option 2: Skip the current power of 3 and try with the next power
        skip_power = self._check_powers_of_three_helper(power + 1, n)

        # Return true if either option leads to a valid solution
        return add_power or skip_power
```

### 🐍 Python 2: Official Editorial #2 — [`Solution1780_CheckIfNumberIsASumOfPowersOfThree_Approach2.py`](./Solution1780_CheckIfNumberIsASumOfPowersOfThree_Approach2.py)

```python
class Solution1780_CheckIfNumberIsASumOfPowersOfThree_Approach2:
    def checkPowersOfThree(self, n: int) -> bool:
        power = 0

        # Find the largest power that is smaller or equal to n
        while 3**power <= n:
            power += 1

        while n > 0:
            # Subtract current power from n
            if n >= 3**power:
                n -= 3**power
            # We cannot use the same power twice
            if n >= 3**power:
                return False
            # Move to the next lower power
            power -= 1

        # n has reached 0
        return True
```

### 🐍 Python 3: Official Editorial #3 — [`Solution1780_CheckIfNumberIsASumOfPowersOfThree_Approach3.py`](./Solution1780_CheckIfNumberIsASumOfPowersOfThree_Approach3.py)

```python
class Solution1780_CheckIfNumberIsASumOfPowersOfThree_Approach3:
    def checkPowersOfThree(self, n: int) -> bool:
        while n > 0:
            # Check if this power should be used twice
            if n % 3 == 2:
                return False
            # Divide n by 3 to move to the next greater power
            n //= 3
        # The ternary representation of n consists only of 0s and 1s
        return True
```
