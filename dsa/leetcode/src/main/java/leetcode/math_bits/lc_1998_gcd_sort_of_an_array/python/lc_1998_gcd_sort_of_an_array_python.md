[← Back to Bit Manipulation & Math](../../README.md)

# 🧩 #1998 — GCD Sort of an Array (Python)

## 📖 Problem Statement

You are given an integer array `nums`, and you can perform the following operation **any** number of times on `nums`:

  * Swap the positions of two elements `nums[i]` and `nums[j]` if `gcd(nums[i], nums[j]) > 1` where `gcd(nums[i], nums[j])` is the **greatest common divisor** of `nums[i]` and `nums[j]`.



Return `true` _if it is possible to sort_`nums` _in**non-decreasing** order using the above swap method, or _`false` _otherwise._

**Example 1:**
    
    
    **Input:** nums = [7,21,3]
    **Output:** true
    **Explanation:** We can sort [7,21,3] by performing the following operations:
    - Swap 7 and 21 because gcd(7,21) = 7. nums = [_**21**_ ,_**7**_ ,3]
    - Swap 21 and 3 because gcd(21,3) = 3. nums = [_**3**_ ,7,_**21**_]
    

**Example 2:**
    
    
    **Input:** nums = [5,2,6,2]
    **Output:** false
    **Explanation:** It is impossible to sort the array because 5 cannot be swapped with any other element.
    

**Example 3:**
    
    
    **Input:** nums = [10,5,9,3,15]
    **Output:** true
    We can sort [10,5,9,3,15] by performing the following operations:
    - Swap 10 and 15 because gcd(10,15) = 5. nums = [_**15**_ ,5,9,3,_**10**_]
    - Swap 15 and 3 because gcd(15,3) = 3. nums = [_**3**_ ,5,9,_**15**_ ,10]
    - Swap 10 and 15 because gcd(10,15) = 5. nums = [3,5,9,_**10**_ ,_**15**_]
    

**Constraints:**

  * `1 <= nums.length <= 3 * 10^4`
  * `2 <= nums[i] <= 10^5`

---

## 🐍 Python Solutions

**Python tests:** [`Solution1998_GcdSortOfAnArray_Approach1_test.py`](../../../../../../test/python/math_bits/lc_1998_gcd_sort_of_an_array/Solution1998_GcdSortOfAnArray_Approach1_test.py) · [`Solution1998_GcdSortOfAnArray_Approach2_test.py`](../../../../../../test/python/math_bits/lc_1998_gcd_sort_of_an_array/Solution1998_GcdSortOfAnArray_Approach2_test.py) · [`Solution1998_GcdSortOfAnArray_Approach3_test.py`](../../../../../../test/python/math_bits/lc_1998_gcd_sort_of_an_array/Solution1998_GcdSortOfAnArray_Approach3_test.py)

### 🐍 Python 1: Python3 | Same Graph as LC952 | SPF Sieve + Union-Find | O(V log log V + n log n) — [`Solution1998_GcdSortOfAnArray_Approach1.py`](./Solution1998_GcdSortOfAnArray_Approach1.py)

#### 📝 Explanation

**Intuition**

