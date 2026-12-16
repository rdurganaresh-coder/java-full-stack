[← Back to Dynamic Programming](../../README.md)

# 🧩 #1363 — Largest Multiple of Three (Python)

## 📖 Problem Statement

Given an array of digits `digits`, return _the largest multiple of**three** that can be formed by concatenating some of the given digits in **any order**_. If there is no answer return an empty string.

Since the answer may not fit in an integer data type, return the answer as a string. Note that the returning answer must not contain unnecessary leading zeros.

**Example 1:**
    
    
    **Input:** digits = [8,1,9]
    **Output:** "981"
    

**Example 2:**
    
    
    **Input:** digits = [8,6,7,1,0]
    **Output:** "8760"
    

**Example 3:**
    
    
    **Input:** digits = [1]
    **Output:** ""
    

**Constraints:**

  * `1 <= digits.length <= 10^4`
  * `0 <= digits[i] <= 9`

---

## 🐍 Python Solutions

**Python tests:** [`Solution1363_LargestMultipleOfThree_Approach1_test.py`](../../../../../../test/python/dp/lc_1363_largest_multiple_of_three/Solution1363_LargestMultipleOfThree_Approach1_test.py) · [`Solution1363_LargestMultipleOfThree_Approach2_test.py`](../../../../../../test/python/dp/lc_1363_largest_multiple_of_three/Solution1363_LargestMultipleOfThree_Approach2_test.py)

### 🐍 Python 1: Think About the Sum, Not the Number | O(n) Greedy — [`Solution1363_LargestMultipleOfThree_Approach1.py`](./Solution1363_LargestMultipleOfThree_Approach1.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
A number is divisible by 3 if the sum of its digits is divisible by 3.

So instead of trying different combinations of digits, we only need to make the digit sum divisible by 3.

- If sum % 3 == 0, we can use all digits.
- If sum % 3 == 1, we either:
- remove one digit whose remainder is 1 (1, 4, 7), or
- remove two digits whose remainder is 2 (2, 5, 8).
- If sum % 3 == 2, we either:
- remove one digit whose remainder is 2, or
- remove two digits whose remainder is 1.

To maximize the final number, we always remove the smallest possible digits.

Instead of sorting the array, we store the frequency of each digit (0-9), making the solution both simple and efficient.

**Approach**

<!-- Describe your approach to solving the problem. -->
1. Count the frequency of every digit using a frequency array.
2. Compute the total sum of all digits.
3. Depending on sum % 3, remove the minimum required digits:
    - remainder 1:
        - remove one of {1,4,7}
        - otherwise remove two of {2,5,8}
    - remainder 2:
        - remove one of {2,5,8}
        - otherwise remove two of {1,4,7}
4. Construct the largest possible number by taking digits from 9 down to 0.
5. Handle edge cases:
    - No digits left → return ""
    - Result starts with '0' → all remaining digits are zeros, so return "0".

**Complexity**

- Time complexity: O(n)

    - Counting digits takes O(n).
    - Removing digits and building the answer both take constant time since there are only 10 possible digits.
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O(1)
    - We only use a frequency array of size 10.
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/largest-multiple-of-three/solutions/8425279/)_

```python
class Solution1363_LargestMultipleOfThree_Approach1:
    def largestMultipleOfThree(self, digits: List[int]) -> str:
        def remove_digit(arr,n):
            removed = 0
            for i in arr:
                while count[i] > 0 and removed < n:
                    count[i] -= 1
                    removed += 1
            return removed == n

        count = [0] * 10
        total = 0
        for i in digits:
            count[i] += 1
            total += i

        remainder = total % 3

        if remainder == 1:
            if not remove_digit([1,4,7],1):
                remove_digit([2,5,8],2)
        elif remainder == 2:
            if not remove_digit([2,5,8],1):
                remove_digit([1,4,7],2)
        res = []
        for i in range(9,-1,-1):
            res.append(str(i)*count[i])
        final = "".join(res)
        if final == "":
            return ""
        elif final[0] == "0":
            return "0"
        else:
            return final
```

### 🐍 Python 2: Maximizing Multiples of 3 via Residue Space Projection — [`Solution1363_LargestMultipleOfThree_Approach2.py`](./Solution1363_LargestMultipleOfThree_Approach2.py)

#### 📝 Explanation

**The Algebraic Intuition**

A number is divisible by 3 if and only if the sum of its digits is $0 \pmod 3$. In a large set of digits, this is not a permutation problem; it is a **Resource Allocation** problem under a modular constraint.

We represent the input as a **Frequency Vector** $\mathbf{f} \in \mathbb{Z}^{10}$, where each component $f_i$ is the count of digit $i$. Our goal is to find a reduced vector **$\mathbf{f'}$** that maximizes the lexicographical value of the resulting string while satisfying:
$$\sum_{i=0}^{9} (i \times f'_i) \equiv 0 \pmod 3$$

**The "Normal Deler" Methodology: Frequency Pruning**

Instead of sorting the input, we partition the digit space into three **Residue Subspaces**:
1. **$V_0$ (Neutral)**: $\{0, 3, 6, 9\}$ — These digits are "free"; they never change the residue.
2. **$V_1$ (Positive)**: $\{1, 4, 7\}$ — Each digit contributes $+1 \pmod 3$.
3. **$V_2$ (Negative)**: $\{2, 5, 8\}$ — Each digit contributes $+2 \pmod 3$.

If the total sum has a remainder, we perform a **Minimal Vector Subtraction** on $V_1$ or $V_2$ to restore the $0 \pmod 3$ symmetry.

**Optimized Vectorized Implementation (NumPy)**

_Explanation source: [original post](https://leetcode.com/problems/largest-multiple-of-three/solutions/7633342/)_

```python
import numpy as np

class Solution1363_LargestMultipleOfThree_Approach2:
    def largestMultipleOfThree(self, digits: List[int]) -> str:
        # 1. Frequency Vectorization (The Basis)
        counts = np.zeros(10, dtype=np.int32)
        unique, c = np.unique(digits, return_counts=True)
        counts[unique] = c

        v1_idx = np.array([1, 4, 7])
        v2_idx = np.array([2, 5, 8])

        sum_v1 = counts[v1_idx].sum()
        sum_v2 = counts[v2_idx].sum()
        total_rem = (sum_v1 + 2 * sum_v2) % 3

        # 2. Fully Vectorized Symmetric Reduction
        def vectorized_remove(target_indices, k):
            c_subset = counts[target_indices]
            # Calculate prefix sums to find the 'cut point'
            pref = np.cumsum(c_subset)
            # Find how many to remove from each index in one shot
            to_remove = np.zeros_like(c_subset)

            # Logic: If pref[i] < k, remove all at that index. 
            # If it's the first index where pref[i] >= k, remove (k - pref[i-1]).
            to_remove[0] = min(c_subset[0], k)
            if len(target_indices) > 1:
                to_remove[1:] = np.clip(k - pref[:-1], 0, c_subset[1:])

            counts[target_indices] -= to_remove

        if total_rem == 1:
            if sum_v1 >= 1: vectorized_remove(v1_idx, 1)
            else:          vectorized_remove(v2_idx, 2)
        elif total_rem == 2:
            if sum_v2 >= 1: vectorized_remove(v2_idx, 1)
            else:          vectorized_remove(v1_idx, 2)

        # 3. String Synthesis via Vectorized Repetition
        # Sort descending for the largest value
        res = "".join(str(i) * counts[i] for i in range(9, -1, -1))

        if res.startswith('0'):
            return '0' if '0' in res else ""
        return res
```
