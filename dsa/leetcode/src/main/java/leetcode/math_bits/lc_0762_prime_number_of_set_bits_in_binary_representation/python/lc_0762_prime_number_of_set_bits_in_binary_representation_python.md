[← Back to Bit Manipulation & Math](../../README.md)

# 🧩 #762 — Prime Number of Set Bits in Binary Representation (Python)

## 📖 Problem Statement

Given two integers `left` and `right`, return _the**count** of numbers in the **inclusive** range _`[left, right]`_having a**prime number of set bits** in their binary representation_.

Recall that the **number of set bits** an integer has is the number of `1`'s present when written in binary.

  * For example, `21` written in binary is `10101`, which has `3` set bits.



**Example 1:**
    
    
    **Input:** left = 6, right = 10
    **Output:** 4
    **Explanation:**
    6  -> 110 (2 set bits, 2 is prime)
    7  -> 111 (3 set bits, 3 is prime)
    8  -> 1000 (1 set bit, 1 is not prime)
    9  -> 1001 (2 set bits, 2 is prime)
    10 -> 1010 (2 set bits, 2 is prime)
    4 numbers have a prime number of set bits.
    

**Example 2:**
    
    
    **Input:** left = 10, right = 15
    **Output:** 5
    **Explanation:**
    10 -> 1010 (2 set bits, 2 is prime)
    11 -> 1011 (3 set bits, 3 is prime)
    12 -> 1100 (2 set bits, 2 is prime)
    13 -> 1101 (3 set bits, 3 is prime)
    14 -> 1110 (3 set bits, 3 is prime)
    15 -> 1111 (4 set bits, 4 is not prime)
    5 numbers have a prime number of set bits.
    

**Constraints:**

  * `1 <= left <= right <= 10^6`
  * `0 <= right - left <= 10^4`

---

## 🐍 Python Solutions

**Python tests:** [`Solution0762_PrimeNumberOfSetBitsInBinaryRepresentation_Approach1_test.py`](../../../../../../test/python/math_bits/lc_0762_prime_number_of_set_bits_in_binary_representation/Solution0762_PrimeNumberOfSetBitsInBinaryRepresentation_Approach1_test.py) · [`Solution0762_PrimeNumberOfSetBitsInBinaryRepresentation_Approach2_test.py`](../../../../../../test/python/math_bits/lc_0762_prime_number_of_set_bits_in_binary_representation/Solution0762_PrimeNumberOfSetBitsInBinaryRepresentation_Approach2_test.py) · [`Solution0762_PrimeNumberOfSetBitsInBinaryRepresentation_Approach3_test.py`](../../../../../../test/python/math_bits/lc_0762_prime_number_of_set_bits_in_binary_representation/Solution0762_PrimeNumberOfSetBitsInBinaryRepresentation_Approach3_test.py)

### 🐍 Python 1: Bits count vs Pascal triangle->1 liner mask|beats 100% — [`Solution0762_PrimeNumberOfSetBitsInBinaryRepresentation_Approach1.py`](./Solution0762_PrimeNumberOfSetBitsInBinaryRepresentation_Approach1.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
Done long ago.

Bits counting  is very intuitive to solve this question and just uses built-in function. The hard way is to use the follolwing  combinatorial formula
**Theorem $#\{x <N|bit\_count(x)=k\} =\sum_{i=0}^k C(p[i], k-i)$**

where $p[i]$=position for i-th 1 (MSB) in N's binary expression.

***Sketch for Proof*** The idea is to construct an $x<N$ with k bits set. Suppose that the most sigificant i bits of $x$ has the same as the most sigificant i bits of $N$. There are still (k-i) bit positions to choose among $0,1,\cdots, p[i]-1$.

The combinatorial numbers $C(N,k)$ are computed by Pascal's traingle, i.e.
$
C(N, k)=C(N-1, k-1)+C(N-1, k)
$ for $N\geq k.$
[LC 118. Please turn on English subtitles if necessary]
**Approach**

<!-- Describe your approach to solving the problem. -->
The question asks the how many numbers $x\in [left, right]$ for which bit_count(x) is a prime.

Since the constraints

are so small, a list of primes below 20 is enough, and the bit-length is not greater than 20. Pascal traingle needs just a small memory need!

