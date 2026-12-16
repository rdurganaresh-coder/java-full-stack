[← Back to Bit Manipulation & Math](../../README.md)

# 🧩 #190 — Reverse Bits (Python)

## 📖 Problem Statement

Reverse bits of a given 32 bits signed integer.

**Example 1:**

**Input:** n = 43261596

**Output:** 964176192

**Explanation:**

Integer | Binary  
---|---  
43261596 | 00000010100101000001111010011100  
964176192 | 00111001011110000010100101000000  
  
**Example 2:**

**Input:** n = 2147483644

**Output:** 1073741822

**Explanation:**

Integer | Binary  
---|---  
2147483644 | 01111111111111111111111111111100  
1073741822 | 00111111111111111111111111111110  
  
**Constraints:**

  * `0 <= n <= 2^31 - 2`
  * `n` is even.



**Follow up:** If this function is called many times, how would you optimize it?

---

## 🐍 Python Solutions

**Python tests:** [`Solution0190_ReverseBits_Approach1_test.py`](../../../../../../test/python/math_bits/lc_0190_reverse_bits/Solution0190_ReverseBits_Approach1_test.py) · [`Solution0190_ReverseBits_Approach2_test.py`](../../../../../../test/python/math_bits/lc_0190_reverse_bits/Solution0190_ReverseBits_Approach2_test.py) · [`Solution0190_ReverseBits_Approach3_test.py`](../../../../../../test/python/math_bits/lc_0190_reverse_bits/Solution0190_ReverseBits_Approach3_test.py)

### 🐍 Python 1: Reverse like a normal integer | Beats 100% — [`Solution0190_ReverseBits_Approach1.py`](./Solution0190_ReverseBits_Approach1.py)

#### 📝 Explanation

**Make sure to read the analogy for better understanding !!**

**The Analogy: Reversing a Base-10 Number**

