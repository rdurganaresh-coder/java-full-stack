[← Back to Bit Manipulation & Math](../../README.md)

# 🧩 #477 — Total Hamming Distance (Python)

## 📖 Problem Statement

The [Hamming distance](https://en.wikipedia.org/wiki/Hamming_distance) between two integers is the number of positions at which the corresponding bits are different.

Given an integer array `nums`, return _the sum of**Hamming distances** between all the pairs of the integers in_ `nums`.

**Example 1:**
    
    
    **Input:** nums = [4,14,2]
    **Output:** 6
    **Explanation:** In binary representation, the 4 is 0100, 14 is 1110, and 2 is 0010 (just
    showing the four bits relevant in this case).
    The answer will be:
    HammingDistance(4, 14) + HammingDistance(4, 2) + HammingDistance(14, 2) = 2 + 2 + 2 = 6.
    

**Example 2:**
    
    
    **Input:** nums = [4,14,4]
    **Output:** 4
    

**Constraints:**

  * `1 <= nums.length <= 10^4`
  * `0 <= nums[i] <= 10^9`
  * The answer for the given input will fit in a **32-bit** integer.

---

## 🐍 Python Solutions

**Python tests:** [`Solution0477_TotalHammingDistance_test.py`](../../../../../../test/python/math_bits/lc_0477_total_hamming_distance/Solution0477_TotalHammingDistance_test.py)

### 🐍 Python 1: Mathematical Optimization: Quadratic Search via Bit-Manifold Combinatorics 🏁 — [`Solution0477_TotalHammingDistance.py`](./Solution0477_TotalHammingDistance.py)

#### 📝 Explanation

**The Quadratic Bottleneck**

A naive approach to Total Hamming Distance calculates the XOR sum for all $\binom{n}{2}$ pairs, resulting in $O(N^2)$ complexity. For an array of $10^4$ elements, this leads to $10^8$ operations—a computational wall that triggers Time Limit Exceeded (TLE) or sluggish performance in high-level languages.

**Using a Linear-Basis**

We treat each integer as a coordinate in a 32-Dimensional Binary Manifold. Since Hamming distances are additive across bit positions, the total distance is the sum of distances in each independent bit-basis.

For each bit position k:
1.** Project** all numbers onto the $k$-th bit.
2. **Count** the frequency of $1$s ($c_1$) and $0$s ($c_0$).
3. **Multiply**: Every pair consisting of a $0$ and a $1$ contributes exactly $1$ to the total distance.

$$\text{Total Distance} = \sum_{k=0}^{31} (c_1^{(k)} \times c_0^{(k)})$$

**Why the Engineering Approach Reaches 100% 🏎️**

- **Complexity Collapse**: We transformed a **Quadratic** relation ($O(N^2)$) into a **Linear** frequency count ($O(32N)$).
- **SIMD Alignment**: By using NumPy to extract bits, we allow the CPU to process bitwise operations in parallel across its registers, bypassing the Python interpreter's scalar overhead.
- **Cache Integrity**: The bit-matrix is processed in contiguous memory blocks, maximizing the efficiency of the L1/L2 cache hierarchy.

_Explanation source: [original post](https://leetcode.com/problems/total-hamming-distance/solutions/7989591/)_

```python
import numpy as np

class Solution0477_TotalHammingDistance:
    def totalHammingDistance(self, nums: List[int]) -> int:
        # 1. Coordinate Manifold Transformation
        # Convert integers into a bit-matrix of shape (N, 32)
        # We use a bitwise right shift and mask to extract each bit vectorized
        X = np.array(nums, dtype=np.uint32).reshape(-1, 1)
        shifts = np.arange(32, dtype=np.uint32)

        # 2. Bitwise Projection
        # Extract the bit-manifold: bits[i, j] is the j-th bit of nums[i]
        bits = (X >> shifts) & 1

        # 3. Frequency Analysis
        # Count 1s in each column (bit position)
        c1 = np.sum(bits, axis=0)
        c0 = len(nums) - c1

        # 4. Combinatorial Sum
        # Each pair of (0, 1) at a position contributes 1 to the Hamming distance
        return int(np.sum(c1 * c0))
```
