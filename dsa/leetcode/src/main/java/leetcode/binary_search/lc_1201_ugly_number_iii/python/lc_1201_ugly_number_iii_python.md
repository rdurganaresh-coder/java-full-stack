[← Back to Binary Search](../../README.md)

# 🧩 #1201 — Ugly Number III (Python)

## 📖 Problem Statement

An **ugly number** is a positive integer that is divisible by `a`, `b`, or `c`.

Given four integers `n`, `a`, `b`, and `c`, return the `n^th` **ugly number**.

**Example 1:**
    
    
    **Input:** n = 3, a = 2, b = 3, c = 5
    **Output:** 4
    **Explanation:** The ugly numbers are 2, 3, 4, 5, 6, 8, 9, 10... The 3^rd is 4.
    

**Example 2:**
    
    
    **Input:** n = 4, a = 2, b = 3, c = 4
    **Output:** 6
    **Explanation:** The ugly numbers are 2, 3, 4, 6, 8, 9, 10, 12... The 4^th is 6.
    

**Example 3:**
    
    
    **Input:** n = 5, a = 2, b = 11, c = 13
    **Output:** 10
    **Explanation:** The ugly numbers are 2, 4, 6, 8, 10, 11, 12, 13... The 5^th is 10.
    

**Constraints:**

  * `1 <= n, a, b, c <= 10^9`
  * `1 <= a * b * c <= 10^18`
  * It is guaranteed that the result will be in range `[1, 2 * 10^9]`.

---

## 🐍 Python Solutions

**Python tests:** [`Solution1201_UglyNumberIii_Approach1_test.py`](../../../../../../test/python/binary_search/lc_1201_ugly_number_iii/Solution1201_UglyNumberIii_Approach1_test.py) · [`Solution1201_UglyNumberIii_Approach2_test.py`](../../../../../../test/python/binary_search/lc_1201_ugly_number_iii/Solution1201_UglyNumberIii_Approach2_test.py) · [`Solution1201_UglyNumberIii_Approach3_test.py`](../../../../../../test/python/binary_search/lc_1201_ugly_number_iii/Solution1201_UglyNumberIii_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution1201_UglyNumberIii_Approach1.py`](./Solution1201_UglyNumberIii_Approach1.py)

```python
class Solution1201_UglyNumberIii_Approach1:
    def nthUglyNumber(self, n: int, a: int, b: int, c: int) -> int:
        # Precompute four LCMs so each evaluation of f(x) takes O(1) time.
        lab = math.lcm(a, b)
        lac = math.lcm(a, c)
        lbc = math.lcm(b, c)
        labc = math.lcm(lab, c)

        # Inclusion-exclusion: count the ugly numbers in [1, x].
        def countUgly(x: int) -> int:
            return (
                x // a
                + x // b
                + x // c
                - x // lab
                - x // lac
                - x // lbc
                + x // labc
            )

        # Binary search for the smallest x with f(x) >= n, the n-th ugly number.
        lo, hi = 1, 2 * 10**9
        while lo < hi:
            mid = (lo + hi) // 2
            if countUgly(mid) >= n:
                hi = mid
            else:
                lo = mid + 1
        return lo
```

### 🐍 Python 2: ✅ No Binary Search: Jump Close, Walk ≤ 4 Steps — [`Solution1201_UglyNumberIii_Approach2.py`](./Solution1201_UglyNumberIii_Approach2.py)

#### 📝 Explanation

**How Many Ugly Numbers Are There up to x?**

Finding the -th ugly number directly is hard. Counting the ugly numbers up to some  is easy, and both approaches below are built on it.

Add the three lists. A number in two lists was counted twice, and it is a multiple of the  of the two, so take those away once. A number in all three was added three times and taken away three times, so add it back.

**Approach 1: Binary Search on the Count**

**The standard part.**
The count never goes down when  grows. So the -th ugly number is the first  with , and binary search finds it.

**The range.**
The first  multiples of the smallest of , ,  are already  ugly numbers, so the answer is at most .

**Complexity**

Let $$m = \max(a, b, c)$$.

**Time** $$O(\log m + \log (n \cdot \min(a, b, c)))$$
The  calls take $$O(\log m)$$, and every step of the search is one .

**Space** $$O(1)$$

**Approach 2: Jump Close, Then Walk**

**The twist: no search.**
The pattern of ugly numbers repeats every  numbers, and every period holds  of them.

So  ugly numbers need about  numbers. Three moves replace the search.

**1. Jump** to that number.
**2. Snap** to the last ugly number up to it and count how many we have.
**3. Walk** from one ugly number to the next, or to the previous one, until we have exactly . The next one is the nearest multiple of ,  or  above .

**Why the walk is short.**
Each of the seven divisions in  rounds down by less than 1. Four of them are added and three are taken away, so  is less than 4 below and less than 3 above the even spread. The jump rounds down too, by less than one ugly number. Together: at most 4 steps forward or at most 2 steps back.

**Complexity**

**Time** $$O(\log m)$$
Only the  calls depend on the input. The jump, two counts and at most 4 steps are a fixed amount of work.

**Space** $$O(1)$$

_Explanation source: [original post](https://leetcode.com/problems/ugly-number-iii/solutions/8630156/)_

```python
class Solution1201_UglyNumberIii_Approach2:
    def nthUglyNumber(self, n: int, a: int, b: int, c: int) -> int:
        ab, ac, bc, abc = lcm(a, b), lcm(a, c), lcm(b, c), lcm(a, b, c)

        def count(x) -> int:  # ugly numbers up to x
            return x // a + x // b + x // c - x // ab - x // bc - x // ac + x // abc

        x = n * abc // count(abc)  # every abc numbers hold count(abc) ugly ones, evenly enough
        x = max(x // a * a, x // b * b, x // c * c)  # the last ugly number up to x
        have = count(x)
        while have < n:  # too few: step to the next ugly number
            x = min(x - x % a + a, x - x % b + b, x - x % c + c)
            have += 1
        while have > n:  # too many: step back to the previous one
            x -= 1
            x = max(x // a * a, x // b * b, x // c * c)
            have -= 1
        return x
```

### 🐍 Python 3: God is Great 541 — [`Solution1201_UglyNumberIii_Approach3.py`](./Solution1201_UglyNumberIii_Approach3.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/ugly-number-iii/solutions/8630278/)_

```python
class Solution1201_UglyNumberIii_Approach3:
    def nthUglyNumber(self, n: int, a: int, b: int, c: int) -> int:
        def fit(cand):
            count = (cand // a) + (cand // b) + (cand // c) \
                    - (cand // ab) - (cand // ac) - (cand // bc) \
                    + (cand // abc)
            return count >= n

        ab = a * b // math.gcd(a, b)
        ac = a * c // math.gcd(a, c)
        bc = b * c // math.gcd(b, c)
        abc = a * bc // math.gcd(a,bc)
        left, right = 1, n * min(a, b, c)
        while left < right:
            mid = left + (right - left) // 2
            if fit(mid):
                right = mid
            else:
                left = mid + 1

        return left
```