Some functions are written:

Add Python 1-liner.
**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
easy Bits counting method: $O(n\log n)$
hard Combinatorial Formula method $O(\log^2 n)$
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
$O(\log n)$ vs $O(\log^2 n)$
**Hard approach using combinatorial formula beats 100% runtime 0 ms**

**easy approach beats 100% runtime 0 ms**

**bitmask C++|0ms**

**Python 1-liner using bitmask**

_Explanation source: [original post](https://leetcode.com/problems/prime-number-of-set-bits-in-binary-representation/solutions/7595294/)_

```python
class Solution0762_PrimeNumberOfSetBitsInBinaryRepresentation_Approach1:
    def countPrimeSetBits(self, left: int, right: int) -> int:
        return sum((1<<x.bit_count())&((1<<2)|(1<<3)|(1<<5)|(1<<7)|(1<<11)|(1<<13)|(1<<17)|(1<<19))>0 for x in range(left, right+1) )
```

### 🐍 Python 2: 🌟 3ms | Beats 72.17% 👏 || Easy Approach and Step-by-Step Breakdown 💯🔥 — [`Solution0762_PrimeNumberOfSetBitsInBinaryRepresentation_Approach2.py`](./Solution0762_PrimeNumberOfSetBitsInBinaryRepresentation_Approach2.py)

#### 📝 Explanation

**🌟 Daily LeetCode Solutions + Explanation : [Join Now](https://t.me/code_with_aarzoo)**

---

---

**Approach**

Here is how I solved it step by step:

1. I created a set of small prime numbers (only up to 20).
2. I initialized a counter `ans = 0`.
3. I looped from `left` to `right`.
4. For each number:

   * I counted its set bits.
   * If the count is present in my prime set, I incremented `ans`.
5. Finally, I returned `ans`.

To count set bits efficiently:

* In C++ I used `__builtin_popcount()`
* In Java I used `Integer.bitCount()`
* In Python I used `bin(x).count('1')`
* In JavaScript I converted to binary string
* In Go I used `bits.OnesCount()`

Since the range difference is at most `10^4`, this is very efficient.

---

_Explanation source: [original post](https://leetcode.com/problems/prime-number-of-set-bits-in-binary-representation/solutions/7595630/)_

```python
class Solution0762_PrimeNumberOfSetBitsInBinaryRepresentation_Approach2:
    def countPrimeSetBits(self, left: int, right: int) -> int:
        primes = {2,3,5,7,11,13,17,19}

        ans = 0

        for num in range(left, right + 1):
            set_bits = bin(num).count('1')

            if set_bits in primes:
                ans += 1

        return ans
```

### 🐍 Python 3: Iterative Solution | Beginner Friendly | 100% beat — [`Solution0762_PrimeNumberOfSetBitsInBinaryRepresentation_Approach3.py`](./Solution0762_PrimeNumberOfSetBitsInBinaryRepresentation_Approach3.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
- We are given a range [left, right].

- For every number in this range:

    - Convert it to binary.

    - Count how many 1s are present (set bits).

    - Check if that count is a prime number.

    - If yes → increase answer.
**Approach**

<!-- Describe your approach to solving the problem. -->
Step 1:  Loop from left to right.

Step 2:  Count number of set bits in each number.

Step 3: If set bits ∈ {2,3,5,7,11,13,17,19}
→ increment answer.

Step 4: Return answer.
**Complexity**

- Time complexity : **O(n<sup>2</sup>)**
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity : **O(1)**
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/prime-number-of-set-bits-in-binary-representation/solutions/7595411/)_

```python
class Solution0762_PrimeNumberOfSetBitsInBinaryRepresentation_Approach3:   
    def countSetBits(self, n):
        count = 0
        while n > 0:
            rem = n % 2
            count += rem
            n //= 2
        return count

    def isPrime(self, n):
        if n <= 1:
            return False
        i = 2
        while i * i <= n:
            if n % i == 0:
                return False
            i += 1

        return True

    def countPrimeSetBits(self, left: int, right: int) -> int:
        count = 0
        for i in range(left, right + 1):
            num = self.countSetBits(i)
            if self.isPrime(num):
                count += 1

        return count
```
