[← Back to Dynamic Programming](../../README.md)

# 🧩 #1735 — Count Ways to Make Array With Product (Python)

## 📖 Problem Statement

You are given a 2D integer array, `queries`. For each `queries[i]`, where `queries[i] = [n_i, k_i]`, find the number of different ways you can place positive integers into an array of size `n_i` such that the product of the integers is `k_i`. As the number of ways may be too large, the answer to the `i^th` query is the number of ways **modulo** `10^9 + 7`.

Return _an integer array_`answer` _where_`answer.length == queries.length` _, and_`answer[i]`_is the answer to the_`i^th` _query._

**Example 1:**
    
    
    **Input:** queries = [[2,6],[5,1],[73,660]]
    **Output:** [4,1,50734910]
    **Explanation:** Each query is independent.
    [2,6]: There are 4 ways to fill an array of size 2 that multiply to 6: [1,6], [2,3], [3,2], [6,1].
    [5,1]: There is 1 way to fill an array of size 5 that multiply to 1: [1,1,1,1,1].
    [73,660]: There are 1050734917 ways to fill an array of size 73 that multiply to 660. 1050734917 modulo 10^9 + 7 = 50734910.
    

**Example 2:**
    
    
    **Input:** queries = [[1,1],[2,2],[3,3],[4,4],[5,5]]
    **Output:** [1,2,3,10,5]
    

**Constraints:**

  * `1 <= queries.length <= 10^4 `
  * `1 <= n_i, k_i <= 10^4`

---

## 🐍 Python Solutions

**Python tests:** [`Solution1735_CountWaysToMakeArrayWithProduct_Approach1_test.py`](../../../../../../test/python/dp/lc_1735_count_ways_to_make_array_with_product/Solution1735_CountWaysToMakeArrayWithProduct_Approach1_test.py) · [`Solution1735_CountWaysToMakeArrayWithProduct_Approach2_test.py`](../../../../../../test/python/dp/lc_1735_count_ways_to_make_array_with_product/Solution1735_CountWaysToMakeArrayWithProduct_Approach2_test.py) · [`Solution1735_CountWaysToMakeArrayWithProduct_Approach3_test.py`](../../../../../../test/python/dp/lc_1735_count_ways_to_make_array_with_product/Solution1735_CountWaysToMakeArrayWithProduct_Approach3_test.py)

### 🐍 Python 1: Stars and bars — [`Solution1735_CountWaysToMakeArrayWithProduct_Approach1.py`](./Solution1735_CountWaysToMakeArrayWithProduct_Approach1.py)

#### 📝 Explanation

**Intuition**

For each prime factor, it's exponent is `c`, we need to pose the number of `c` of this prime into `n` positions.

This is the **stars and bars** problem.
- Stars represent the identical items (e.g. exponents or balls).
- Bars separate the items into different groups (e.g. boxes or array positions).

Imagine you lay out all c stars in a line. You need n - 1 bars to divide them into n groups.
For example:
k = 5, n = 3
You need to arrange ***** (5 stars) and || (2 bars)
> Any arrangement like **|*|** means:
First box gets 2
Second gets 1
Third gets 2

The total number of unique arrangements of 5 stars and 2 bars is: `comb(5 + 2, 2) == comb(5 + 3 - 1, 3 - 1) => comb(c + n - 1, n - 1)`

_Explanation source: [original post](https://leetcode.com/problems/count-ways-to-make-array-with-product/solutions/6981128/)_

```python
class Solution1735_CountWaysToMakeArrayWithProduct_Approach1:
    def waysToFillArray(self, queries: List[List[int]]) -> List[int]:
        def primes(n):
            ret = []
            p = 2
            while p * p <= n:
                while n % p == 0:
                    ret.append(p)
                    n //= p
                p += 1
            if n != 1:
                ret.append(n)
            return ret

        ans = []
        for q in queries:
            a = 1
            prime_count = collections.Counter(primes(q[1]))
            for p, c in prime_count.items():
                a *= math.comb(q[0] + c - 1, q[0] - 1)
            ans.append(a % (10 ** 9 + 7))
        return ans
```

### 🐍 Python 2: Python || math || Simple Solution — [`Solution1735_CountWaysToMakeArrayWithProduct_Approach2.py`](./Solution1735_CountWaysToMakeArrayWithProduct_Approach2.py)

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

_Explanation source: [original post](https://leetcode.com/problems/count-ways-to-make-array-with-product/solutions/6815116/)_

```python
class Solution1735_CountWaysToMakeArrayWithProduct_Approach2:
    def waysToFillArray(self, queries: List[List[int]]) -> List[int]:

        md = (10 ** 9) + 7
        def sieve(n):
            if n < 2:
                return []

            prime = [True] * (n + 1)
            prime[0] = prime[1] = False

            p = 2
            while p * p <= n:
                if prime[p]:
                    for i in range(p * p, n + 1, p):
                        prime[i] = False
                p += 1

            return [i for i, is_prime in enumerate(prime) if is_prime]

        mx = -math.inf
        for i in queries:
            mx = max(mx, i[1])

        primes = sieve(mx)

        @cache
        def hel1(n):
            ans = []
            for i in primes:
                if i > n:
                    break
                hold = 0
                while n % i == 0:
                    hold += 1
                    n //= i
                if hold != 0:
                    ans.append(hold)
            return ans

        l = len(queries)
        ans = [1] * l
        for i, j in enumerate(queries):
            [a, b] = j
            prod = 1
            for k in hel1(b):
                prod = (prod * math.comb(a + k - 1, k)) % md
            ans[i] = prod
        return ans
```

### 🐍 Python 3: Python Solution — [`Solution1735_CountWaysToMakeArrayWithProduct_Approach3.py`](./Solution1735_CountWaysToMakeArrayWithProduct_Approach3.py)

```python
class Solution1735_CountWaysToMakeArrayWithProduct_Approach3:
    def waysToFillArray(self, queries: List[List[int]]) -> List[int]:

        MOD = 10 ** 9 + 7

        def smallest_prime_factors():
            N = max(n for _, n in queries) 
            spf = [0] * (N + 1)

            for i in range(2, N + 1):
                if spf[i] == 0:
                    spf[i] = i
                    for j in range(i * i, N + 1, i):
                        if spf[j] == 0:
                            spf[j] = i

            return spf

        spf = smallest_prime_factors()

        def prime_factorization_powers(n):
            primes_and_powers = defaultdict(int)

            while n > 1:
                primes_and_powers[spf[n]] += 1
                n //= spf[n]

            return primes_and_powers.values()

        answer = []
        for n, k in queries:
            powers = prime_factorization_powers(k)
            answer.append(1)
            for power in powers:
                answer[-1] = (answer[-1] * comb(power + n - 1, n - 1)) % MOD

        return answer
```
