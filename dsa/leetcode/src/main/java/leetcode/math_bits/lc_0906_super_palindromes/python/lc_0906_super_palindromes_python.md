[← Back to Bit Manipulation & Math](../../README.md)

# 🧩 #906 — Super Palindromes (Python)

## 📖 Problem Statement

Let's say a positive integer is a **super-palindrome** if it is a palindrome, and it is also the square of a palindrome.

Given two positive integers `left` and `right` represented as strings, return _the number of**super-palindromes** integers in the inclusive range_ `[left, right]`.

**Example 1:**
    
    
    **Input:** left = "4", right = "1000"
    **Output:** 4
    **Explanation** : 4, 9, 121, and 484 are superpalindromes.
    Note that 676 is not a superpalindrome: 26 * 26 = 676, but 26 is not a palindrome.
    

**Example 2:**
    
    
    **Input:** left = "1", right = "2"
    **Output:** 1
    

**Constraints:**

  * `1 <= left.length, right.length <= 18`
  * `left` and `right` consist of only digits.
  * `left` and `right` cannot have leading zeros.
  * `left` and `right` represent integers in the range `[1, 10^18 - 1]`.
  * `left` is less than or equal to `right`.

---

## 🐍 Python Solutions

**Python tests:** [`Solution0906_SuperPalindromes_Approach1_test.py`](../../../../../../test/python/math_bits/lc_0906_super_palindromes/Solution0906_SuperPalindromes_Approach1_test.py) · [`Solution0906_SuperPalindromes_Approach2_test.py`](../../../../../../test/python/math_bits/lc_0906_super_palindromes/Solution0906_SuperPalindromes_Approach2_test.py) · [`Solution0906_SuperPalindromes_Approach3_test.py`](../../../../../../test/python/math_bits/lc_0906_super_palindromes/Solution0906_SuperPalindromes_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution0906_SuperPalindromes_Approach1.py`](./Solution0906_SuperPalindromes_Approach1.py)

```python
class Solution0906_SuperPalindromes_Approach1(object):
    def superpalindromesInRange(self, L, R):
        L, R = int(L), int(R)
        MAGIC = 100000

        def reverse(x):
            ans = 0
            while x:
                ans = 10 * ans + x % 10
                x /= 10
            return ans

        def is_palindrome(x):
            return x == reverse(x)

        ans = 0

        # count odd length
        for k in xrange(MAGIC):
            s = str(k)  # Eg. s = '1234'
            t = s + s[-2::-1]  # t = '1234321'
            v = int(t) ** 2
            if v > R: break
            if v >= L and is_palindrome(v):
                ans += 1

        # count even length
        for k in xrange(MAGIC):
            s = str(k)  # Eg. s = '1234'
            t = s + s[::-1]  # t = '12344321'
            v = int(t) ** 2
            if v > R: break
            if v >= L and is_palindrome(v):
                ans += 1

        return ans
```

### 🐍 Python 2: 2 Approaches Explained 🔥 → Optimized Beats 100% — [`Solution0906_SuperPalindromes_Approach2.py`](./Solution0906_SuperPalindromes_Approach2.py)

#### 📝 Explanation

**Approach and Complexity Comparison**

| Approach | Time Complexity | Space Complexity |
|--------|-----------------|------------------|
| String Mirroring | $$O(√R · log R) ≈ O(10⁵ · log R)$$ |$$ O(1)$$ |
| Bitwise Construction $$(Beats$$ $$100\%)$$ | $$O(1)$$ in practice (bounded constant) | $$O(1)$$ |

---

**Intuition $$(String$$ $$Mirroring)$$**

A number is a **super-palindrome** if:
1. The number itself is a palindrome.
2. Its square root is also a palindrome.

Instead of checking every number in the range $$[L, R]$$, which is infeasible due to the large constraints, we reverse the thinking:
- Generate **palindromic square roots** directly.
- Square them.
- Check whether the square lies within $$[L, R]$$ and is also a palindrome.

The key observation is that the square root of the largest possible value $$10^{18}$$ is only $$10^9$$, and the number of palindromes below that bound is small enough to generate efficiently.

---

**Approach $$(String$$ $$Mirroring)$$**

1. Convert `left` and `right` to integers `L` and `R`.
2. Generate palindromic numbers by **constructing them from a prefix**:
   - **Odd-length palindromes**: mirror all digits except the last one.
   - **Even-length palindromes**: mirror all digits.
3. For each generated palindrome `p`:
   - Compute `p * p`.
   - Stop early if the square exceeds `R`.
   - If the square lies in `[L, R]` and is a palindrome, count it.
4. Return the total count.

This avoids iterating through the range and only explores valid palindrome candidates.

---

**Complexity $$(String$$ $$Mirroring)$$**

- Time Complexity: $$O(M * log R)$$
    - due to string construction and palindrome checks.
    - $M$ = maximum prefix length ($$~10^5$$).
- Space Complexity: `O(1)` excluding temporary strings.

---

**Code $$(String$$ $$Mirroring)$$**

---

**Intuition $$(Optimized$$ $$Bitwise$$ $$Construction$$ $$Version)$$**

The space of valid palindromic square roots is even smaller than it appears:
- Valid square roots only use digits `{0, 1, 2}`.
- The first and last digit must be `1` or `2` to avoid leading zeros.
- Any larger digits quickly make the square exceed the upper bound.

By constructing palindromes **digit by digit** using binary-like inner patterns, we can drastically prune the search space while still covering all valid candidates.

---

**Approach $$(Optimized$$ $$Bitwise$$ $$Construction$$ $$Version)$$**

1. Iterate over possible palindrome lengths (up to 9 digits).
2. Fix the first and last digit to `1` or `2`.
3. Generate inner digits using binary masks to keep values small.
4. Handle odd and even lengths separately by optionally inserting a middle digit.
5. Construct the palindromic root, square it, and:
   - Stop early if the square exceeds `R`.
   - Count it if it lies in `[L, R]` and is also a palindrome.
6. Accumulate the result across all valid constructions.

This approach aggressively prunes invalid roots and runs extremely fast even at the upper bounds.

---

**Complexity $$(Optimized$$ $$Bitwise$$ $$Construction$$ $$Version)$$**

- Time Complexity: $$Approximately$$ $$O(1)$$ in practice (bounded by a very small constant).
- Space Complexity: $$O(1)$$.

> ##### This version is optimal for tight time limits and large ranges.

---

**Code $$(Optimized$$ $$Bitwise$$ $$Construction$$ $$Version)$$**

---

_Explanation source: [original post](https://leetcode.com/problems/super-palindromes/solutions/7446659/)_

```python
class Solution0906_SuperPalindromes_Approach2:

    def isPalindrome(self, word: str) -> bool:
        return word == word[::-1]

    def superpalindromesInRange(self, left: str, right: str) -> int:
        L, R = int(left), int(right)
        MAGIC = 100000 # 10^5

        res = 0

        # odd length
        for num in range(MAGIC):
            s = str(num)
            t = s + s[-2::-1]
            v = int(t) ** 2
            if v > R:
                break
            if v >= L and self.isPalindrome(str(v)):
                res += 1

        # even length
        for num in range(MAGIC):
            s = str(num)
            t = s + s[::-1]
            v = int(t) ** 2
            if v > R:
                break
            if v >= L and self.isPalindrome(str(v)):
                res += 1

        return res
```

### 🐍 Python 3: Simple Enumeration Trick Must Know — [`Solution0906_SuperPalindromes_Approach3.py`](./Solution0906_SuperPalindromes_Approach3.py)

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

_Explanation source: [original post](https://leetcode.com/problems/super-palindromes/solutions/8329587/)_

```python
class Solution0906_SuperPalindromes_Approach3:
    def superpalindromesInRange(self, left: str, right: str) -> int:
        """

        we can build palindromes in very less time
        with very enumeration trick 

        """

        """

        build even and odd length palindromes seperately 

        """
        pal=[]
        left=int(left)
        right=int(right)
        count=0
        for i in range(1,10**5+1):
            val1=int(str(i)+str(i)[::-1])
            val2=int(str(i)+str(i)[-2::-1])
            sqval1=val1*val1
            sqval2=val2*val2
            if left<=sqval1<=right:
                ssqval1=str(sqval1)
                if ssqval1==ssqval1[::-1]:
                    count+=1
            if left<=sqval2<=right:
                ssqval2=str(sqval2)
                if ssqval2==ssqval2[::-1]:
                    count+=1
            if val2>right:
                break
        return count
```
