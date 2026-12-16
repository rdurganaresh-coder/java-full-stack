[← Back to Bit Manipulation & Math](../../README.md)

# 🧩 #3370 — Smallest Number With All Set Bits (Python)

## 📖 Problem Statement

You are given a _positive_ number `n`.

Return the **smallest** number `x` **greater than** or **equal to** `n`, such that the binary representation of `x` contains only set bits

**Example 1:**

**Input:** n = 5

**Output:** 7

**Explanation:**

The binary representation of 7 is `"111"`.

**Example 2:**

**Input:** n = 10

**Output:** 15

**Explanation:**

The binary representation of 15 is `"1111"`.

**Example 3:**

**Input:** n = 3

**Output:** 3

**Explanation:**

The binary representation of 3 is `"11"`.

**Constraints:**

  * `1 <= n <= 1000`

---

## 🐍 Python Solutions

**Python tests:** [`Solution3370_SmallestNumberWithAllSetBits_Approach1_test.py`](../../../../../../test/python/math_bits/lc_3370_smallest_number_with_all_set_bits/Solution3370_SmallestNumberWithAllSetBits_Approach1_test.py) · [`Solution3370_SmallestNumberWithAllSetBits_Approach2_test.py`](../../../../../../test/python/math_bits/lc_3370_smallest_number_with_all_set_bits/Solution3370_SmallestNumberWithAllSetBits_Approach2_test.py) · [`Solution3370_SmallestNumberWithAllSetBits_Approach3_test.py`](../../../../../../test/python/math_bits/lc_3370_smallest_number_with_all_set_bits/Solution3370_SmallestNumberWithAllSetBits_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution3370_SmallestNumberWithAllSetBits_Approach1.py`](./Solution3370_SmallestNumberWithAllSetBits_Approach1.py)

```python
class Solution3370_SmallestNumberWithAllSetBits_Approach1:
    def smallestNumber(self, n: int) -> int:
        x = 1
        while x < n:
            x = x * 2 + 1
        return x
```

### 🐍 Python 2: 🤖 Elegant solution using binary knowledge + alternate faster one — [`Solution3370_SmallestNumberWithAllSetBits_Approach2.py`](./Solution3370_SmallestNumberWithAllSetBits_Approach2.py)

#### 📝 Explanation

**Approach**

- `n & (n+1) == 0` is a classic trick to check if a number is a power of 2 minus one (i.e. a number with all significant bits set to 1 in binary notation), example:
$$n = 01111$$
If we add one:
$$n+1 = 10000$$
If we AND these two values:
$$n&(n+1) = 00000$$
The result is zero only if n is a value with all bits set
- So the simplest solution is to keep setting all unset bits until the value becomes a power of 2 minus one
  - Adding 1 to a number will ALWAYS set the first unset bit, if we OR with the original number, we are joining together the original number with the next unset bit

Example for n = 32:
- `n = 0b100000`
- `n |= n + 1` = `0b100000 | 0b100001 = 0b100001`
- `n |= n + 1` = `0b100001 | 0b100010 = 0b100011`
- `n |= n + 1` = `0b100011 | 0b100100 = 0b100111`
- `n |= n + 1` = `0b100111 | 0b101000 = 0b101111`
- `n |= n + 1` = `0b101111 | 0b110000 = 0b111111`
- `n = 0b111111` = 63

**Complexity**

- Time complexity: $$O(log(n))$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: $$O(1)$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

**Go**

**Python**

**C++**

**Alternate O(log(log(n))) solution**

Adapted from [Bit Twiddling Hacks](https://graphics.stanford.edu/~seander/bithacks.html#RoundUpPowerOf2). This trick spreads the 1s to the least significant bits faster, by doubling the amount of 1s in the number each time. The time complexity is $$O(log(log(n)))$$ because the amount of `n |= n >> x` operations is the $$log_2$$ of the bit-length of your largest input. e.g. if you want to know the solution for a 32-bit integer, you need $$log_2(32) = 5$$ operations.

_Explanation source: [original post](https://leetcode.com/problems/smallest-number-with-all-set-bits/solutions/7309025/)_

```python
class Solution3370_SmallestNumberWithAllSetBits_Approach2:
    def smallestNumber(self, n: int) -> int:
        while n & (n + 1):
            n |= n + 1
        return n
```

### 🐍 Python 3: 5 ways of 1-line codes vs binary search|beats 100% — [`Solution3370_SmallestNumberWithAllSetBits_Approach3.py`](./Solution3370_SmallestNumberWithAllSetBits_Approach3.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
1-line codes. Just find the least number $z=2^x-1$ such that $n\leq z$
loop solution is added.
There is one way using binary search.
**Approach**

<!-- Describe your approach to solving the problem. -->
1. try `std::bit_ceil` which is the least power $2^x$ of 2 such that $n\leq 2^x$
2. Try `std::countl_zero`
3. use complement of `0` & clz
4. Use `log2`
5. Use `std::bit_floor`
6. Provide a loop solution similar to solution 3
7. Provide a binary searching solution
**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
$O(1)\sim O(\log n)$
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
$O(1)$
**Code| bit_ceil 0ms**

**Code | countl_zero**

**3rd Code | ~0u with clz**

**Code| log2**

**Code| bit_floor**

**Code| loop 0ms**

**Binary serching|0ms**

**The bit tricks applied here can also use to solve Leetcode 342. Power of Four**

[[Leetcode 342](https://leetcode.com/problems/power-of-four/solutions/7081839/bit-manipulation-1-linerbeats-100-by-anw-2kc1/). Please Turn on the English subtitles if necessary]

_Explanation source: [original post](https://leetcode.com/problems/smallest-number-with-all-set-bits/solutions/7309010/)_

```python
class Solution3370_SmallestNumberWithAllSetBits_Approach3:
    def smallestNumber(self, n: int) -> int:
        return (1<<(1+int(log2(n))))-1
```
