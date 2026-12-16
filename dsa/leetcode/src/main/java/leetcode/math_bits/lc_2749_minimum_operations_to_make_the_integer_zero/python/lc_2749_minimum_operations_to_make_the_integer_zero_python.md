[← Back to Bit Manipulation & Math](../../README.md)

# 🧩 #2749 — Minimum Operations to Make the Integer Zero (Python)

## 📖 Problem Statement

You are given two integers `num1` and `num2`.

In one operation, you can choose integer `i` in the range `[0, 60]` and subtract `2^i + num2` from `num1`.

Return _the integer denoting the**minimum** number of operations needed to make_ `num1` _equal to_ `0`.

If it is impossible to make `num1` equal to `0`, return `-1`.

**Example 1:**
    
    
    **Input:** num1 = 3, num2 = -2
    **Output:** 3
    **Explanation:** We can make 3 equal to 0 with the following operations:
    - We choose i = 2 and subtract 2^2 + (-2) from 3, 3 - (4 + (-2)) = 1.
    - We choose i = 2 and subtract 2^2 + (-2) from 1, 1 - (4 + (-2)) = -1.
    - We choose i = 0 and subtract 2^0 + (-2) from -1, (-1) - (1 + (-2)) = 0.
    It can be proven, that 3 is the minimum number of operations that we need to perform.
    

**Example 2:**
    
    
    **Input:** num1 = 5, num2 = 7
    **Output:** -1
    **Explanation:** It can be proven, that it is impossible to make 5 equal to 0 with the given operation.
    

**Constraints:**

  * `1 <= num1 <= 10^9`
  * `-10^9 <= num2 <= 10^9`

---

## 🐍 Python Solutions

