[← Back to Bit Manipulation & Math](../../README.md)

# 🧩 #461 — Hamming Distance (Python)

## 📖 Problem Statement

The [Hamming distance](https://en.wikipedia.org/wiki/Hamming_distance) between two integers is the number of positions at which the corresponding bits are different.

Given two integers `x` and `y`, return _the**Hamming distance** between them_.

**Example 1:**
    
    
    **Input:** x = 1, y = 4
    **Output:** 2
    **Explanation:**
    1   (0 0 0 1)
    4   (0 1 0 0)
           ↑   ↑
    The above arrows point to positions where the corresponding bits are different.
    

**Example 2:**
    
    
    **Input:** x = 3, y = 1
    **Output:** 1
    

**Constraints:**

  * `0 <= x, y <= 2^31 - 1`



**Note:** This question is the same as [ 2220: Minimum Bit Flips to Convert Number.](https://leetcode.com/problems/minimum-bit-flips-to-convert-number/description/)

---

## 🐍 Python Solutions

**Python tests:** [`Solution0461_HammingDistance_test.py`](../../../../../../test/python/math_bits/lc_0461_hamming_distance/Solution0461_HammingDistance_test.py)

### 🐍 Python 1: Bitwise Compare | Beats 100% | O(log N) | Python + Java — [`Solution0461_HammingDistance.py`](./Solution0461_HammingDistance.py)

#### 📝 Explanation

**Intuition**

The Hamming distance between two integers is the number of bit positions where they differ. We compare the two numbers bit by bit starting from the least-significant bit and count every position where the bits don't match

---

**Approach**

- If `x == y` the numbers are the same, so we return 0
- Otherwise, we repeatedly extract the lowest bit of each number using % 2 and discard it using floor division // 2
- We process the bits while either number still has bits left `x > 0 || y > 0`
- When one number runs out of bits, its current bit is treated as 0 which allows us to handle numbers of different lengths
- Each time the extracted bits differ `x_bit != y_bit` we increment the counter
- We return `count` once both numbers are exhausted

---

**Complexity**

- Time complexity: $O(\log(\max(x, y)))$ — equivalently $O(1)$ for fixed 32-bit integers, since the loop runs once per bit
- Space complexity: $O(1)$ — only a few variables are used regardless of the input

---

**If this helped, please Upvote! 🙂**

---

_Explanation source: [original post](https://leetcode.com/problems/hamming-distance/solutions/8328998/)_

```python
class Solution0461_HammingDistance:
    def hammingDistance(self, x: int, y: int) -> int:
        count = 0


        if x == y:
            return count


        while x > 0 or y > 0:
            x_bit = 0
            y_bit = 0


            if x > 0:
                x_bit = x % 2
                x = x // 2


            if y > 0:
                y_bit = y % 2
                y = y // 2


            if x_bit != y_bit:
                count += 1


        return count
```
