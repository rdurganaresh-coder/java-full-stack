[← Back to Dynamic Programming](../../README.md)

# 🧩 #1611 — Minimum One Bit Operations to Make Integers Zero (Python)

## 📖 Problem Statement

Given an integer `n`, you must transform it into `0` using the following operations any number of times:

  * Change the rightmost (`0^th`) bit in the binary representation of `n`.
  * Change the `i^th` bit in the binary representation of `n` if the `(i-1)^th` bit is set to `1` and the `(i-2)^th` through `0^th` bits are set to `0`.



Return _the minimum number of operations to transform_`n` _into_`0` _._

**Example 1:**
    
    
    **Input:** n = 3
    **Output:** 2
    **Explanation:** The binary representation of 3 is "11".
    "_1_ 1" -> "_0_ 1" with the 2^nd operation since the 0^th bit is 1.
    "0 _1_ " -> "0 _0_ " with the 1^st operation.
    

**Example 2:**
    
    
    **Input:** n = 6
    **Output:** 4
    **Explanation:** The binary representation of 6 is "110".
    "_1_ 10" -> "_0_ 10" with the 2^nd operation since the 1^st bit is 1 and 0^th through 0^th bits are 0.
    "01 _0_ " -> "01 _1_ " with the 1^st operation.
    "0 _1_ 1" -> "0 _0_ 1" with the 2^nd operation since the 0^th bit is 1.
    "00 _1_ " -> "00 _0_ " with the 1^st operation.
    

**Constraints:**

  * `0 <= n <= 10^9`

---

## 🐍 Python Solutions

**Python tests:** [`Solution1611_MinimumOneBitOperationsToMakeIntegersZero_Approach1_test.py`](../../../../../../test/python/dp/lc_1611_minimum_one_bit_operations_to_make_integers_zero/Solution1611_MinimumOneBitOperationsToMakeIntegersZero_Approach1_test.py) · [`Solution1611_MinimumOneBitOperationsToMakeIntegersZero_Approach2_test.py`](../../../../../../test/python/dp/lc_1611_minimum_one_bit_operations_to_make_integers_zero/Solution1611_MinimumOneBitOperationsToMakeIntegersZero_Approach2_test.py) · [`Solution1611_MinimumOneBitOperationsToMakeIntegersZero_Approach3_test.py`](../../../../../../test/python/dp/lc_1611_minimum_one_bit_operations_to_make_integers_zero/Solution1611_MinimumOneBitOperationsToMakeIntegersZero_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution1611_MinimumOneBitOperationsToMakeIntegersZero_Approach1.py`](./Solution1611_MinimumOneBitOperationsToMakeIntegersZero_Approach1.py)

```python
class Solution1611_MinimumOneBitOperationsToMakeIntegersZero_Approach1:
    def minimumOneBitOperations(self, n: int) -> int:
        if n == 0:
            return 0

        k = 0
        curr = 1
        while (curr * 2) <= n:
            curr *= 2
            k += 1

        return 2 ** (k + 1) - 1 - self.minimumOneBitOperations(n ^ curr)
```

### 🐍 Python 2: Official Editorial #2 — [`Solution1611_MinimumOneBitOperationsToMakeIntegersZero_Approach2.py`](./Solution1611_MinimumOneBitOperationsToMakeIntegersZero_Approach2.py)

```python
class Solution1611_MinimumOneBitOperationsToMakeIntegersZero_Approach2:
    def minimumOneBitOperations(self, n: int) -> int:
        ans = 0
        k = 0
        mask = 1

        while mask <= n:
            if n & mask:
                ans = (1 << (k + 1)) - 1 - ans

            mask <<= 1
            k += 1

        return ans
```

### 🐍 Python 3: Official Editorial #3 — [`Solution1611_MinimumOneBitOperationsToMakeIntegersZero_Approach3.py`](./Solution1611_MinimumOneBitOperationsToMakeIntegersZero_Approach3.py)

```python
class Solution1611_MinimumOneBitOperationsToMakeIntegersZero_Approach3:
    def minimumOneBitOperations(self, n: int) -> int:
        ans = n
        ans ^= ans >> 16
        ans ^= ans >> 8
        ans ^= ans >> 4
        ans ^= ans >> 2
        ans ^= ans >> 1
        return ans
```
