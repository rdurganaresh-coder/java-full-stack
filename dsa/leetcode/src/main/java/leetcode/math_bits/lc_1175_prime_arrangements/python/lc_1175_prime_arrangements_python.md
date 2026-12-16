[← Back to Bit Manipulation & Math](../../README.md)

# 🧩 #1175 — Prime Arrangements (Python)

## 📖 Problem Statement

Return the number of permutations of 1 to `n` so that prime numbers are at prime indices (1-indexed.)

_(Recall that an integer is prime if and only if it is greater than 1, and cannot be written as a product of two positive integers both smaller than it.)_

Since the answer may be large, return the answer **modulo`10^9 + 7`**.

**Example 1:**
    
    
    **Input:** n = 5
    **Output:** 12
    **Explanation:** For example [1,2,5,4,3] is a valid permutation, but [5,2,3,4,1] is not because the prime number 5 is at index 1.
    

**Example 2:**
    
    
    **Input:** n = 100
    **Output:** 682289015
    

**Constraints:**

  * `1 <= n <= 100`

---

## 🐍 Python Solutions

**Python tests:** [`Solution1175_PrimeArrangements_Approach1_test.py`](../../../../../../test/python/math_bits/lc_1175_prime_arrangements/Solution1175_PrimeArrangements_Approach1_test.py) · [`Solution1175_PrimeArrangements_Approach2_test.py`](../../../../../../test/python/math_bits/lc_1175_prime_arrangements/Solution1175_PrimeArrangements_Approach2_test.py) · [`Solution1175_PrimeArrangements_Approach3_test.py`](../../../../../../test/python/math_bits/lc_1175_prime_arrangements/Solution1175_PrimeArrangements_Approach3_test.py)

### 🐍 Python 1: Ever Tried Sieve :) — [`Solution1175_PrimeArrangements_Approach1.py`](./Solution1175_PrimeArrangements_Approach1.py)

```python
class Solution1175_PrimeArrangements_Approach1:
    def numPrimeArrangements(self, n: int) -> int:
        mod = 10 ** 9 + 7
        # SIEVE METHOD 
        is_prime = [True] * (n+1)
        is_prime[0] = False
        is_prime[1] = False

        for i in range(2, int(n ** 0.5) + 1):
            if is_prime[i]:
                for j in range(i * i, n + 1, i):
                    is_prime[j] = False

        p = 0
        for i in range(1, n +1):
            if is_prime[i]:
                p += 1

        def fact(num):
            answer = 1
            for i in range(2, num+1):
                answer = (answer * i) % mod
            return answer


        final = fact(p) * fact(n-p) # formulae for calculating mod 
        return final % mod
```

### 🐍 Python 2: easy python solution — [`Solution1175_PrimeArrangements_Approach2.py`](./Solution1175_PrimeArrangements_Approach2.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity:O(n log n)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:O(n)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/prime-arrangements/solutions/6923357/)_

```python
class Solution1175_PrimeArrangements_Approach2:
    def numPrimeArrangements(self, n: int) -> int:
        prime=[True]*(n+1)
        prime[0]=prime[1]=False
        for i in range(2,int(n**0.5)+1):
            if prime[i]==True:
                for j in range(i*i,n+1,i):
                    prime[j]=False

        p=sum(prime)
        fact=[1]*(n+1)
        for i in range(1,n+1):
            fact[i]=fact[i-1]*i%(10**9+7)
        return (fact[p]*fact[n-p])%(10**9+7)
```

### 🐍 Python 3: 🧠 Prime Arrangements | ⚡ Beats 100% | 🕒 O(n) Time | 🧩 Clean & Simple Solution — [`Solution1175_PrimeArrangements_Approach3.py`](./Solution1175_PrimeArrangements_Approach3.py)

#### 📝 Explanation

**🧠 Intuition**

To count how many ways to arrange numbers from `1` to `n` such that primes are only placed in prime positions and non-primes in non-prime positions, observe that the positions themselves don't matter, only the count of primes and non-primes up to `n` matters.

Each of the prime numbers can be placed in any of the prime slots, and the same for non-primes. So the number of valid permutations is:

**`prime_count! * (n - prime_count)!`**

**🧩 Approach**

We predefine all prime numbers ≤ 100 (since constraints are `n ≤ 100`), and count how many primes are ≤ `n`. Then we use Python's `math.factorial` to compute the factorial of the prime count and the remaining count.

Finally, return the product modulo `10^9 + 7`.

**⚡ Complexity**

- Time complexity:
  $$O(n)$$ — iterating through numbers from 2 to `n` to count primes.

- Space complexity:
  $$O(1)$$ — we use a fixed list of primes and a constant amount of additional space.

**If you found this helpful, don't forget to ⬆️ Upvote and ❤️ Like the solution! 😊 Happy coding! 🚀**

_Explanation source: [original post](https://leetcode.com/problems/prime-arrangements/solutions/6880519/)_

```python
class Solution1175_PrimeArrangements_Approach3:
    def numPrimeArrangements(self, n: int) -> int:
        p = [2, 3, 5, 7, 11, 13, 17, 19, 23, 29,
          31, 37, 41, 43, 47, 53, 59, 61, 67,
          71, 73, 79, 83, 89, 97]
        primes = [x for x in range(2, n + 1) if x in p]
        #print(len(primes))
        return (factorial(len(primes)) * factorial(n - len(primes))) % int(1e9 + 7)
```
