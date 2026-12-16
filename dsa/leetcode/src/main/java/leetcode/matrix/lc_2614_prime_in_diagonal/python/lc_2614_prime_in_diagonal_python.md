[← Back to Matrices & Grids](../../README.md)

# 🧩 #2614 — Prime In Diagonal (Python)

## 📖 Problem Statement

You are given a 0-indexed two-dimensional integer array `nums`.

Return _the largest**prime** number that lies on at least one of the **diagonals** of _`nums`. In case, no prime is present on any of the diagonals, return _0._

Note that:

  * An integer is **prime** if it is greater than `1` and has no positive integer divisors other than `1` and itself.
  * An integer `val` is on one of the **diagonals** of `nums` if there exists an integer `i` for which `nums[i][i] = val` or an `i` for which `nums[i][nums.length - i - 1] = val`.



![](../java/images/lc_2614_prime_in_diagonal_img1.png)

In the above diagram, one diagonal is **[1,5,9]** and another diagonal is**[3,5,7]**.

**Example 1:**
    
    
    **Input:** nums = [[1,2,3],[5,6,7],[9,10,11]]
    **Output:** 11
    **Explanation:** The numbers 1, 3, 6, 9, and 11 are the only numbers present on at least one of the diagonals. Since 11 is the largest prime, we return 11.
    

**Example 2:**
    
    
    **Input:** nums = [[1,2,3],[5,17,7],[9,11,10]]
    **Output:** 17
    **Explanation:** The numbers 1, 3, 9, 10, and 17 are all present on at least one of the diagonals. 17 is the largest prime, so we return 17.
    

**Constraints:**

  * `1 <= nums.length <= 300`
  * `nums.length == nums_i.length`
  * `1 <= nums[i][j] <= 4*10^6`

---

## 🐍 Python Solutions

**Python tests:** [`Solution2614_PrimeInDiagonal_test.py`](../../../../../../test/python/matrix/lc_2614_prime_in_diagonal/Solution2614_PrimeInDiagonal_test.py)

### 🐍 Python 1: Python 3   ||   7 lines,  w/ explanation   ||   T/S: 90% / 80% — [`Solution2614_PrimeInDiagonal.py`](./Solution2614_PrimeInDiagonal.py)

#### 📝 Explanation

In this code, we use this fact to prune the number of tests:
- A prime must be greater than 1, and either be i) in (2,3) or ii) equal to 6n-1 or 6n+1 for some positive integer n.

[https://leetcode.com/problems/prime-in-diagonal/submissions/1292703803/](https://leetcode.com/problems/prime-in-diagonal/submissions/1292703803/)

I could be wrong, but I think that time complexity is *O*(*N*^2 + sqrt(*M*)) and space complexity is *O*(*N*), in which *N* ~ `len(nums)` and *M* ~ `max(nums)`.

_Explanation source: [original post](https://leetcode.com/problems/prime-in-diagonal/solutions/3398270/)_

```python
class Solution2614_PrimeInDiagonal:
    def diagonalPrime(self, nums: List[List[int]]) -> int:

        prune = lambda x: (x in (2,3) or x%6 in (1,5)) and x > 1  # prunes a list of possible primes
        isPrime = lambda x: all(x % posPrime for posPrime         # boolean function returns whether a prime
                             in filter(prune,range(isqrt(x)+1)))  

        n = len(nums)

        cands = sorted(filter(prune,                              # collect the diagonal elements of the array,
                         {nums[i][ i] for i in range(n)}|       # then prune and sort the list, and sort the  
                         {nums[i][~i] for i in range(n)})       # pruned list, reverse = True.
                      ,reverse = True)                          

        for c in cands:                                           # determine the first element in the sorted list
            if isPrime(c): return c                               # that is prime
        return 0
```
