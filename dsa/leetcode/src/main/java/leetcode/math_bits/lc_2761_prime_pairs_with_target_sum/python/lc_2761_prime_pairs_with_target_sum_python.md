[← Back to Bit Manipulation & Math](../../README.md)

# 🧩 #2761 — Prime Pairs With Target Sum (Python)

## 📖 Problem Statement

You are given an integer `n`. We say that two integers `x` and `y` form a prime number pair if:

  * `1 <= x <= y <= n`
  * `x + y == n`
  * `x` and `y` are prime numbers



Return _the 2D sorted list of prime number pairs_ `[x_i, y_i]`. The list should be sorted in **increasing** order of `x_i`. If there are no prime number pairs at all, return _an empty array_.

**Note:** A prime number is a natural number greater than `1` with only two factors, itself and `1`.

**Example 1:**
    
    
    **Input:** n = 10
    **Output:** [[3,7],[5,5]]
    **Explanation:** In this example, there are two prime pairs that satisfy the criteria. 
    These pairs are [3,7] and [5,5], and we return them in the sorted order as described in the problem statement.
    

**Example 2:**
    
    
    **Input:** n = 2
    **Output:** []
    **Explanation:** We can show that there is no prime number pair that gives a sum of 2, so we return an empty array. 
    

**Constraints:**

  * `1 <= n <= 10^6`

---

## 🐍 Python Solutions

**Python tests:** [`Solution2761_PrimePairsWithTargetSum_Approach1_test.py`](../../../../../../test/python/math_bits/lc_2761_prime_pairs_with_target_sum/Solution2761_PrimePairsWithTargetSum_Approach1_test.py) · [`Solution2761_PrimePairsWithTargetSum_Approach2_test.py`](../../../../../../test/python/math_bits/lc_2761_prime_pairs_with_target_sum/Solution2761_PrimePairsWithTargetSum_Approach2_test.py)

### 🐍 Python 1: Prime pairs with target sum sol. in py — [`Solution2761_PrimePairsWithTargetSum_Approach1.py`](./Solution2761_PrimePairsWithTargetSum_Approach1.py)

```python
class Solution2761_PrimePairsWithTargetSum_Approach1:
    def findPrimePairs(self, n: int) -> List[List[int]]:
        prime = [True] * (n + 1)
        prime[0] = prime[1] = False

        for i in range(2, int(n**0.5) + 1):
            if prime[i]:
                for j in range(i * i, n + 1, i):
                    prime[j] = False

        res = []

        for i in range(2, n // 2 + 1):
            rem = n - i

            if prime[i] and prime[rem]:
                res.append([i, rem])

        return res
```

### 🐍 Python 2: Number Theory || Sieve OF Eratosthenes — [`Solution2761_PrimePairsWithTargetSum_Approach2.py`](./Solution2761_PrimePairsWithTargetSum_Approach2.py)

#### 📝 Explanation

**Intuition**

1️⃣ The problem asks for all prime pairs (p1, p2) such that p1 + p2 = n.
2️⃣ First, generate all primes ≤ n using Sieve of Eratosthenes.
3️⃣ Store them in a list.
4️⃣ Use a two-pointer approach (like 2Sum):
   - One pointer at the smallest prime.
   - One pointer at the largest prime.
   - If sum == n → record pair.
   - If sum > n → move right pointer left.
   - If sum < n → move left pointer right.
5️⃣ Continue until pointers meet.

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

1️⃣ Build prime array with sieve up to n.
2️⃣ Collect all primes ≤ n into a list.
3️⃣ Initialize two pointers: left = 0, right = last index.
4️⃣ While left ≤ right:
   - If primes[left] + primes[right] == n → add pair, move left++.
   - If sum > n → move right--.
   - If sum < n → move left++.
5️⃣ Return all collected pairs.

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity: O(n log log n) → sieve
+ O(k) → two-pointer scan (k = number of primes ≤ n)
≈ O(n log log n)

<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O(n) → prime array + list of primes

<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/prime-pairs-with-target-sum/solutions/8428898/)_

```python
class Solution2761_PrimePairsWithTargetSum_Approach2:
    def findPrimePairs(self, n):
        # sieve
        prime = [True] * (n+1)
        prime[0] = prime[1] = False
        for i in range(2, int(n**0.5)+1):
            if prime[i]:
                for j in range(i*i, n+1, i):
                    prime[j] = False

        primes = [i for i in range(2, n+1) if prime[i]]

        ans = []
        left, right = 0, len(primes)-1
        while right >= left:
            s = primes[left] + primes[right]
            if s == n:
                ans.append([primes[left], primes[right]])
                left += 1
            elif s > n:
                right -= 1
            else:
                left += 1
        return ans
```
