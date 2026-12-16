[← Back to Bit Manipulation & Math](../../README.md)

# 🧩 #3516 — Find Closest Person (Python)

## 📖 Problem Statement

You are given three integers `x`, `y`, and `z`, representing the positions of three people on a number line:

  * `x` is the position of Person 1.
  * `y` is the position of Person 2.
  * `z` is the position of Person 3, who does **not** move.



Both Person 1 and Person 2 move toward Person 3 at the **same** speed.

Determine which person reaches Person 3 **first** :

  * Return 1 if Person 1 arrives first.
  * Return 2 if Person 2 arrives first.
  * Return 0 if both arrive at the **same** time.



Return the result accordingly.

**Example 1:**

**Input:** x = 2, y = 7, z = 4

**Output:** 1

**Explanation:**

  * Person 1 is at position 2 and can reach Person 3 (at position 4) in 2 steps.
  * Person 2 is at position 7 and can reach Person 3 in 3 steps.



Since Person 1 reaches Person 3 first, the output is 1.

**Example 2:**

**Input:** x = 2, y = 5, z = 6

**Output:** 2

**Explanation:**

  * Person 1 is at position 2 and can reach Person 3 (at position 6) in 4 steps.
  * Person 2 is at position 5 and can reach Person 3 in 1 step.



Since Person 2 reaches Person 3 first, the output is 2.

**Example 3:**

**Input:** x = 1, y = 5, z = 3

**Output:** 0

**Explanation:**

  * Person 1 is at position 1 and can reach Person 3 (at position 3) in 2 steps.
  * Person 2 is at position 5 and can reach Person 3 in 2 steps.



Since both Person 1 and Person 2 reach Person 3 at the same time, the output is 0.

**Constraints:**

  * `1 <= x, y, z <= 100`

---

## 🐍 Python Solutions