Exactly the graph from [952](https://leetcode.com/problems/largest-component-size-by-common-factor/solutions/8505164/python3-sieve-spf-dsu-ov-log-log-v-n-log-o5u3/) — a swap is allowed iff `gcd > 1`, so hang every value on a node per prime factor and a clique collapses into a star. Only the question at the end differs.

**Approach**

- Swaps compose, so inside one connected component you can reach *any* rearrangement of its members. The array is sortable iff every element can reach the slot it needs.
- Non-decreasing order is unique as a sequence — even with duplicates, equal values are interchangeable — so there is exactly one target to compare against: `sorted(nums)`. Position `i` needs `nums[i]` and `sorted(nums)[i]` in the same component.
- Same sieve, same union-find, same unions as 952. Only the last line changes: `max(Counter(...))` becomes an `all(...)` over the two arrays zipped together.

**Complexity**

`V = max(nums)`

- Time: `O(V log log V + n log V + n log n)` — sieve, factorization, sort
- Space: `O(V + n)`

**Faster variant: array DSU over the value range**

Values are bounded by 10⁵, so the dict can go — index the parent array by the value itself and pay `O(V)` space for a much smaller constant factor. Three changes:

- Prime `p` no longer needs its own key. Node `p` doubles as "the value `p`" and "the prime `p`", which is harmless: a value equal to `p` is divisible by `p`, so those two would end up merged anyway.
- Dedupe with a `set` first, so repeated values are factorized once.
- Union by size keeps the trees flat enough that recursive path compression is safe.

Same asymptotics, smaller constant:

- Time: `O(V log log V + n log V + n log n)`
- Space: `O(V + n)`

The array indexing and the one-root-lookup-per-distinct-value cache are where the wall-clock win comes from.

_Explanation source: [original post](https://leetcode.com/problems/gcd-sort-of-an-array/solutions/8505232/)_

```python
class Solution1998_GcdSortOfAnArray_Approach1:
    def gcdSort(self, nums: List[int]) -> bool:
        M = max(nums) + 1
        spf = list(range(M))
        for i in range(2, isqrt(M) + 1):
            if spf[i] == i:
                for j in range(i * i, M, i):
                    if spf[j] == j:
                        spf[j] = i

        parent = {}

        def find(x):
            if x not in parent:
                parent[x] = x
            while parent[x] != x:
                parent[x] = parent[parent[x]]
                x = parent[x]
            return x

        def union(a, b):
            ra, rb = find(a), find(b)
            if ra != rb:
                parent[rb] = ra

        for v in nums:
            x = v
            while x > 1:
                union(v, -spf[x])
                x //= spf[x]

        return all(find(a) == find(b) for a, b in zip(nums, sorted(nums)))
```

### 🐍 Python 2: Union Find soln — [`Solution1998_GcdSortOfAnArray_Approach2.py`](./Solution1998_GcdSortOfAnArray_Approach2.py)

```python
class UnionFind:
    def __init__(self ,n):
        self.P = [i for i in range(n)]
        self.S = [1]*n

    def Find(self,node):
        if self.P[node] != node:
            self.P[node] = self.Find(self.P[node])
        return self.P[node]

    def Connected(self ,x ,y): return self.Find(x) == self.Find(y)

    def Union(self,x,y):
        pX, pY = self.Find(x) , self.Find(y)

        if pX != pY:
            if self.S[pX] < self.S[pY]:
                self.P[pX] = pY
                self.S[pY] += self.S[pX]
            else:
                self.P[pY] = pX
                self.S[pX] += self.S[pY]       

class Solution1998_GcdSortOfAnArray_Approach2:
    def gcdSort(self, A):

        G = UnionFind(max(A)+1)

        for num in A:
            n ,i = num, 2
            while i*i <= n:
                if not n%i:
                    G.Union(i,num)
                    while not n%i: n//=i
                i+=1
            if n > 1: G.Union(n, num)

        for a,b in zip(A,sorted(A)):
            if not G.Connected(a,b):return False
        return True
```

### 🐍 Python 3: ◈ Python ◈ Union-Find ◈ Linear Sieve ◈ Prime Factors ◈ Smallest-Prime-Factor ◈ Connected Components — [`Solution1998_GcdSortOfAnArray_Approach3.py`](./Solution1998_GcdSortOfAnArray_Approach3.py)

#### 📝 Explanation

**I. FORMALIZATION & PRELIMINARIES**

**Definitions**
* **Set $A$**: The input array `nums` of size $n$, where $A[i] \in \mathbb{Z}^+$.
* **Greatest Common Divisor ($\gcd$)**: For $x, y \in \mathbb{Z}^+$, $\gcd(x, y) = \max \{ d \in \mathbb{Z}^+ : d|x \land d|y \}$.
* **Relation $R$**: A binary relation on indices $i, j$ such that $i \sim j$ if $\gcd(A[i], A[j]) > 1$.
* **Transitive Closure $R^*$**: The smallest equivalence relation containing $R$. If $i \sim^* j$, then $A[i]$ and $A[j]$ can be swapped via a sequence of intermediate swaps.
* **Sorted State $S$**: Let $A'$ be the permutation of $A$ such that $A'[i] \le A'[i+1]$ for all $0 \le i < n-1$.

**Logical Mapping**
The problem seeks to verify the predicate:
$$\forall i \in \{0, \dots, n-1\}: (A[i] \neq A'[i]) \implies (A[i] \sim^* A'[i])$$
Where $\sim^*$ represents connectivity in a graph $G = (V, E)$ with $V = \{0, \dots, n-1\}$ and $E = \{(i, j) : \gcd(A[i], A[j]) > 1\}$.

---

**II. DISCOVERY & NATURAL ARGUMENT**

**Intuition Path**
The "swap if $\gcd > 1$" rule defines a connectivity problem. If two numbers share a prime factor, they are directly swappable. By the property of transitivity, if $a$ can swap with $b$, and $b$ can swap with $c$, then $a$ can effectively move to $c$'s position. Thus, any set of numbers belonging to the same **Connected Component** can be arbitrarily permuted into any relative order.

**The "Mother Problem"**
This is a specialization of **Permutation on Equivalence Classes**. In the general case, given a set of elements and a set of allowed transpositions, the set can reach a target permutation if and only if every element $x$ currently at position $i$ can reach its target position $j$ through a path of transpositions.

**Discovery Cues: The Common Pitfall**
A "bogus solution" would be to build an explicit adjacency matrix and run BFS/DFS. With $N=3 \times 10^4$, an $O(N^2)$ graph construction fails. We must use **Prime Factors as Bridge Nodes**. Instead of connecting every $A[i]$ and $A[j]$, we connect each $A[i]$ to its prime factors.

---

**III. HIERARCHICAL RIGOR**

* **Lemma 1**: $i \sim j$ if $\exists p \in \text{Primes}$ such that $p | A[i]$ and $p | A[j]$.
* **Lemma 2**: If $A[i]$ and $A'[i]$ are at the same index in the original and sorted arrays but $A[i] \neq A'[i]$, the swap is possible if and only if $A[i]$ and $A'[i]$ share a path through prime factors.
* **Theorem**: The array is sortable iff $\forall i, \text{Find}(A[i]) = \text{Find}(A'[i])$ in the DSU partitioned by prime factor connectivity.

---

_Explanation source: [original post](https://leetcode.com/problems/gcd-sort-of-an-array/solutions/8100336/)_

```python
# from atcoder.dsu import DSU
from functools import lru_cache
MAX_NUM = int(1e6)

class Solution1998_GcdSortOfAnArray_Approach3:
    def gcdSort(self, nums: List[int]) -> bool:
        N=len(nums)
        nums_sorted = list(sorted(nums))
        dsu = DSU(MAX_NUM+1)
        for ix,num in enumerate(nums):
            for pfactor in f_prime_factors(num):
                dsu.merge(pfactor,num)
        ok=True
        for num , num2swap in zip(nums,nums_sorted):
            if(not dsu.same(num,num2swap)):
                ok=False
                break
        return ok

@lru_cache(maxsize=None)
def f_lowest_prime_factor(N=MAX_NUM):
    """
    Reference: cp-algorithms.com/algebra/prime-sieve-linear.html
    """
    # lp[i] stores the Lowest Prime Factor of i.
    # pr stores the list of discovered prime numbers.
    lp = [0] * (N + 1)
    pr = []

    for i in range(2, N + 1):
        # If lp[i] is still 0, it means no smaller prime divided it. It is prime.
        if lp[i] == 0:
            lp[i] = i
            pr.append(i)

        # The Critical Inner Loop:
        # We multiply the current number 'i' by all known primes 'p'.
        for p in pr:
            # Prevent out-of-bounds array access
            if i * p > N:
                break

            # The lowest prime factor of (i * p) is strictly 'p'
            lp[i * p] = p

            # THE STRUCTURAL INVARIANT:
            # If 'p' is equal to the lowest prime factor of 'i', we must stop.
            # If we continue to a larger prime 'q', then the number (i * q) 
            # would have 'p' as its lowest prime factor, not 'q'.
            # Breaking here guarantees every composite is visited exactly once.
            if p == lp[i]:
                break
    return lp,pr

@lru_cache(maxsize=None)
def f_prime_factors(num,N=MAX_NUM):
    """Use precomputed lowest prime factor upto N to return the prime factors of number - num"""
    lp, _pr = f_lowest_prime_factor(N)
    factors = []
    while num > 1:
        p = lp[num]
        factors.append(p)
        # Strip all occurrences of this prime to avoid duplicates
        while num % p == 0:
            num //= p
    return factors
```
