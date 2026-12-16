[← Back to Trees & Tries](../../README.md)

# 🧩 #2935 — Maximum Strong Pair XOR II (Python)

## 📖 Problem Statement

You are given a **0-indexed** integer array `nums`. A pair of integers `x` and `y` is called a **strong** pair if it satisfies the condition:

  * `|x - y| <= min(x, y)`



You need to select two integers from `nums` such that they form a strong pair and their bitwise `XOR` is the **maximum** among all strong pairs in the array.

Return _the**maximum** _`XOR` _value out of all possible strong pairs in the array_ `nums`.

**Note** that you can pick the same integer twice to form a pair.

**Example 1:**
    
    
    **Input:** nums = [1,2,3,4,5]
    **Output:** 7
    **Explanation:** There are 11 strong pairs in the array nums: (1, 1), (1, 2), (2, 2), (2, 3), (2, 4), (3, 3), (3, 4), (3, 5), (4, 4), (4, 5) and (5, 5).
    The maximum XOR possible from these pairs is 3 XOR 4 = 7.
    

**Example 2:**
    
    
    **Input:** nums = [10,100]
    **Output:** 0
    **Explanation:** There are 2 strong pairs in the array nums: (10, 10) and (100, 100).
    The maximum XOR possible from these pairs is 10 XOR 10 = 0 since the pair (100, 100) also gives 100 XOR 100 = 0.
    

**Example 3:**
    
    
    **Input:** nums = [500,520,2500,3000]
    **Output:** 1020
    **Explanation:** There are 6 strong pairs in the array nums: (500, 500), (500, 520), (520, 520), (2500, 2500), (2500, 3000) and (3000, 3000).
    The maximum XOR possible from these pairs is 500 XOR 520 = 1020 since the only other non-zero XOR value is 2500 XOR 3000 = 636.
    

**Constraints:**

  * `1 <= nums.length <= 5 * 10^4`
  * `1 <= nums[i] <= 2^20 - 1`

---

## 🐍 Python Solutions

**Python tests:** [`Solution2935_MaximumStrongPairXorIi_test.py`](../../../../../../test/python/trees/lc_2935_maximum_strong_pair_xor_ii/Solution2935_MaximumStrongPairXorIi_test.py)

### 🐍 Python 1: 🚀 Memory-Optimal Spectral Masking: Bypassing the Persistent Trie — [`Solution2935_MaximumStrongPairXorIi.py`](./Solution2935_MaximumStrongPairXorIi.py)

#### 📝 Explanation

**The Problem with the "Standard" Solution**

The common tutorial for this Hard problem suggests a **Persistent Trie**. While it works, it is a "Memory Debt" approach. It requires building thousands of nodes to track the presence of numbers in a specific range, leading to massive heap allocation and fragmented memory.

**The Structural Alternative: Sliding Window + Bit-Frequency Masking**

We can solve this more elegantly by realizing that the "Strong Pair" condition ($|x - y| \leq \min(x, y)$) is a **Sliding Window Constraint** on a sorted signal. By assume $x \leq y$, the condition becomes $y \leq 2x$.

Instead of a Trie, we use **Spectral Masking**:
1. **Sort the Signal**: This allows us to use a sliding window to maintain the $y \leq 2x$ condition
2. **Bitwise Frequency Map**: At each bit level (from MSB to LSB), we check if our current window supports a "1" in that position.
3. **Memory Compression**: This approach uses a simple hash map (or frequency array) instead of a tree, keeping the memory footprint flat and the logic arithmetic-based.

**Why this works**

- **Memory Efficiency**: We avoid the $O(N \cdot \text{Bits})$ space of a Persistent Trie. By using a hash map and a sliding window, we keep the space complexity near $O(N)$ with a much smaller constant factor.
- **Algebraic Clarit**y: The $y \leq 2x$ reduction is an **Index Reduction**—we prune the search space through math before the code even runs.
- **Cache Friendly**: Operating on a sorted array and a flat hash map is significantly faster for the CPU than chasing pointers in a tree structure.

_Explanation source: [original post](https://leetcode.com/problems/maximum-strong-pair-xor-ii/solutions/7834801/)_

```python
from collections import Counter

class Solution2935_MaximumStrongPairXorIi:
    def maximumStrongPairXor(self, nums: List[int]) -> int:
        # 1. Sort the Signal
        # Sorting allows us to maintain the y <= 2x condition via a sliding window
        nums.sort()
        n = len(nums)

        max_xor = 0
        left = 0

        # 2. Spectral Scan from MSB to LSB
        for i in range(20, -1, -1):
            # Hypothesis: Can we achieve a '1' at this bit level?
            new_max = max_xor | (1 << i)
            mask = ~((1 << i) - 1) # Bandpass filter for bits >= i

            # 3. Sliding Window Resonance
            # We check each window [left, right] to see if it supports new_max
            prefixes = Counter()
            temp_left = 0
            found = False

            # To optimize, we can use the 'XOR Identity' within the window
            # But for the Hard version, we iterate and check prefixes
            for right in range(n):
                # Add the new 'y' signal to the window
                p_right = nums[right] & mask
                prefixes[p_right] += 1

                # Shrink window from the left to maintain y <= 2x
                while nums[left] * 2 < nums[right]:
                    p_left = nums[left] & mask
                    prefixes[p_left] -= 1
                    if prefixes[p_left] == 0:
                        del prefixes[p_left]
                    left += 1

                # Resonance Check: Does any p satisfy (p ^ new_max) in window?
                if (p_right ^ new_max) in prefixes:
                    found = True
                    # Note: We can't break here because we need to finish the sweep
                    # for the next bit, but we can flag success for this bit level

            if found:
                max_xor = new_max

            # Reset left for the next lower-frequency bit scan
            left = 0

        return max_xor
```