**Python tests:** [`Solution3516_FindClosestPerson_Approach1_test.py`](../../../../../../test/python/math_bits/lc_3516_find_closest_person/Solution3516_FindClosestPerson_Approach1_test.py) · [`Solution3516_FindClosestPerson_Approach2_test.py`](../../../../../../test/python/math_bits/lc_3516_find_closest_person/Solution3516_FindClosestPerson_Approach2_test.py) · [`Solution3516_FindClosestPerson_Approach3_test.py`](../../../../../../test/python/math_bits/lc_3516_find_closest_person/Solution3516_FindClosestPerson_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution3516_FindClosestPerson_Approach1.py`](./Solution3516_FindClosestPerson_Approach1.py)

```python
class Solution3516_FindClosestPerson_Approach1:
    def findClosest(self, x: int, y: int, z: int) -> int:
        dxz = abs(x - z)
        dyz = abs(y - z)
        if dxz < dyz:
            return 1
        elif dxz > dyz:
            return 2
        else:
            return 0
```

### 🐍 Python 2: Several 1-line codes vs Math sol||Beats 100% — [`Solution3516_FindClosestPerson_Approach2.py`](./Solution3516_FindClosestPerson_Approach2.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
Problem is easy.
Solve it in different ways but also in 1-line.
**Approach**

<!-- Describe your approach to solving the problem. -->
1. Use ternary to write 1-line is fairly easy.
2. Python has no tenary like in C/C++ it needs to rewrite
3. No branch is the best way. Many variants are easy to build.
4. If not using the builtin `abs`, it needs Math (one solution is done by @Jordinario ref: https://leetcode.com/problems/find-closest-person/solutions/7153048/make-it-faster-without-using-abs-by-3d6f-q913/)
5. Derive the Math formula in other way:
$$
|x-z|\geq |y-z| \iff (x-z)^2\geq (y-z)^2\\
$$ One has
$$
x^2-2xz+z^2\geq y^2-2zy+z^2\\
\implies x^2-y^2\geq 2z(x-y)
$$
Base on this inequality, one obtains a solution.
**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
$O(1)$
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
$O(1)$
**Code 1-line|0ms**

**1-liner with tenary|0ms**

**3rd approach|0ms**

**Variant 1 for 3rd approach**

**Variant 2 for 3rd approach**

**Math Solution|0ms**

_Explanation source: [original post](https://leetcode.com/problems/find-closest-person/solutions/7152959/)_

```python
class Solution3516_FindClosestPerson_Approach2:
    def findClosest(self, x: int, y: int, z: int) -> int:
        return 0 if abs(x-z)==abs(y-z) else 2-(abs(x-z)<abs(y-z))
```

### 🐍 Python 3: Find Closest Person | using Bitwise Logic 100% | 0ms — [`Solution3516_FindClosestPerson_Approach3.py`](./Solution3516_FindClosestPerson_Approach3.py)

#### 📝 Explanation

---

Very Concise Solution using Bitwise Operators!

---
Since $|x| = \sqrt{x^2}$. Instead of using the absolute value for the distance, we can also:
$$
\begin{aligned}
|x - z| &< |y - z| && \color{gray}\text{Assume $x$ is closer to $z$.}\\
(x - z)^2 &< (y - z)^2 && \color{gray}\text{Square each side.}\\
(x^2 - 2xz + z^2) &< (y^2 - 2yz + z^2) && \color{gray}\text{Apply Binomial Expansion.}\\
x^2 - 2xz&< y^2 - 2yz&& \color{gray}\text{Subtract $z^2$ in each side.}\\\\
x^2 - y^2 - 2xz + 2yz &< 0&& \color{gray}\text{Set Inequality to $0$.}\\
x^2 - y^2 - (2z)(x - y) &< 0 &&  \color{gray}\text{Factor Out }2z.\\
(x + y)(x - y) - 2z(x - y) &< 0 && \color{gray}\text{Apply Difference of Squares}\\
(x - y)[(x + y) - 2z] &< 0  && \color{gray}\text{Factor out } x-y\\\\
\underbrace{(x - y)(x + y - 2z)}_d &< 0  &&\\
\end{aligned}
$$

Let:
$$
\begin{aligned}
d =(x - y)(x + y - 2z)
\end{aligned}
$$

---
Thus, by applying the relation $A \Longleftrightarrow \neg B$:

$$
\begin{aligned}
&\text{If Person 1 is closer to Person 3:} &&&
&\text{If Person 2 is closer to Person 3:}\\
&~d<0 = \text{0 (False)}\\
&~d>0 = \text{1 (True)}
\end{aligned}
$$

---

We can remap the result into $0$, $1$, and $2$ respectively using:

$$
\begin{aligned}
\tag{1}2 \cdot (d > 0) + (d < 0)
\end{aligned}

$$
where:
$$
\begin{aligned}
\overbrace{2}^{key} \cdot \underbrace{(d > 0)}_{\text{If Person~2 is closer}} + \overbrace{(d < 0)}^{\text{If Person~1 is closer}}
\end{aligned}

$$

Combine Math + Bitwise ~~Magic~~ Logic:

$$
\begin{aligned}
2 \cdot (d > 0) + &(d < 0)\\
 ((d > 0) \ll1) + &(d < 0)&&\color{gray}\text{replace $(\times2)$ with left shift operator}\\
((d > 0) \ll1) ~~| ~&(d < 0)&&\color{gray}\text{replace $(+)$ with bitwise OR}\\

\end{aligned}
$$

Thus:

$$
\begin{aligned}
\boxed{(d > 0) \ll1~|~(d < 0)}
\end{aligned}
$$
---

This can be simplified to:

<details>
<summary>Show details for the simplified solution. </summary>

$~~$
Starting at Expression $(1)$:

Factor out the common pattern:

* When $d \neq 0$: exactly one of $(d > 0)$ or $(d < 0)$ is $1$.
* When $d = 0$: both are $0$.

$$
\begin{aligned}
2 \cdot (d > 0) + (d < 0) \;=\; (d \neq 0) \cdot \big(2 \cdot (d > 0) + 1 \cdot (d < 0)\big)
\end{aligned}
$$

---

Simplify inside:

$$
\begin{aligned}
2 \cdot (d > 0) + 1 \cdot (d < 0) \;=\; 1 + (d > 0)
\end{aligned}
$$

* If $d < 0$: $(d > 0)=0 \implies 1+0=1$
* If $d > 0$: $(d > 0)=1 \implies 1+1=2$

---

So:

$$
\begin{aligned}
(d \neq 0) \cdot (1 + (d > 0)) \;=\; (d \neq 0) \cdot (1 \ll (d > 0))
\end{aligned}

$$

Shift the factor:

$$
\begin{aligned}
(d \neq 0) \cdot (1 \ll (d > 0)) \;=\; (d \neq 0) \ll (d > 0)
\end{aligned}
$$

---

Therefore:

$$
\begin{aligned}
\boxed{2 \cdot (d > 0) + (d < 0) \;\;\to\;\; (d \neq 0) \ll (d > 0)}
\end{aligned}
$$

</details>

<br>

> <small> credits: @3d6fsWi6b2, @puktt</small>

---

<details>
<summary>
<strong>Absolute Value Approach</strong>

</summary>

**Explanation**

**Base Case:**

If Person 1 $(x)$ and Person 2 $(y)$ are **NOT** equidistant to Person 3 $(z)$, it gives $\color{cyan}1~(true)$, otherwise $\color{orange}0 ~(false)$

---

**Case 1:**

if Person 2 is closer to Person 1: it gives $\color{cyan}1~(true)$,

**Case 2:**

Otherwise: $\color{orange}0 ~(false)$

---

Thus, IF:

Base case is TRUE $\ll$ Case 1 (Person 2 is closer):
$$
\begin{aligned}
\boxed{\color{cyan}1~\color{x}<<~\color{cyan}1 \color{x}= \color{lightgreen}2}
\end{aligned}
$$

Base case is TRUE $\ll$ Case 2 (Person 1 is closer):
$$
\begin{aligned}
\boxed{\color{cyan}1~\color{x}<<~\color{orange}0 \color{x}= \color{lightgreen}1}
\end{aligned}
$$

Person 1 and Person 2 are equidistant:
Base case is FALSE $\ll$ ($x$ = DON'T CARE):
$$
\begin{aligned}
\boxed{\color{orange}0~\color{x}<<~\text{x} \color{x}= \color{lightgreen}0}
\end{aligned}
$$
---

**Simpler Approach**

---

**Explanation**

**Person 2:**

If $y$ (Person 2) is closer to $z$ (Person 3) , set it to $\color{cyan}1~(true)$.
- Next, we double it $(<<1)$ to become $\color{cyan}2$.
- since $\text{Person 2}$'s proximity is logically $opposite$ to $\text{Person 1}$ (unless equal):
$\text{Person 1}$ must be $\color{orange}0~(false)$.

Thus:
$$
\begin{aligned}
\boxed{\color{orange}0~\color{x}OR~\color{cyan}2 \color{x}= \color{lightgreen}2}
\end{aligned}
$$
---
**Person 1:**

Similarly, if $x$ (Person 1) is closer to $z$, set it to $\color{cyan}1~(true)$, so $\text{Person 2}$ is $\color{orange}0~(false)$.

Thus:

$$
\begin{aligned}
\boxed{\color{cyan}1~\color{x}OR~\color{orange}0 \color{x}= \color{lightgreen}1}
\end{aligned}
$$

---

***Edge Case:**

- Since, we never assigned equality operator:
  - if both Person are equidistant to $z$, then both are are $\color{orange}0$.

Thus:
$$
\begin{aligned}
\boxed{\color{orange}0~\color{x}OR~\color{orange}0 \color{x}= \color{lightgreen}0}
\end{aligned}
$$

**1 liners**

</details>

---

**Please UPVOTE the solution!**

_Explanation source: [original post](https://leetcode.com/problems/find-closest-person/solutions/7152912/)_

```python
class Solution3516_FindClosestPerson_Approach3:
    def findClosest(self, x: int, y: int, z: int) -> int:
        d = (x - y) * (x + y - 2 * z)
        return (d != 0) << (d > 0)
```