Imagine you have the number 1234 and you want to reverse it to 4321. You would follow these steps:
1. **Pop** (n/10) the last digit: 4 (1234 becomes 123).
2. **Push** (res + n%10) it onto your result: (Result was 0, now it's 4).
3. To add the next digit (3), you first **shift your result** (res*10) (4 becomes 40) and then **add** the 3 to get 43.

**The Binary Simulation**

The bit reversal works exactly the same way, but instead of using base-10 (digits 0-9), it uses **base-2** (bits 0-1).

1. **Extract the Bit** (`n & 1`):
This is like taking the "last digit." In binary,` & 1` tells you if the number ends in a 0 or a 1.
2. **Shift the Result** (`res << 1`):
In base-10, you multiply by 10 to move digits over. In binary, you shift left by 1 to move bits over. This makes the "ones" place empty so you can drop a new bit into it.
3. **Combine** (`res | bit`):
You put the bit you just extracted into that empty space you just created in the result.
4. **Discard the Used Bit** (`n >>= 1`):
You shift the original number to the right, effectively throwing away the "last digit" so you can look at the next one in the next loop.

**Simulation**

**Approach**

<!-- Describe your approach to solving the problem. -->
1. Initialize a variable `res` to `0`.
2. Run a loop 32 times (since it's a 32-bit integer).
3. In each iteration:
    * Left-shift `res` by `1` (`res <<= 1`).
    * Extract the last bit of `n` using the bitwise `AND` operator (`n & 1`) and add it to `res`.
    * Right-shift `n` by `1` (`n >>= 1`).
4. After the loop, `res` will contain the reversed bits.

**Note on Signed Integers**: In C++, bitwise operations on signed integers (especially right shifts) can behave differently depending on the compiler (arithmetic vs. logical shift). For competitive programming, it is safer to treat the input as an `unsigned int` during the reversal process to ensure bits are shifted in as 0s.

**Complexity**

- Time Complexity: $O(1)$.
    - While we use a loop, it always runs exactly 32 times regardless of the input value.
- Space Complexity: $O(1)$.
    - We only use a single variable res to store the result.

---

_Explanation source: [original post](https://leetcode.com/problems/reverse-bits/solutions/7582593/)_

```python
class Solution0190_ReverseBits_Approach1:
    def reverseBits(self, n: int) -> int:
        res = 0
        for i in range(32):
            res = (res << 1) | (n & 1)
            n >>= 1
        return res
```

### 🐍 Python 2: ✅ 🔥 0 ms Runtime Beats 100% User🔥||  Code Idea ✅ ||  Algorithm & Solving Step  ✅ || — [`Solution0190_ReverseBits_Approach2.py`](./Solution0190_ReverseBits_Approach2.py)

#### 📝 Explanation

**Approach**

1. **Bit Manipulation**:
   - Extract each bit from the input number \( n \) starting from the least significant bit (LSB) to the most significant bit (MSB).
   - Place the extracted bit in the reversed position in the output number.
   - Use left and right shifts to move bits appropriately.

2. **Iterative Steps**:
   - Start with an output value initialized to `0`.
   - For each bit position \( i \) in the 32-bit number:
     - Extract the \( i \)-th bit of \( n \) using a bitwise AND with a mask (`n & 1`).
     - Append this bit to the reversed position in the output by left-shifting the output and adding the extracted bit.
     - Right-shift \( n \) by 1 to process the next bit.
   - Repeat this for all 32 bits.

---

**Algorithm**

1. Initialize `result = 0`.
2. For 32 iterations:
   - Extract the least significant bit (LSB) of \( n \): `bit = n & 1`.
   - Append this bit to `result`: `result = (result << 1) | bit`.
   - Right-shift \( n \): `n = n >> 1`.
3. Return `result`.

---

**Complexity Analysis**

- **Time Complexity**:  O(32)  =  O(1) , since the number of bits is fixed at 32.
- **Space Complexity**:  O(1) , as no additional data structures are used.

---

**Code Implementation**

**C++**

---

**Java**

---

**Python 3**

---

**Examples**

**Example 1**

**Input**: `n = 00000010100101000001111010011100`
**Steps**:
- Input decimal: `43261596`.
- Reverse the bits: `00111001011110000010100101000000`.
- Output decimal: `964176192`.
**Output**: `964176192`.

---

**Example 2**

**Input**: `n = 11111111111111111111111111111101`
**Steps**:
- Input decimal: `4294967293`.
- Reverse the bits: `10111111111111111111111111111111`.
- Output decimal: `3221225471`.
**Output**: `3221225471`.

---

**Edge Cases**

1. **All Zeros**: Input `n = 0` results in `0`.
2. **All Ones**: Input `n = 2^32 - 1` (all bits set) results in `2^32 - 1`.
3. **Single Bit Set**: Input like `n = 1` or `n = 2^31` tests proper reversal of single bits.

_Explanation source: [original post](https://leetcode.com/problems/reverse-bits/solutions/6090454/)_

```python
class Solution0190_ReverseBits_Approach2:
    def reverseBits(self, n: int) -> int:
        result = 0
        for _ in range(32):
            bit = n & 1            # Extract the least significant bit
            result = (result << 1) | bit # Append the bit to the result
            n >>= 1                # Right-shift n to process the next bit
        return result
```

### 🐍 Python 3: Bitset+XOR swap vs ctz+Brian Kernighan|beats 100% — [`Solution0190_ReverseBits_Approach3.py`](./Solution0190_ReverseBits_Approach3.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
Use bitset to solve
1. Use bitset +swap by xor
2. Use ctz (countr_zero, `(x&-x).bit_length()-1`)+ Brian Kernighan’s algorithm
**Approach**

<!-- Describe your approach to solving the problem. -->
1. Let `bitset<32> B(n);`
2. Proceed the loop as follows:

3. return `B.to_ulong()`
4. The 2nd C++ is other way by using bit manipluation
5. Use ctz ( `countr_zero` from C++20) to find the position  `p` of the least significant bit of `n`, set the (31-p)th  bit, then remove that bit by `n&=(n-1)`( Brian Kernighan’s algorithm). Proceed this procedure until `n==0`
6. Add 1 C code by using ctz.
7. Add Python code in the similar way of C/C++ ctz.
**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
$O(32)\to O(bitcount(n))$
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
$O(32)\to O(1)$
**Code|0ms**

**C++, C ctz|0ms**

_Explanation source: [original post](https://leetcode.com/problems/reverse-bits/solutions/7582444/)_

```python
class Solution0190_ReverseBits_Approach3:
    def reverseBits(self, n: int) -> int:
        if n==0: return 0
        ans=0
        while n>0:
            ans+=1<<(32-(n&-n).bit_length())
            n&=(n-1)
        return ans
```
