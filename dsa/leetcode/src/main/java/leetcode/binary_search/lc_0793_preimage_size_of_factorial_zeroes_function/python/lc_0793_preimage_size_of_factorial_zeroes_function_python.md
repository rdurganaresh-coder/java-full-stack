[← Back to Binary Search](../../README.md)

# 🧩 #793 — Preimage Size of Factorial Zeroes Function (Python)

## 📖 Problem Statement

Let `f(x)` be the number of zeroes at the end of `x!`. Recall that `x! = 1 * 2 * 3 * ... * x` and by convention, `0! = 1`.

  * For example, `f(3) = 0` because `3! = 6` has no zeroes at the end, while `f(11) = 2` because `11! = 39916800` has two zeroes at the end.



Given an integer `k`, return the number of non-negative integers `x` have the property that `f(x) = k`.

**Example 1:**
    
    
    **Input:** k = 0
    **Output:** 5
    **Explanation:** 0!, 1!, 2!, 3!, and 4! end with k = 0 zeroes.
    

**Example 2:**
    
    
    **Input:** k = 5
    **Output:** 0
    **Explanation:** There is no x such that x! ends in k = 5 zeroes.
    

**Example 3:**
    
    
    **Input:** k = 3
    **Output:** 5
    

**Constraints:**

  * `0 <= k <= 10^9`

---

## 🐍 Python Solutions

**Python tests:** [`Solution0793_PreimageSizeOfFactorialZeroesFunction_test.py`](../../../../../../test/python/binary_search/lc_0793_preimage_size_of_factorial_zeroes_function/Solution0793_PreimageSizeOfFactorialZeroesFunction_test.py)

### 🐍 Python 1: Preimage Size of Factorial Zeroes Function | Numerical Methods — [`Solution0793_PreimageSizeOfFactorialZeroesFunction.py`](./Solution0793_PreimageSizeOfFactorialZeroesFunction.py)

#### 📝 Explanation

This graph is the inverse of the previous  <a href="https://leetcode.com/problems/factorial-trailing-zeroes/description/">question</a>.
Notice that the vertical lines group into bunch of $5$'s, and empty $(0)$ gap in between.

---
$\textbf{Detailed Explanation:}$

This is the inverse of the <a href="https://leetcode.com/problems/factorial-trailing-zeroes/description/">function:</a>

$$
\begin{aligned}
f(x) = \sum_{i=1}^{\infty} \left\lfloor \frac{x}{5^i} \right\rfloor
\end{aligned}
$$

the graph can be closely modeled using the linear equation:

$$
\begin{aligned}
f(x) = \frac{x}{4}
\end{aligned}
$$

By multiplying the target value `k` by $4$, we obtain a close lower bound estimate for the value of $x$ such that $f(x) = k$.

Starting the search at $4k$, we perform a forward incremental scan to evaluate $f(x)$.

If a value satisfying $f(x) = k$ is found, we conclude—by the structure of the function—that exactly 5 such consecutive integers exist, and thus return `5`.

If the search progresses to a point where $f(x) > k$ without finding an exact match, we return `0`, indicating that no such $x$ satisfies the condition.

Because the approximation $4k$ is very close to the actual solution, the total number of iterations required is strictly bounded, typically fewer than $20$.

---
$\textbf{Ex:}$

In the graph of the Inverse function:
no vertical lines means `res = 0`
`f(11) = 0`
`f(5) = 0`

with vertical lines mean `res = 5`
`f(2) = 5`
`f(15) = 5`
`f(21) = 5`

$\textbf{Implementation:}$

> We can optimize this using binary search, which cuts the the iteration to only $4$ or $5$.

_Explanation source: [original post](https://leetcode.com/problems/preimage-size-of-factorial-zeroes-function/solutions/6774621/)_

```python
class Solution0793_PreimageSizeOfFactorialZeroesFunction:
    def preimageSizeFZF(self, k: int) -> int:
        def trailingZeroes(n: int) -> int:
            return sum(n // (5 ** i) for i in range(1, 14))

        start = k * 4
        while True:
            H = trailingZeroes(start)
            if H == k:
                return 5
            if H > k:
                break
            start += 1
        return 0
```
