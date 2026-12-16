[← Back to Bit Manipulation & Math](../../README.md)

# 🧩 #2429 — Minimize XOR (Python)

## 📖 Problem Statement

Given two positive integers `num1` and `num2`, find the positive integer `x` such that:

  * `x` has the same number of set bits as `num2`, and
  * The value `x XOR num1` is **minimal**.



Note that `XOR` is the bitwise XOR operation.

Return _the integer_`x`. The test cases are generated such that `x` is **uniquely determined**.

The number of **set bits** of an integer is the number of `1`'s in its binary representation.

**Example 1:**
    
    
    **Input:** num1 = 3, num2 = 5
    **Output:** 3
    **Explanation:**
    The binary representations of num1 and num2 are 0011 and 0101, respectively.
    The integer **3** has the same number of set bits as num2, and the value 3 XOR 3 = 0 is minimal.
    

**Example 2:**
    
    
    **Input:** num1 = 1, num2 = 12
    **Output:** 3
    **Explanation:**
    The binary representations of num1 and num2 are 0001 and 1100, respectively.
    The integer **3** has the same number of set bits as num2, and the value 3 XOR 1 = 2 is minimal.
    

**Constraints:**

  * `1 <= num1, num2 <= 10^9`

---

## 🐍 Python Solutions

**Python tests:** [`Solution2429_MinimizeXor_Approach1_test.py`](../../../../../../test/python/math_bits/lc_2429_minimize_xor/Solution2429_MinimizeXor_Approach1_test.py) · [`Solution2429_MinimizeXor_Approach2_test.py`](../../../../../../test/python/math_bits/lc_2429_minimize_xor/Solution2429_MinimizeXor_Approach2_test.py) · [`Solution2429_MinimizeXor_Approach3_test.py`](../../../../../../test/python/math_bits/lc_2429_minimize_xor/Solution2429_MinimizeXor_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution2429_MinimizeXor_Approach1.py`](./Solution2429_MinimizeXor_Approach1.py)

```python
class Solution2429_MinimizeXor_Approach1:
    def minimizeXor(self, num1: int, num2: int) -> int:
        # Initialize result to num1. We will modify result.
        result = num1

        target_set_bits_count = bin(num2).count("1")
        set_bits_count = bin(result).count("1")

        # Start with the least significant bit (bit 0).
        current_bit = 0

        # Add bits to result if it has fewer set bits than the target.
        while set_bits_count < target_set_bits_count:
            # If the current bit in result is not set (0), set it to 1.
            if not self._is_set(result, current_bit):
                result = self._set_bit(result, current_bit)
                set_bits_count += 1
            # Move to the next bit.
            current_bit += 1

        # Remove bits from result if it has more set bits than the target.
        while set_bits_count > target_set_bits_count:
            # If the current bit in result is set (1), unset it (make it 0).
            if self._is_set(result, current_bit):
                result = self._unset_bit(result, current_bit)
                set_bits_count -= 1
            # Move to the next bit.
            current_bit += 1

        return result

    # Helper function to check if the given bit position in result is set (1).
    def _is_set(self, x: int, bit: int) -> bool:
        return (x & (1 << bit)) != 0

    # Helper function to set the given bit position in result to 1.
    def _set_bit(self, x: int, bit: int):
        return x | (1 << bit)

    # Helper function to unset the given bit position in x (set it to 0).
    def _unset_bit(self, x: int, bit: int):
        return x & ~(1 << bit)
```

### 🐍 Python 2: Official Editorial #2 — [`Solution2429_MinimizeXor_Approach2.py`](./Solution2429_MinimizeXor_Approach2.py)

```python
class Solution2429_MinimizeXor_Approach2:
    def minimizeXor(self, num1: int, num2: int) -> int:
        result = 0

        target_set_bits_count = bin(num2).count("1")
        set_bits_count = 0
        current_bit = 31  # Start from the most significant bit.

        # While result has fewer set bits than num2
        while set_bits_count < target_set_bits_count:
            # If the current bit of num1 is set or we must set all remaining bits in result
            if self._is_set(num1, current_bit) or (
                target_set_bits_count - set_bits_count > current_bit
            ):
                result = self._set_bit(result, current_bit)
                set_bits_count += 1
            current_bit -= 1  # Move to the next bit.

        return result

    # Helper function to check if the given bit position in x is set (1).
    def _is_set(self, x: int, bit: int) -> bool:
        return (x & (1 << bit)) != 0

    # Helper function to set the given bit position in x to 1.
    def _set_bit(self, x: int, bit: int):
        return x | (1 << bit)
```

### 🐍 Python 3: ✅🔥2 Optimal Solutions Explained! 🚀 Modular Clarity vs. Concise Efficiency | Beats 100% 🚀 — [`Solution2429_MinimizeXor_Approach3.py`](./Solution2429_MinimizeXor_Approach3.py)

#### 📝 Explanation

**Intuition**

The problem revolves around modifying the number `num1` such that it has the same number of set bits (1s) as `num2`, while minimizing the XOR result of `num1` and the modified number. The XOR operation becomes smaller when the binary representation of the numbers has a greater overlap. Thus, the task can be broken into:
1. Count the number of set bits in `num2`.
2. Adjust the number of set bits in `num1` to match `num2` by either adding or removing bits optimally.

**Approach 1: Compact Iterative Bitwise Manipulation**

This approach directly modifies `num1` to match the set bit count of `num2`. It:
1. Counts the set bits in both numbers.
2. Iterates through the 32-bit positions:
   - If `num1` has more set bits than `num2`, it removes bits starting from the least significant set bit.
   - If `num1` has fewer set bits than `num2`, it adds bits starting from the least significant unset bit.

**Complexity**

- **Time complexity**: $$O(32)$$ (constant time as we iterate over 32 bits).
- **Space complexity**: $$O(1)$$.

**Approach 2: Modularized Helper Functions**

This approach divides the task into distinct steps for better clarity:

- **CountSetBits**: Counts the number of set bits in a number.
- **AddSetBits**: Adds the required set bits by setting the least significant unset bits.
- **RemoveSetBits**: Removes extra set bits by unsetting the least significant set bits.

It adjusts `num1` based on whether it has fewer or more set bits compared to `num2`.

**Complexity**

- **Time complexity**: $$O(32)$$ (constant time for 32-bit integers).
- **Space complexity**: $$O(1)$$.

**Comparison**

- **Approach 1**: Concise and directly solves the problem, making it ideal for competitive programming.
- **Approach 2**: Modular and emphasizes clarity, making it suitable for understanding, debugging, and extending the solution.

Both approaches are optimal in terms of time and space complexity, differing mainly in readability and style. Which one do you prefer? Let me know in the comments!

---

_Explanation source: [original post](https://leetcode.com/problems/minimize-xor/solutions/6281706/)_

```python
class Solution2429_MinimizeXor_Approach3(object):
    def minimizeXor(self, num1, num2):
        a, b = bin(num1).count('1'), bin(num2).count('1')
        res = num1
        for i in range(32):
            if a > b and (1 << i) & num1 > 0:
                res ^= 1 << i
                a -= 1
            if a < b and (1 << i) & num1 == 0:
                res ^= 1 << i
                a += 1
        return res
```
