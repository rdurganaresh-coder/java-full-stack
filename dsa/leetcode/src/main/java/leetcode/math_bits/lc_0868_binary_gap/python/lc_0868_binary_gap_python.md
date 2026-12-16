[← Back to Bit Manipulation & Math](../../README.md)

# 🧩 #868 — Binary Gap (Python)

## 📖 Problem Statement

Given a positive integer `n`, find and return _the**longest distance** between any two **adjacent** _`1` _'s in the binary representation of_`n` _. If there are no two adjacent_`1` _'s, return_`0` _._

Two `1`'s are **adjacent** if there are only `0`'s separating them (possibly no `0`'s). The **distance** between two `1`'s is the absolute difference between their bit positions. For example, the two `1`'s in `"1001"` have a distance of 3.

**Example 1:**
    
    
    **Input:** n = 22
    **Output:** 2
    **Explanation:** 22 in binary is "10110".
    The first adjacent pair of 1's is "_1_ 0 _1_ 10" with a distance of 2.
    The second adjacent pair of 1's is "10 _11_ 0" with a distance of 1.
    The answer is the largest of these two distances, which is 2.
    Note that "_1_ 01 _1_ 0" is not a valid pair since there is a 1 separating the two 1's underlined.
    

**Example 2:**
    
    
    **Input:** n = 8
    **Output:** 0
    **Explanation:** 8 in binary is "1000".
    There are not any adjacent pairs of 1's in the binary representation of 8, so we return 0.
    

**Example 3:**
    
    
    **Input:** n = 5
    **Output:** 2
    **Explanation:** 5 in binary is "101".
    

**Constraints:**

  * `1 <= n <= 10^9`

---

## 🐍 Python Solutions

**Python tests:** [`Solution0868_BinaryGap_Approach1_test.py`](../../../../../../test/python/math_bits/lc_0868_binary_gap/Solution0868_BinaryGap_Approach1_test.py) · [`Solution0868_BinaryGap_Approach2_test.py`](../../../../../../test/python/math_bits/lc_0868_binary_gap/Solution0868_BinaryGap_Approach2_test.py) · [`Solution0868_BinaryGap_Approach3_test.py`](../../../../../../test/python/math_bits/lc_0868_binary_gap/Solution0868_BinaryGap_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution0868_BinaryGap_Approach1.py`](./Solution0868_BinaryGap_Approach1.py)

```python
class Solution0868_BinaryGap_Approach1(object):
    def binaryGap(self, N):
        A = [i for i in xrange(32) if (N >> i) & 1]
        if len(A) < 2: return 0
        return max(A[i+1] - A[i] for i in xrange(len(A) - 1))
```

### 🐍 Python 2: Official Editorial #2 — [`Solution0868_BinaryGap_Approach2.py`](./Solution0868_BinaryGap_Approach2.py)

```python
class Solution0868_BinaryGap_Approach2(object):
    def binaryGap(self, N):
        last = None
        ans = 0
        for i in xrange(32):
            if (N >> i) & 1:
                if last is not None:
                    ans = max(ans, i - last)
                last = i
        return ans
```

### 🐍 Python 3:  ❌ No Bit Manipulation | Easiest Explanation | Beats 100% — [`Solution0868_BinaryGap_Approach3.py`](./Solution0868_BinaryGap_Approach3.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
This approach is based on the standard algorithm for converting a decimal number to binary: **repeated division by 2**.
Instead of storing the binary string (which takes extra memory), we process the bits "on the fly" as they are generated.
Think of it as a **One-Pass Simulation** - you are "walking" through the binary representation from the rightmost bit (LSB) to the leftmost bit (MSB).

**Approach**

<!-- Describe your approach to solving the problem. -->
My specific logic is: "*Count consecutive zeros, and when you see a 1, maximize and reset.*"

` Distance = Consecutive Zeros + 1`

* If you have `11`, there are `0` zeros, but the distance is `1`.
* If you have `101`, there is `1` zero, but the distance is `2`.
* If you have `1001`, there are `2` zeros, but the distance is `3`.

So, `curr` should track the distance (steps taken), not just the zero count.

**Complexity**

- Time complexity: $O(log n)$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: $O(1)$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

---

_Explanation source: [original post](https://leetcode.com/problems/binary-gap/solutions/7598187/)_

```python
class Solution0868_BinaryGap_Approach3:
    def binaryGap(self, n: int) -> int:
        max_dist = 0
        curr_dist = 0
        found_first_one = False

        while n > 0:
            bit = n % 2

            if bit == 1:
                if found_first_one:
                    max_dist = max(max_dist, curr_dist)

                curr_dist = 1
                found_first_one = True
            else:
                if found_first_one:
                    curr_dist += 1

            n //= 2

        return max_dist
```
