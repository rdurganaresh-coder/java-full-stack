[← Back to Bit Manipulation & Math](../../README.md)

# 🧩 #1304 — Find N Unique Integers Sum up to Zero (Python)

## 📖 Problem Statement

Given an integer `n`, return **any** array containing `n` **unique** integers such that they add up to `0`.

**Example 1:**
    
    
    **Input:** n = 5
    **Output:** [-7,-1,1,3,4]
    **Explanation:** These arrays also are accepted [-5,-1,1,2,3] , [-3,-1,2,-2,4].
    

**Example 2:**
    
    
    **Input:** n = 3
    **Output:** [-1,0,1]
    

**Example 3:**
    
    
    **Input:** n = 1
    **Output:** [0]
    

**Constraints:**

  * `1 <= n <= 1000`

---

## 🐍 Python Solutions

**Python tests:** [`Solution1304_FindNUniqueIntegersSumUpToZero_Approach1_test.py`](../../../../../../test/python/math_bits/lc_1304_find_n_unique_integers_sum_up_to_zero/Solution1304_FindNUniqueIntegersSumUpToZero_Approach1_test.py) · [`Solution1304_FindNUniqueIntegersSumUpToZero_Approach2_test.py`](../../../../../../test/python/math_bits/lc_1304_find_n_unique_integers_sum_up_to_zero/Solution1304_FindNUniqueIntegersSumUpToZero_Approach2_test.py) · [`Solution1304_FindNUniqueIntegersSumUpToZero_Approach3_test.py`](../../../../../../test/python/math_bits/lc_1304_find_n_unique_integers_sum_up_to_zero/Solution1304_FindNUniqueIntegersSumUpToZero_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution1304_FindNUniqueIntegersSumUpToZero_Approach1.py`](./Solution1304_FindNUniqueIntegersSumUpToZero_Approach1.py)

```python
class Solution1304_FindNUniqueIntegersSumUpToZero_Approach1:
    def sumZero(self, n: int) -> List[int]:
        ans = []
        for i in range(1, n // 2 + 1):
            ans.append(i)
            ans.append(-i)
        if n % 2 == 1:
            ans.append(0)
        return ans
```

### 🐍 Python 2: Elegant Closed form 1 liner Solutions — [`Solution1304_FindNUniqueIntegersSumUpToZero_Approach2.py`](./Solution1304_FindNUniqueIntegersSumUpToZero_Approach2.py)

#### 📝 Explanation

**Approach 1**

---
**Example**

$n = 9$
$\text{res} = [-36,1,2,3,4,5,6,7,8]$

---

**Mathematical Idea**

We generate an array of length $n$ with:
- a sequence of consecutive **positive** numbers from $1$ to $(n-1)$.
- and a single $(1)$ **negative** number  to reset the sum of the array  to $0$.

---
Recall: To compute the sum of the first $N$ natural numbers.
- We can use the triangular number formula:

$$
\begin{aligned}

T_N = 1+2+3+...+N=\frac{N(N+1)}{2}
\end{aligned}

$$

---

Now, let's consider $S$ be the total sum of series from $1$ to $n-1$.

$$
\begin{aligned}

S&=\frac{(n-1)((n-1) + 1)}{2} && \color{gray}\text{Let $N=n-1$.}\\
&=\frac{n(n-1)}{2} && \color{gray}\text{Simplify.}
\end{aligned}

$$

*  To restore the sum back to $0$, we need to insert a negative number $-S$.
For simplicity, we set $-S$ as the first element $\text{res}[0]$:
$$
\begin{aligned}
\text{res[0]}&=-S\\
 &= -\frac{n(n-1)}{2}\\
 &= \frac{n(1-n)}{2}
\end{aligned}

$$

Thus, the total sum of the generated array is $0$:

$$
\begin{aligned}
-S+S &= 0\\
\end{aligned}
$$

---

Finally, we construct the sequence:

$$
\begin{aligned}
\text{res} = &\left[\frac{n(1-n)}{2}, 1, 2, 3, \dots n-1\right]
\end{aligned}
$$

---

**Approach 2**

---

Examples:

$$
\begin{aligned}
n = 1 &: [0] \\
n = 2 &: [-1, 1] \\
n = 3 &: [-2, 0, 2] \\
n = 4 &: [-3, -1, 1, 3] \\
n = 5 &: [-4, -2, 0, 2, 4]
\end{aligned}
$$

The generated sequence is symmetric around zero, and consecutive terms are evenly spaced.

---

<details>
<summary>Show Details</summary>

**Arithmetic Progression**

Let the sequence be an arithmetic progression (AP) of length $n$:

$$
\begin{aligned}
a_0, a_1, a_2, \dots, a_{n-1}
\end{aligned}
$$

with:

$$
\begin{aligned}
a_{k} = a_{k-1} + \Delta, \quad \Delta \neq 0
\end{aligned}
$$

* $a_0$ = first term
* $\Delta$ = common difference

---

**Condition for Zero Sum**

The sum of an AP is:

$$
\begin{aligned}
S = \frac{(a_0 + a_{n-1}) \cdot n}{2}
\end{aligned}
$$

For $S = 0$, we require:

$$
\begin{aligned}
a_0 + a_{n-1} = 0
\end{aligned}
$$

Since:

$$
\begin{aligned}
a_{n-1} = a_0 + (n-1)\Delta
\end{aligned}
$$

we obtain:

$$
\begin{aligned}
a_{n-1} - a_0 = (n-1)\Delta = -2a_0
\end{aligned}
$$

---

**Choosing $\Delta$**

From the relation:

$$
\begin{aligned}
(n-1)\Delta = -2a_0
\end{aligned}
$$

a natural choice is:

$$
\begin{aligned}
\Delta = 2, \quad a_0 = 1 - n
\end{aligned}
$$

---

**General Formula**

Thus each term is:

$$
\begin{aligned}
A[i] &= a_0 + i\Delta\\ &= (1 - n) + 2i\\ &= 2i - n + 1
\end{aligned}
$$

This generates $n$ integers symmetric about zero with sum equal to zero.

</details>

---

_Explanation source: [original post](https://leetcode.com/problems/find-n-unique-integers-sum-up-to-zero/solutions/7162944/)_

```python
class Solution1304_FindNUniqueIntegersSumUpToZero_Approach2:
    def sumZero(self, n: int) -> List[int]:
        return [ n * (1 - n) // 2] + list(range(1, n))
```

### 🐍 Python 3: C++ iota|Py3 1-liner||beats 100% — [`Solution1304_FindNUniqueIntegersSumUpToZero_Approach3.py`](./Solution1304_FindNUniqueIntegersSumUpToZero_Approach3.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
Many different ways. Just consider `[-n/2, -n/2+1,..,0, n/2-1, n/2]` if n is odd otherwise remove the 0
Both C++ & Python implement this finite array.
**Approach**

<!-- Describe your approach to solving the problem. -->
1. Use `iota`, let `iota(ans.begin(), ans.begin()+n/2, -n/2);
        iota(ans.end()-n/2, ans.end(), 1);`
2. return `ans`
3. Python code uses range in 1-line code
**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
$O(n)$
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
Extra space $O(1)$ not counting `ans`
**Code|C++ 0ms**

**Python |0ms**

_Explanation source: [original post](https://leetcode.com/problems/find-n-unique-integers-sum-up-to-zero/solutions/7162946/)_

```python
class Solution1304_FindNUniqueIntegersSumUpToZero_Approach3:
    def sumZero(self, n: int) -> List[int]:
        return list(range(-(n>>1), 0))+list(range((n&1)==0, (n>>1)+1))
```
