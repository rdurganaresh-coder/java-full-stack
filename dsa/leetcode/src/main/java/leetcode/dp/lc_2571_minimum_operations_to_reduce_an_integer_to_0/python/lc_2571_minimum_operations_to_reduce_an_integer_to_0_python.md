[← Back to Dynamic Programming](../../README.md)

# 🧩 #2571 — Minimum Operations to Reduce an Integer to 0 (Python)

## 📖 Problem Statement

You are given a positive integer `n`, you can do the following operation **any** number of times:

  * Add or subtract a **power** of `2` from `n`.



Return _the**minimum** number of operations to make _`n` _equal to_`0`.

A number `x` is power of `2` if `x == 2^i` where `i >= 0` _._

**Example 1:**
    
    
    **Input:** n = 39
    **Output:** 3
    **Explanation:** We can do the following operations:
    - Add 2^0 = 1 to n, so now n = 40.
    - Subtract 2^3 = 8 from n, so now n = 32.
    - Subtract 2^5 = 32 from n, so now n = 0.
    It can be shown that 3 is the minimum number of operations we need to make n equal to 0.
    

**Example 2:**
    
    
    **Input:** n = 54
    **Output:** 3
    **Explanation:** We can do the following operations:
    - Add 2^1 = 2 to n, so now n = 56.
    - Add 2^3 = 8 to n, so now n = 64.
    - Subtract 2^6 = 64 from n, so now n = 0.
    So the minimum number of operations is 3.
    

**Constraints:**

  * `1 <= n <= 10^5`

---

## 🐍 Python Solutions

**Python tests:** [`Solution2571_MinimumOperationsToReduceAnIntegerTo0_Approach1_test.py`](../../../../../../test/python/dp/lc_2571_minimum_operations_to_reduce_an_integer_to_0/Solution2571_MinimumOperationsToReduceAnIntegerTo0_Approach1_test.py) · [`Solution2571_MinimumOperationsToReduceAnIntegerTo0_Approach2_test.py`](../../../../../../test/python/dp/lc_2571_minimum_operations_to_reduce_an_integer_to_0/Solution2571_MinimumOperationsToReduceAnIntegerTo0_Approach2_test.py)

### 🐍 Python 1: [Python]  Bit Explanation + Runtime — [`Solution2571_MinimumOperationsToReduceAnIntegerTo0_Approach1.py`](./Solution2571_MinimumOperationsToReduceAnIntegerTo0_Approach1.py)

#### 📝 Explanation

**Aproach**

First, convert `n` to binary. We start from the least significant digit (rightmost) and work our way to the most significant digit (leftmost). If there is an isolated one (ie. $$1010_2$$), we just remove the corresponding power of two. However, if there are consecutive 1's, adding a power of two will minimize the resulting number of bits:
(ie. $$10111_2 + 1_2 \rightarrow 11000_2 + 1000_2 \rightarrow 100000_2 - 100000_2 \rightarrow 0_2$$)

**Complexity**

- Time complexity: $$O(\log(n))$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: $$O(1)$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/minimum-operations-to-reduce-an-integer-to-0/solutions/3203775/)_

```python
class Solution2571_MinimumOperationsToReduceAnIntegerTo0_Approach1:
    def minOperations(self, n: int) -> int:
        bin_rep = bin(n)[2:]
        num_ops = 0
        consecutive_ones = 0
        for i in range(len(bin_rep)-1,-1,-1):
            if bin_rep[i] == "1":
                consecutive_ones += 1
            else:
                if consecutive_ones == 1:
                    consecutive_ones = 0
                    num_ops += 1
                elif consecutive_ones > 1:
                    consecutive_ones = 1
                    num_ops += 1
        if consecutive_ones == 1:
            num_ops += 1
        elif consecutive_ones > 1:
            num_ops += 2
        return num_ops
```

### 🐍 Python 2: Solution  — [`Solution2571_MinimumOperationsToReduceAnIntegerTo0_Approach2.py`](./Solution2571_MinimumOperationsToReduceAnIntegerTo0_Approach2.py)

```python
class Solution2571_MinimumOperationsToReduceAnIntegerTo0_Approach2:
    def minOperations(self, n: int) -> int:
        ans = 0
        while n>0:
            if (n&3)==3:
                n+=1
                ans +=1
            elif (n&1)==1:
                n-=1
                ans +=1
            n >>= 1
        return ans
```
