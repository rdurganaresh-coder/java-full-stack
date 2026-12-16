<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #3516 — Find Closest Person

### *Bit Manipulation & Math · Math*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3516** | 🟢 Easy | Math | [`Solution3516_FindClosestPerson_Approach1.java`](./Solution3516_FindClosestPerson_Approach1.java) · [`Solution3516_FindClosestPerson_Approach2.java`](./Solution3516_FindClosestPerson_Approach2.java) · [`Solution3516_FindClosestPerson_Approach3.java`](./Solution3516_FindClosestPerson_Approach3.java) | [Open Problem](https://leetcode.com/problems/find-closest-person/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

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

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution3516_FindClosestPerson_Approach1.java`](./Solution3516_FindClosestPerson_Approach1.java)

```java
import java.util.*;

public class Solution3516_FindClosestPerson_Approach1 {

    public int findClosest(int x, int y, int z) {
        int dxz = Math.abs(x - z);
        int dyz = Math.abs(y - z);
        if (dxz < dyz) {
            return 1;
        } else if (dxz > dyz) {
            return 2;
        } else {
            return 0;
        }
    }
}
```

### 💡 Approach 2: Find Closest Person | using Bitwise Logic 100% | 0ms — [`Solution3516_FindClosestPerson_Approach2.java`](./Solution3516_FindClosestPerson_Approach2.java)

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

```java
import java.util.*;

public class Solution3516_FindClosestPerson_Approach2 {
    public int findClosest(int x, int y, int z) {
        int d1 = Math.abs(x - z); // distance from Person 1 to Person 3
        int d2 = Math.abs(y - z); // distance from Person 2 to Person 3
        if (d1 < d2) return 1;    // Person 1 is closer
        if (d2 < d1) return 2;    // Person 2 is closer
        return 0;                  // both are equally close
    }
}
```

### 💡 Approach 3: Person 1 vs Person 2 vs Person 3 | Easy & Simple | Java | C++ | Python | JavaScript | Go | C# | TS — [`Solution3516_FindClosestPerson_Approach3.java`](./Solution3516_FindClosestPerson_Approach3.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
Whoever is closer to Person 3’s position z reaches first, since both move at the same speed. If both are the same distance away, they arrive together.
**Approach**

<!-- Describe your approach to solving the problem. -->
1. Compute distances to z:

    d1 = |x - z| (Person 1 → Person 3)

    d2 = |y - z| (Person 2 → Person 3)

2. Compare:

    If d1 < d2 → return 1

    If d2 < d1 → return 2

    Else (equal) → return 0
**Complexity**

- Time complexity: O(1)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O(1)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

**Please Upvote**

_Explanation source: [original post](https://leetcode.com/problems/find-closest-person/solutions/7152930/)_

```java
import java.util.*;

public class Solution3516_FindClosestPerson_Approach3 {
    public int findClosest(int x, int y, int z) {
        int d1 = Math.abs(z-x);
        int d2 = Math.abs(z-y);
        if(d1 < d2) return 1;
        else if(d1 > d2) return 2;
        else return 0;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3516_FindClosestPerson_Approach1Test.java`](../../../../../../test/java/leetcode/math_bits/lc_3516_find_closest_person/java/Solution3516_FindClosestPerson_Approach1Test.java)
- [`Solution3516_FindClosestPerson_Approach2Test.java`](../../../../../../test/java/leetcode/math_bits/lc_3516_find_closest_person/java/Solution3516_FindClosestPerson_Approach2Test.java)
- [`Solution3516_FindClosestPerson_Approach3Test.java`](../../../../../../test/java/leetcode/math_bits/lc_3516_find_closest_person/java/Solution3516_FindClosestPerson_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