**Python tests:** [`Solution2749_MinimumOperationsToMakeTheIntegerZero_Approach1_test.py`](../../../../../../test/python/math_bits/lc_2749_minimum_operations_to_make_the_integer_zero/Solution2749_MinimumOperationsToMakeTheIntegerZero_Approach1_test.py) · [`Solution2749_MinimumOperationsToMakeTheIntegerZero_Approach2_test.py`](../../../../../../test/python/math_bits/lc_2749_minimum_operations_to_make_the_integer_zero/Solution2749_MinimumOperationsToMakeTheIntegerZero_Approach2_test.py) · [`Solution2749_MinimumOperationsToMakeTheIntegerZero_Approach3_test.py`](../../../../../../test/python/math_bits/lc_2749_minimum_operations_to_make_the_integer_zero/Solution2749_MinimumOperationsToMakeTheIntegerZero_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution2749_MinimumOperationsToMakeTheIntegerZero_Approach1.py`](./Solution2749_MinimumOperationsToMakeTheIntegerZero_Approach1.py)

```python
class Solution2749_MinimumOperationsToMakeTheIntegerZero_Approach1:
    def makeTheIntegerZero(self, num1: int, num2: int) -> int:
        k = 1
        while True:
            x = num1 - num2 * k
            if x < k:
                return -1
            if k >= x.bit_count():
                return k
            k += 1
```

### 🐍 Python 2: Minimum Operations to Make the Integer Zero || Beats 100% — [`Solution2749_MinimumOperationsToMakeTheIntegerZero_Approach2.py`](./Solution2749_MinimumOperationsToMakeTheIntegerZero_Approach2.py)

#### 📝 Explanation

---

**Approach: Enumeration**

**Intuition**

Suppose we perform $k$ operations. Each operation subtracts $(2^i + num2)$.

After $k$ operations:

$$
\begin{aligned}
x = num1 - k \cdot num2
\end{aligned}
$$

We need to check if $x$ can be written as the sum of exactly $k$ <a href="https://leetcode.com/problems/power-of-two/solutions/7059233/one-simple-trick-beats-100">powers of two</a>.

<details><summary>SHOW PROOF</summary>

$$
\begin{aligned}
num1 - (2^{i_1} + num2)
  &= num1 - 2^{i_1} - num2
  && \color{gray}\text{First operation} \\

num1 - (2^{i_1} + 2^{i_2} + \dots + 2^{i_k} + k \cdot num2)
  &= num1 - (2^{i_1} + 2^{i_2} + \dots + 2^{i_k}) - k \cdot num2
  && \color{gray}\text{$k$ operations} \\

num1 - k \cdot num2
  &= (2^{i_1} + 2^{i_2} + \dots + 2^{i_k} )
  && \color{gray}\text{Sum of powers} \\\\

\end{aligned}
$$

---
$$
\begin{aligned}

c &= count\_ones(num1 - k \cdot num2)
  && \color{gray}\text{Count setbits} \\

c &\le k
  && \color{gray}\text{Minimum operations} \\
\end{aligned}
$$

</details>

---

Let $f(x)$ = number of ones in the binary representation of $x$.

Non-negativity:
$$
\begin{aligned}
x \geq 0
\end{aligned}
$$

Lower bound:
$$
\begin{aligned}
k \geq f(x)
\end{aligned}
$$
- because we need at least that many powers of two.

Upper bound:
$$
\begin{aligned}
k \leq x
\end{aligned}
$$

 - because at most $x$ ones are possible.

Thus, the condition is:

$$
\begin{aligned}
f(x) \leq k \leq x
\end{aligned}
$$

---

**Algorithm**

1. Iterate $k$ from $1$ to $60$.

   * $60$ is enough because $2^{60}$ already exceeds the problem constraints.
2. For each $k$, compute $x = num1 - k \cdot num2$.
3. If $x \geq 0$ and $f(x) \leq k \leq x$, return $k$.
4. If no valid $k$ exists, return $-1$.

---

* **Time Complexity:** $O(60) = O(1)$.
* **Space Complexity:** $O(1)$.

---

_Explanation source: [original post](https://leetcode.com/problems/minimum-operations-to-make-the-integer-zero/solutions/7156788/)_

```python
class Solution2749_MinimumOperationsToMakeTheIntegerZero_Approach2:
    def makeTheIntegerZero(self, num1: int, num2: int) -> int:
        for k in range(1, 61):
            x = num1 - num2 * k
            if x < k:
                return -1
            if k >= x.bit_count():
                return k
        return -1
```

### 🐍 Python 3: Count bits 35 times|| C, C++, Py3, Rust beats 100% — [`Solution2749_MinimumOperationsToMakeTheIntegerZero_Approach3.py`](./Solution2749_MinimumOperationsToMakeTheIntegerZero_Approach3.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
If `num2`=0, it's very easy to finish in O(1) time, & just return `bitcount(num1)` otherwise follow the hint to iterate at most 60 times to count bits what remains after successive subtractions by `num2`.**(in fact 35 is enough)**
[Please turn on the English subtitles if necessary]
**Theorem**

Let $k\geq 1$ be an integer. Let $x\geq k$ be a postive integer with $bz\leq k$ bits set, say $$x=\sum_{s=0}^{bz-1}2^{r_s}$$ where $0\leq r_0<r_1<\cdots <r_{s-1}$. Then there exits always a k-sum $S=\sum_{j=0}^{k-1}2^{i_j}$ such that $S=x$  where $i_0\leq\cdots\leq i_{k-1} $
**Approach**

<!-- Describe your approach to solving the problem. -->
1. Special case for `num2=0` return `bitcount(num1)`
2. Initialize `x=num1` as `long long`; for setting `int`, it will overflow for some testcases
3. To obtain 0 by taking min operations k times $\iff$ it satisfies the following 2 conditions in Theorem:
    - the remaining `x>=k`; if `x<k` there are too few 1s
    - the  bits in `x` is , say `bz<=k`.

5. when the loop is through, return -1
6. Python code integrates the num2==0 into the loop
7. Instead of for-loop, use a conditional while loop which does not lead to a infinite loop.
8. C code is added
9. Add Rust
**Proof Sketch for Theorem**

Consider the very special cases. First when $k=x$, just take all $i_j=0$, i.e. k 1s.
Second, when $bz=k$, take $i_j=r_j \ \forall j$
For $bz<k<x$, just split $2^{r_j}$ ($r_j>0$) into the sum of smaller powers of 2, say $2^{r_j}=2^{r_j-1}+2^{r_j-1}$; 1 times of such splitting can increases the number of summands by 1. in this way, one can obtain the desired k-sum. **Q.E.D.**
**Real Run for some testcases**

Consider the testcase `112577768
-501662198` the process for the code

Consider the custom testcase `num1=268435455 num2=-536870912`, in fact  `num1`=$2^{28}-1$ `num2=`$-2^{29}$ . The procees is as follows:

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
$O(35)$ To be more precisely.
    1. num2=0: $O(1)$
    2. num2>0: $O(\min(bitsize(num1), nums1/num2))$
    3. num2<0: $O(35)$

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
$O(1)$
**Code|C++ 0ms|Py3 0ms|C 0ms|Rust 0ms**

**Notes on num2<0 & k is finite**

Suppose $k<bitcount(x)$; otherwise it's determined.
It's to mention that $x=num1-k(num2)$ grows linear in $k$, & $bitcount(x)$ has logarithmic growth in $k$, in fact $bitcount(x)\leq [\log_2(x)]+1$. i.e.
$$
bitcount(x)=bitcount(num1+k(-num2))\\
=O(\log_2(num1+k(-num2)))+O(1)\\
=O(\log_2(k(-num2)))+O(1)\\
=O(\log_2(k))+O(\log_2(-num2))+O(1)
$$
These two will meet somewhere, say $k_0$ which is for sure $k_0<\infty$. The sharp upperbound for $k_0$ needs some more math consideration. The following gives a hint to estimate the upper bound for k in this question. 35 is an estimate for the bound.

_Explanation source: [original post](https://leetcode.com/problems/minimum-operations-to-make-the-integer-zero/solutions/7156781/)_

```python
class Solution2749_MinimumOperationsToMakeTheIntegerZero_Approach3:
    def makeTheIntegerZero(self, num1: int, num2: int) -> int:
        x, k=num1, 1
        while True:
            x-=num2
            if x<k: return -1
            if k>=x.bit_count():
                return k
            k+=1
        return -1
```
