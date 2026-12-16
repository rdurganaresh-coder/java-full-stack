[← Back to Bit Manipulation & Math](../../README.md)

# 🧩 #2939 — Maximum Xor Product (Python)

## 📖 Problem Statement

Given three integers `a`, `b`, and `n`, return _the**maximum value** of_ `(a XOR x) * (b XOR x)` _where_ `0 <= x < 2^n`.

Since the answer may be too large, return it **modulo** `10^9 + 7`.

**Note** that `XOR` is the bitwise XOR operation.

**Example 1:**
    
    
    **Input:** a = 12, b = 5, n = 4
    **Output:** 98
    **Explanation:** For x = 2, (a XOR x) = 14 and (b XOR x) = 7. Hence, (a XOR x) * (b XOR x) = 98. 
    It can be shown that 98 is the maximum value of (a XOR x) * (b XOR x) for all 0 <= x < 2^n.
    

**Example 2:**
    
    
    **Input:** a = 6, b = 7 , n = 5
    **Output:** 930
    **Explanation:** For x = 25, (a XOR x) = 31 and (b XOR x) = 30. Hence, (a XOR x) * (b XOR x) = 930.
    It can be shown that 930 is the maximum value of (a XOR x) * (b XOR x) for all 0 <= x < 2^n.

**Example 3:**
    
    
    **Input:** a = 1, b = 6, n = 3
    **Output:** 12
    **Explanation:** For x = 5, (a XOR x) = 4 and (b XOR x) = 3. Hence, (a XOR x) * (b XOR x) = 12.
    It can be shown that 12 is the maximum value of (a XOR x) * (b XOR x) for all 0 <= x < 2^n.
    

**Constraints:**

  * `0 <= a, b < 2^50`
  * `0 <= n <= 50`

---

## 🐍 Python Solutions

**Python tests:** [`Solution2939_MaximumXorProduct_test.py`](../../../../../../test/python/math_bits/lc_2939_maximum_xor_product/Solution2939_MaximumXorProduct_test.py)

### 🐍 Python 1: Greedy + Bit Manipulation 🚀 — [`Solution2939_MaximumXorProduct.py`](./Solution2939_MaximumXorProduct.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
Only the lowest n bits can be changed using XOR. The higher bits remain fixed, so we first keep them and then build the lower n bits from most significant bit to least significant bit.

For each bit there are only three situations:

- 00 → choose x = 1, so both bits become 1.
- 11 → choose x = 0, so both bits remain 1.
- 01 or 10 → only one number can have a 1 at this bit. To maximize the final product, give this 1 to the currently smaller number. This keeps both numbers as balanced as possible, which produces a larger product.

Since higher bits have much greater value than lower bits, we must process bits from MSB to LSB.

**Approach**

<!-- Describe your approach to solving the problem. -->
1. Extract the fixed higher bits:
    - temp1 = a >> n
    - temp2 = b >> n
2. Iterate through the lowest n bits from MSB to LSB.
3. For every bit:
    - If both bits are equal (00 or 11), make both resulting bits 1.
    - Otherwise (01 or 10), give the 1 to the currently smaller partial number.
4. Return the product modulo 10^9 + 7.

**Complexity**

- Time complexity: O(n)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O(1)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

**My code**

_Explanation source: [original post](https://leetcode.com/problems/maximum-xor-product/solutions/8457342/)_

```python
class Solution2939_MaximumXorProduct:
    def maximumXorProduct(self, a: int, b: int, n: int) -> int:

        MOD = 10**9 + 7

        temp1 = a >> n
        temp2 = b >> n

        for i in range(n - 1, -1, -1):

            abit = (a >> i) & 1
            bbit = (b >> i) & 1

            if abit == bbit:
                # 00 -> choose x = 1
                # 11 -> choose x = 0
                # In both cases, final bits become 1.
                temp1 = (temp1 << 1) | 1
                temp2 = (temp2 << 1) | 1

            else:
                # Only one number can receive a 1.
                # Give it to the currently smaller number.
                if temp1 > temp2:
                    temp2 = (temp2 << 1) | 1
                    temp1 <<= 1
                else:
                    temp1 = (temp1 << 1) | 1
                    temp2 <<= 1

        return (temp1 * temp2) % MOD
```
