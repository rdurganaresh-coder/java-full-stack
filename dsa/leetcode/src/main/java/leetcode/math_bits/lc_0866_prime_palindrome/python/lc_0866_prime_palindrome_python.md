[← Back to Bit Manipulation & Math](../../README.md)

# 🧩 #866 — Prime Palindrome (Python)

## 📖 Problem Statement

Given an integer n, return _the smallest**prime palindrome** greater than or equal to _`n`.

An integer is **prime** if it has exactly two divisors: `1` and itself. Note that `1` is not a prime number.

  * For example, `2`, `3`, `5`, `7`, `11`, and `13` are all primes.



An integer is a **palindrome** if it reads the same from left to right as it does from right to left.

  * For example, `101` and `12321` are palindromes.



The test cases are generated so that the answer always exists and is in the range `[2, 2 * 10^8]`.

**Example 1:**
    
    
    **Input:** n = 6
    **Output:** 7
    

**Example 2:**
    
    
    **Input:** n = 8
    **Output:** 11
    

**Example 3:**
    
    
    **Input:** n = 13
    **Output:** 101
    

**Constraints:**

  * `1 <= n <= 10^8`

---

## 🐍 Python Solutions

**Python tests:** [`Solution0866_PrimePalindrome_Approach1_test.py`](../../../../../../test/python/math_bits/lc_0866_prime_palindrome/Solution0866_PrimePalindrome_Approach1_test.py) · [`Solution0866_PrimePalindrome_Approach2_test.py`](../../../../../../test/python/math_bits/lc_0866_prime_palindrome/Solution0866_PrimePalindrome_Approach2_test.py) · [`Solution0866_PrimePalindrome_Approach3_test.py`](../../../../../../test/python/math_bits/lc_0866_prime_palindrome/Solution0866_PrimePalindrome_Approach3_test.py)

### 🐍 Python 1: easy python solution — [`Solution0866_PrimePalindrome_Approach1.py`](./Solution0866_PrimePalindrome_Approach1.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity:O(m*n)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:O(1)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/prime-palindrome/solutions/6925660/)_

```python
class Solution0866_PrimePalindrome_Approach1:
    def primePalindrome(self, n: int) -> int:

        def is_palindrome(x):
            return str(x) == str(x)[::-1]

        def is_prime(x):
            if x < 2:
                return False
            for i in range(2, int(x ** 0.5) + 1):
                if x % i == 0:
                    return False
            return True

        while True:
            if is_palindrome(n) and is_prime(n):
                return n
            n += 1
            if 10**7 < n < 10**8:
                n = 10**8
```

### 🐍 Python 2: Easiest Explanation || Number Theory + Divisibility by 11 — [`Solution0866_PrimePalindrome_Approach2.py`](./Solution0866_PrimePalindrome_Approach2.py)

#### 📝 Explanation

**Intuition**

1️⃣ We need the smallest prime palindrome ≥ n.
2️⃣ Observation: All even-length palindromes are divisible by 11 (except 11 itself).
   → So only odd-length palindromes need to be checked.
3️⃣ Generate palindromes by mirroring the first half (excluding last digit).
4️⃣ For each palindrome ≥ n, check primality.
5️⃣ The first prime palindrome found is the answer.

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

1️⃣ Handle small base cases directly (n ≤ 11).
2️⃣ Use makePalindrome(i) to generate odd-length palindromes.
   - Convert i to string.
   - Remove last digit, reverse, and append → odd-length palindrome.
3️⃣ For each palindrome ≥ n, check primality using isPrime().
4️⃣ Return the first valid prime palindrome.

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity: O(√p) per primality check, where p is the palindrome value.
Overall ≈ O(k√p) until the answer is found.

<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O(log p) → string storage for palindrome generation

<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/prime-palindrome/solutions/8433905/)_

```python
class Solution0866_PrimePalindrome_Approach2:
    def isPrime(self, num):
        if num == 1:
            return False
        i = 2
        while i * i <= num:
            if num % i == 0:
                return False
            i += 1
        return True

    def makePalindrome(self, num):
        s = str(num)
        ans = s + s[:-1][::-1]
        return int(ans)

    def primePalindrome(self, n):
        if n <= 2: return 2
        elif n <= 3: return 3
        elif n <= 5: return 5
        elif n <= 7: return 7
        elif n <= 11: return 11

        i = 1
        while True:
            palin = self.makePalindrome(i)
            if palin >= n and self.isPrime(palin):
                return palin
            i += 1
```

### 🐍 Python 3: Simple solution — [`Solution0866_PrimePalindrome_Approach3.py`](./Solution0866_PrimePalindrome_Approach3.py)

```python
class Solution0866_PrimePalindrome_Approach3:
    def primePalindrome(self, n: int) -> int:
        def is_prime(num: int) -> bool:
            if num < 2:
                return False
            if num % 2 == 0:
                return num == 2
            for i in range(3, int(num**0.5) + 1, 2):
                if num % i == 0:
                    return False
            return True

        if 8 <= n <= 11:
            return 11

        while True:
            s = str(n)
            if len(s) % 2 == 0 and n > 11:
                n = 10 ** len(s) + 1
                continue
            if s == s[::-1] and is_prime(n):
                return n
            n += 1
            if n > 2 and n % 2 == 0:
                n += 1
```
