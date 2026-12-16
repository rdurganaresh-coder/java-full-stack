[← Back to Strings](../../README.md)

# 🧩 #1545 — Find Kth Bit in Nth Binary String (Python)

## 📖 Problem Statement

Given two positive integers `n` and `k`, the binary string `S_n` is formed as follows:

  * `S_1 = "0"`
  * `S_i = S_i - 1 + "1" + reverse(invert(S_i - 1))` for `i > 1`



Where `+` denotes the concatenation operation, `reverse(x)` returns the reversed string `x`, and `invert(x)` inverts all the bits in `x` (`0` changes to `1` and `1` changes to `0`).

For example, the first four strings in the above sequence are:

  * `S_1 = "0"`
  * `S_2 = "0**1** 1"`
  * `S_3 = "011**1** 001"`
  * `S_4 = "0111001**1** 0110001"`



Return _the_ `k^th` _bit_ _in_ `S_n`. It is guaranteed that `k` is valid for the given `n`.

**Example 1:**
    
    
    **Input:** n = 3, k = 1
    **Output:** "0"
    **Explanation:** S_3 is "**_0_** 111001".
    The 1^st bit is "0".
    

**Example 2:**
    
    
    **Input:** n = 4, k = 11
    **Output:** "1"
    **Explanation:** S_4 is "0111001101** _1_** 0001".
    The 11^th bit is "1".
    

**Constraints:**

  * `1 <= n <= 20`
  * `1 <= k <= 2^n - 1`

---

## 🐍 Python Solutions

**Python tests:** [`Solution1545_FindKthBitInNthBinaryString_Approach1_test.py`](../../../../../../test/python/strings/lc_1545_find_kth_bit_in_nth_binary_string/Solution1545_FindKthBitInNthBinaryString_Approach1_test.py) · [`Solution1545_FindKthBitInNthBinaryString_Approach2_test.py`](../../../../../../test/python/strings/lc_1545_find_kth_bit_in_nth_binary_string/Solution1545_FindKthBitInNthBinaryString_Approach2_test.py) · [`Solution1545_FindKthBitInNthBinaryString_Approach3_test.py`](../../../../../../test/python/strings/lc_1545_find_kth_bit_in_nth_binary_string/Solution1545_FindKthBitInNthBinaryString_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution1545_FindKthBitInNthBinaryString_Approach1.py`](./Solution1545_FindKthBitInNthBinaryString_Approach1.py)

```python
class Solution1545_FindKthBitInNthBinaryString_Approach1:
    def findKthBit(self, n: int, k: int) -> str:
        sequence = "0"

        # Generate sequence until we have enough elements or reach nth iteration
        for i in range(1, n):
            if k <= len(sequence):
                break
            sequence += "1"

            # Append the inverted and reversed part of the existing sequence
            inverted = "".join(
                "1" if bit == "0" else "0" for bit in sequence[:-1]
            )
            sequence += inverted[::-1]

        # Return the kth bit
        return sequence[k - 1]
```

### 🐍 Python 2: Official Editorial #2 — [`Solution1545_FindKthBitInNthBinaryString_Approach2.py`](./Solution1545_FindKthBitInNthBinaryString_Approach2.py)

```python
class Solution1545_FindKthBitInNthBinaryString_Approach2:
    def findKthBit(self, n: int, k: int) -> str:
        # Base case: for S1, return '0'
        if n == 1:
            return "0"

        # Calculate the length of Sn
        length = 1 << n  # Equivalent to 2^n

        # If k is in the first half of the string, recurse with n-1
        if k < length // 2:
            return self.findKthBit(n - 1, k)

        # If k is exactly in the middle, return '1'
        elif k == length // 2:
            return "1"

        # If k is in the second half of the string
        else:
            # Find the corresponding bit in the first half and invert it
            corresponding_bit = self.findKthBit(n - 1, length - k)
            return "1" if corresponding_bit == "0" else "0"
```

### 🐍 Python 3: Official Editorial #3 — [`Solution1545_FindKthBitInNthBinaryString_Approach3.py`](./Solution1545_FindKthBitInNthBinaryString_Approach3.py)

```python
class Solution1545_FindKthBitInNthBinaryString_Approach3:
    def findKthBit(self, n: int, k: int) -> str:
        invert_count = 0
        length = (1 << n) - 1  # Length of Sn is 2^n - 1

        while k > 1:
            # If k is in the middle, return based on inversion count
            if k == length // 2 + 1:
                return "1" if invert_count % 2 == 0 else "0"

            # If k is in the second half, invert and mirror
            if k > length // 2:
                k = length + 1 - k  # Mirror position
                invert_count += 1  # Increment inversion count

            length //= 2  # Reduce length for next iteration

        # For the first position, return based on inversion count
        return "0" if invert_count % 2 == 0 else "1"
```
