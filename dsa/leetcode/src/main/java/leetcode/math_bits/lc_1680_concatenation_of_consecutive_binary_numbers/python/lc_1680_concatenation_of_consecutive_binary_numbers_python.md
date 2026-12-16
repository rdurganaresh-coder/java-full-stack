[← Back to Bit Manipulation & Math](../../README.md)

# 🧩 #1680 — Concatenation of Consecutive Binary Numbers (Python)

## 📖 Problem Statement

Given an integer `n`, return _the**decimal value** of the binary string formed by concatenating the binary representations of _`1` _to_`n` _in order,**modulo**_`10^9 + 7`.

**Example 1:**
    
    
    **Input:** n = 1
    **Output:** 1
    **Explanation:** "1" in binary corresponds to the decimal value 1. 
    

**Example 2:**
    
    
    **Input:** n = 3
    **Output:** 27
    **Explanation:** In binary, 1, 2, and 3 corresponds to "1", "10", and "11".
    After concatenating them, we have "11011", which corresponds to the decimal value 27.
    

**Example 3:**
    
    
    **Input:** n = 12
    **Output:** 505379714
    **Explanation** : The concatenation results in "1101110010111011110001001101010111100".
    The decimal value of that is 118505380540.
    After modulo 10^9 + 7, the result is 505379714.
    

**Constraints:**

  * `1 <= n <= 10^5`

---

## 🐍 Python Solutions

**Python tests:** [`Solution1680_ConcatenationOfConsecutiveBinaryNumbers_Approach1_test.py`](../../../../../../test/python/math_bits/lc_1680_concatenation_of_consecutive_binary_numbers/Solution1680_ConcatenationOfConsecutiveBinaryNumbers_Approach1_test.py) · [`Solution1680_ConcatenationOfConsecutiveBinaryNumbers_Approach2_test.py`](../../../../../../test/python/math_bits/lc_1680_concatenation_of_consecutive_binary_numbers/Solution1680_ConcatenationOfConsecutiveBinaryNumbers_Approach2_test.py) · [`Solution1680_ConcatenationOfConsecutiveBinaryNumbers_Approach3_test.py`](../../../../../../test/python/math_bits/lc_1680_concatenation_of_consecutive_binary_numbers/Solution1680_ConcatenationOfConsecutiveBinaryNumbers_Approach3_test.py)

### 🐍 Python 1: Concatenation of Consecutive Binary Numbers | 🚀🚀Beats 100% 🚀🚀 — [`Solution1680_ConcatenationOfConsecutiveBinaryNumbers_Approach1.py`](./Solution1680_ConcatenationOfConsecutiveBinaryNumbers_Approach1.py)

#### 📝 Explanation

**Approach**

Instead of concatenating binary strings and converting to decimal, we can build the result directly using bit operations. The key is to append each number by shifting the current result left and using OR to add the new number.

**Core Insight**:

Concatenating binary representations is equivalent to:
1. Shifting the current result left by the bit length of the new number
2. Adding the new number using OR operation

For example, to append "11" (3) to "110" (6):
- Shift 6 left by 2 bits: $110 << 2 = 11000$
- OR with 3: $11000 | 11 = 11011$

---

**Bit Length Tracking**:

Rather than computing bit length for each number, we observe that bit length increases at powers of 2:
- Numbers 1 have 1 bit
- Numbers 2-3 have 2 bits
- Numbers 4-7 have 3 bits
- Numbers 8-15 have 4 bits

The check $(i \mathbin{\&} (i-1)) = 0$ detects powers of 2, signaling when to increment the bit counter.

---

**ǝpoɔ ssɐdʎq**

**Complexity Analysis**

**Time Complexity**: $O(1)$

**Space Complexity**: $O(1)$

<details>

<summary> ǝɹǝɥ ǝpoɔ lɐnʇɔɐ </summary>

</details>

_Explanation source: [original post](https://leetcode.com/problems/concatenation-of-consecutive-binary-numbers/solutions/7613915/)_

```python
class Solution1680_ConcatenationOfConsecutiveBinaryNumbers_Approach1:
    def concatenatedBinary(self, n: int) -> int:
        MOD = 10**9 + 7

        result = 0
        bit_length = 0

        for i in range(1, n + 1):

            # If i is a power of 2, increase bit length
            if (i & (i - 1)) == 0:
                bit_length += 1

            # Shift result and append i
            result = ((result << bit_length) | i) % MOD

        return result
```

### 🐍 Python 2: Efficient Binary Concatenation Using Bit Manipulation and Power-of-Two Bit Tracking — [`Solution1680_ConcatenationOfConsecutiveBinaryNumbers_Approach2.py`](./Solution1680_ConcatenationOfConsecutiveBinaryNumbers_Approach2.py)

#### 📝 Explanation

**Intuition**

Instead of actually building the binary string (which would be too large), we simulate concatenation using bit manipulation. When appending a number i to the current result, we left shift the result by the number of bits in i and then add i.

**Approach**

1. Maintain a variable `bits` representing the number of bits in the current number i.
2. The number of bits increases only when i is a power of 2.
3. Detect power of 2 using `(i & (i-1)) == 0`.
4. For each i from 1 to n:

   * If i is a power of 2, increment bits.
   * Left shift the result by bits and OR with i.
   * Take modulo to avoid overflow.

Small explanation for `(i & (i-1)) == 0`:
A power of 2 has only one set bit in binary. Subtracting 1 flips that bit and all bits to its right. Performing AND between i and i-1 results in 0 only for powers of 2.

**Complexity**

* Time complexity: O(n)
* Space complexity: O(1)

_Explanation source: [original post](https://leetcode.com/problems/concatenation-of-consecutive-binary-numbers/solutions/7613775/)_

```python
class Solution1680_ConcatenationOfConsecutiveBinaryNumbers_Approach2:
    def concatenatedBinary(self, n: int) -> int:
        MOD = 10**9 + 7
        res = 0
        bits = 0

        for i in range(1, n+1):
            if (i & (i-1)) == 0:
                bits += 1
            res = ((res << bits) | i) % MOD

        return res
```

### 🐍 Python 3: Left Shift x with bitwidth bits->dp||beats 100% — [`Solution1680_ConcatenationOfConsecutiveBinaryNumbers_Approach3.py`](./Solution1680_ConcatenationOfConsecutiveBinaryNumbers_Approach3.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
Use bitwise left shifts.

Optimize the code by adding DP mechanism to avoid of redudancy of computation

It's worthy of doing a real DP solution; for that I've deduced the recurrence:
$$
f(n)=2^{\lfloor 1+\log_2(n) \rfloor}f(n-1)+n \text{ where }f(0)=0.
$$
**Approach**

<!-- Describe your approach to solving the problem. -->
1. let `int mod=1e9+7`
2. let `uint64_t ans=0`
3. Proceed a loop:

4. return ans
5. DP solution is just adding a DP array to store the previous computation. `End` is the global variable to record how many x's are computed.
6. Add C code
7. Add a Python code
**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
$O(n)$
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
$O(1)$
**Code|C++ 21ms**

**DP|C, C++ 0ms**

_Explanation source: [original post](https://leetcode.com/problems/concatenation-of-consecutive-binary-numbers/solutions/7613841/)_

```python
class Solution1680_ConcatenationOfConsecutiveBinaryNumbers_Approach3:
    def concatenatedBinary(self, n: int) -> int:
        MOD=10**9+7
        ans=0
        for x in range(1, n+1):
            bw=x.bit_length()
            ans=(ans<<bw)+x
            if ans>=MOD: ans%=MOD
        return ans
```
