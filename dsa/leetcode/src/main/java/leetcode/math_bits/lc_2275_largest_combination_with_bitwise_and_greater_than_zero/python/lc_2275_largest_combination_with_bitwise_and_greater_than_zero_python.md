[← Back to Bit Manipulation & Math](../../README.md)

# 🧩 #2275 — Largest Combination With Bitwise AND Greater Than Zero (Python)

## 📖 Problem Statement

The **bitwise AND** of an array `nums` is the bitwise AND of all integers in `nums`.

  * For example, for `nums = [1, 5, 3]`, the bitwise AND is equal to `1 & 5 & 3 = 1`.
  * Also, for `nums = [7]`, the bitwise AND is `7`.



You are given an array of positive integers `candidates`. Compute the **bitwise AND** for all possible **combinations** of elements in the `candidates` array.

Return _the size of the**largest** combination of _`candidates` _with a bitwise AND**greater** than _`0`.

**Example 1:**
    
    
    **Input:** candidates = [16,17,71,62,12,24,14]
    **Output:** 4
    **Explanation:** The combination [16,17,62,24] has a bitwise AND of 16 & 17 & 62 & 24 = 16 > 0.
    The size of the combination is 4.
    It can be shown that no combination with a size greater than 4 has a bitwise AND greater than 0.
    Note that more than one combination may have the largest size.
    For example, the combination [62,12,24,14] has a bitwise AND of 62 & 12 & 24 & 14 = 8 > 0.
    

**Example 2:**
    
    
    **Input:** candidates = [8,8]
    **Output:** 2
    **Explanation:** The largest combination [8,8] has a bitwise AND of 8 & 8 = 8 > 0.
    The size of the combination is 2, so we return 2.
    

**Constraints:**

  * `1 <= candidates.length <= 10^5`
  * `1 <= candidates[i] <= 10^7`

---

## 🐍 Python Solutions

**Python tests:** [`Solution2275_LargestCombinationWithBitwiseAndGreaterThanZero_Approach1_test.py`](../../../../../../test/python/math_bits/lc_2275_largest_combination_with_bitwise_and_greater_than_zero/Solution2275_LargestCombinationWithBitwiseAndGreaterThanZero_Approach1_test.py) · [`Solution2275_LargestCombinationWithBitwiseAndGreaterThanZero_Approach2_test.py`](../../../../../../test/python/math_bits/lc_2275_largest_combination_with_bitwise_and_greater_than_zero/Solution2275_LargestCombinationWithBitwiseAndGreaterThanZero_Approach2_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution2275_LargestCombinationWithBitwiseAndGreaterThanZero_Approach1.py`](./Solution2275_LargestCombinationWithBitwiseAndGreaterThanZero_Approach1.py)

```python
class Solution2275_LargestCombinationWithBitwiseAndGreaterThanZero_Approach1:
    def largestCombination(self, candidates: List[int]) -> int:
        # Initialize a list to store the count of each bit position.
        bit_count = [0] * 24
        for i in range(24):
            for num in candidates:
                # Check if the i-th bit is set.
                if (num & (1 << i)) != 0:
                    bit_count[i] += 1

        return max(bit_count)
```

### 🐍 Python 2: Official Editorial #2 — [`Solution2275_LargestCombinationWithBitwiseAndGreaterThanZero_Approach2.py`](./Solution2275_LargestCombinationWithBitwiseAndGreaterThanZero_Approach2.py)

```python
class Solution2275_LargestCombinationWithBitwiseAndGreaterThanZero_Approach2:
    def largestCombination(self, candidates):
        max_count = 0  # Variable to track the maximum count of set bits.
        for i in range(24):
            count = 0  # Count of numbers with the i-th bit set.
            for num in candidates:
                if (num & (1 << i)) != 0:  # Check if the i-th bit is set.
                    count += 1
            max_count = max(max_count, count)  # Update the maximum count.
        return max_count
```
