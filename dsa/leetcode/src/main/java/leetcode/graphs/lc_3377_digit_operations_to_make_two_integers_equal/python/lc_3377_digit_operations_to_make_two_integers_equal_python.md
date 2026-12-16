[← Back to Graphs & Shortest Path](../../README.md)

# 🧩 #3377 — Digit Operations to Make Two Integers Equal (Python)

## 📖 Problem Statement

You are given two integers `n` and `m` that consist of the **same** number of digits.

You can perform the following operations **any** number of times:

  * Choose **any** digit from `n` that is not 9 and **increase** it by 1.
  * Choose **any** digit from `n` that is not 0 and **decrease** it by 1.



The integer `n` must not be a prime number at any point, including its original value and after each operation.

The cost of a transformation is the sum of **all** values that `n` takes throughout the operations performed.

Return the **minimum** cost to transform `n` into `m`. If it is impossible, return -1.

**Example 1:**

**Input:** n = 10, m = 12

**Output:** 85

**Explanation:**

We perform the following operations:

  * Increase the first digit, now `n = _**2**_ 0`.
  * Increase the second digit, now `n = 2** _1_**`.
  * Increase the second digit, now `n = 2** _2_**`.
  * Decrease the first digit, now `n = **_1_** 2`.



**Example 2:**

**Input:** n = 4, m = 8

**Output:** -1

**Explanation:**

It is impossible to make `n` equal to `m`.

**Example 3:**

**Input:** n = 6, m = 2

**Output:** -1

**Explanation:**

Since 2 is already a prime, we can't make `n` equal to `m`.

**Constraints:**

  * `1 <= n, m < 10^4`
  * `n` and `m` consist of the same number of digits.

---

## 🐍 Python Solutions

**Python tests:** [`Solution3377_DigitOperationsToMakeTwoIntegersEqual_Approach1_test.py`](../../../../../../test/python/graphs/lc_3377_digit_operations_to_make_two_integers_equal/Solution3377_DigitOperationsToMakeTwoIntegersEqual_Approach1_test.py) · [`Solution3377_DigitOperationsToMakeTwoIntegersEqual_Approach2_test.py`](../../../../../../test/python/graphs/lc_3377_digit_operations_to_make_two_integers_equal/Solution3377_DigitOperationsToMakeTwoIntegersEqual_Approach2_test.py)

### 🐍 Python 1: Sieve of Eratosthenes + dijkstra + math — [`Solution3377_DigitOperationsToMakeTwoIntegersEqual_Approach1.py`](./Solution3377_DigitOperationsToMakeTwoIntegersEqual_Approach1.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->
Build primery numbers. This uses the Sieve of Eratosthenes, which has a well-known time complexity of O(N log log N)

**Complexity**

- Time complexity:
- Build Primes: O(N log log N)
- Dijkstra with Variations: O(V * L * log V)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O(10^L)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/digit-operations-to-make-two-integers-equal/solutions/6725819/)_

```python
class Solution3377_DigitOperationsToMakeTwoIntegersEqual_Approach1:
    def minOperations(self, n: int, m: int) -> int:
        def build_prime(n):
            N = 10**int(math.log10(n)+1)
            tmp, primes = [True] * N, []
            for num in range(2, N-1):
                if tmp[num] == False: continue
                primes.append(num)
                t_num = num * num
                while t_num < N:
                    tmp[t_num] = False
                    t_num += num
            return primes

        def variations(num):
            variants = []
            s = str(num)
            for i in range(len(s)):
                c_n = int(s[i])
                if c_n < 9: variants.append(int(s[:i]+str(c_n+1)+s[i+1:]))
                if c_n > 0: variants.append(int(s[:i]+str(c_n-1)+s[i+1:]))
            return variants


        primes = set(build_prime(max(n, m)))

        # input validation if one of them is prime
        if n in primes or m in primes: return -1

        distance = [math.inf] * int(math.pow(10, int(math.log10(max(n,m))+1)))
        heap = [(n, n)]
        while heap:
            total, num = heapq.heappop(heap)
            # num is prime
            if num in primes: continue
            if total >= distance[num]: continue
            # solution is founded
            if num == m: return total
            distance[num] = total
            for n_num in variations(num): heapq.heappush(heap, (total+n_num, n_num))


        return -1
```

### 🐍 Python 2: IS THIS THE LONGEST MEDIUM ON LC? WTF — [`Solution3377_DigitOperationsToMakeTwoIntegersEqual_Approach2.py`](./Solution3377_DigitOperationsToMakeTwoIntegersEqual_Approach2.py)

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

_Explanation source: [original post](https://leetcode.com/problems/digit-operations-to-make-two-integers-equal/solutions/8524293/)_

```python
class Solution3377_DigitOperationsToMakeTwoIntegersEqual_Approach2:
    def minOperations(self, n: int, m: int) -> int:

        def prime(num):
            if num < 2:
                return False
            if num % 2 == 0:
                return num == 2
            if num % 3 == 0:
                return num == 3
            i = 5
            while i * i <= num:
                if num % i == 0 or num % (i + 2) == 0:
                    return False
                i += 6
            return True

        if prime(n) or prime(m):
            return -1

        if n == m:
            return n

        def digits(num):
            d = []
            while num:
                d.append(num % 10)
                num //= 10
            d = d[::-1]
            return d

        d_n = digits(n)
        d_m = digits(m)
        len_d = len(d_n)
        l = 10 ** (len_d - 1)
        r = (10 ** len_d) - 1
        adjl = {}

        def make_adjl( adjl , d_n , l , r ):
            num = int("".join( map( str , d_n ) ))
            if num in adjl:
                return
            adjl[num] = {}
            for i in range(len(d_n)):
                value = d_n[i]
                if value:
                    d_n[i] = value - 1
                    new_num = int("".join( map( str , d_n ) ))
                    if not prime(new_num):
                        if new_num >= l:
                            adjl[num][new_num] = new_num
                            make_adjl( adjl , d_n , l , r )
                d_n[i] = value
                if value != 9:
                    d_n[i] = value + 1
                    new_num = int("".join( map( str , d_n ) ))
                    if not prime(new_num):
                        if new_num <= r:
                            adjl[num][new_num] = new_num
                            make_adjl( adjl , d_n , l , r )
                d_n[i] = value

        make_adjl( adjl , d_n , l , r )

        heap = [ (n , n) ]
        visited = [ 0 ] * (r - l + 1)
        distance_nodes = { i : float('inf') for i in range(l , r + 1) }
        distance_nodes[n] = n

        while heap:
            weight , node = heapq.heappop( heap )

            if visited[node - l]:
                continue
            visited[node - l] = 1

            if node == m:
                return weight

            if node in adjl:
                for next_node , next_weight in adjl[node].items():
                    if not visited[next_node - l] and distance_nodes[node] + adjl[node][next_node] < distance_nodes[next_node]:
                        distance_nodes[next_node] = distance_nodes[node] + adjl[node][next_node]
                        heapq.heappush( heap , ( weight + next_weight , next_node ) )

        return -1
```
