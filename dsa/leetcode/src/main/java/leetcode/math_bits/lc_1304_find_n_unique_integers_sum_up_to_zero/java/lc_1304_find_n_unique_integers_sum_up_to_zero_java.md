<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #1304 — Find N Unique Integers Sum up to Zero

### *Bit Manipulation & Math · Array, Math*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1304** | 🟢 Easy | Array, Math | [`Solution1304_FindNUniqueIntegersSumUpToZero_Approach1.java`](./Solution1304_FindNUniqueIntegersSumUpToZero_Approach1.java) · [`Solution1304_FindNUniqueIntegersSumUpToZero_Approach2.java`](./Solution1304_FindNUniqueIntegersSumUpToZero_Approach2.java) · [`Solution1304_FindNUniqueIntegersSumUpToZero_Approach3.java`](./Solution1304_FindNUniqueIntegersSumUpToZero_Approach3.java) | [Open Problem](https://leetcode.com/problems/find-n-unique-integers-sum-up-to-zero/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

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

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution1304_FindNUniqueIntegersSumUpToZero_Approach1.java`](./Solution1304_FindNUniqueIntegersSumUpToZero_Approach1.java)

```java
import java.util.*;

public class Solution1304_FindNUniqueIntegersSumUpToZero_Approach1 {

    public int[] sumZero(int n) {
        int[] ans = new int[n];
        int index = 0;
        for (int i = 1; i <= n / 2; ++i) {
            ans[index++] = i;
            ans[index++] = -i;
        }
        if (n % 2 == 1) {
            ans[index] = 0;
        }
        return ans;
    }
}
```

### 💡 Approach 2: Elegant Closed form 1 liner Solutions — [`Solution1304_FindNUniqueIntegersSumUpToZero_Approach2.java`](./Solution1304_FindNUniqueIntegersSumUpToZero_Approach2.java)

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

```java
import java.util.*;

public class Solution1304_FindNUniqueIntegersSumUpToZero_Approach2 {
    public int[] sumZero(int n) {
        int[] res = new int[n];
        res[0] = n * (1 - n) / 2;
        for (int i = 1; i < n; ++i)
            res[i] = i;
        return res;
    }
}
```

### 💡 Approach 3: 2 Approaches [1 Line] | ✅Explained In Depth [C++/Python/Java] — [`Solution1304_FindNUniqueIntegersSumUpToZero_Approach3.java`](./Solution1304_FindNUniqueIntegersSumUpToZero_Approach3.java)

#### 📝 Explanation

**🚀 Approach 1 →**

- As we need to fit in numbers in an array `a` such that `a[1] + a[2] + ... + a[n] = 0`, here there are 2 possible cases :
    1. **n is even** : We can simply add `i` and `-i` as `i + (-i) = 0`
    2. **n is odd** : We can add `i` and `-i` again but also add `0` in the array, which would **not contribute to the sum** but instead help in **maintaing the condition for n being even** as it is.
- **🕒 Time Complexity :** $$O(n)$$
- **📦 Space Complexity :** $$O(n)$$
---
**🔧 Implementation**

---
**🥀 Approach 2 →**

- We simply try to print the numbers from `1...n/2` in the **first** `n/2` indices, add `0` in between, and then print their negatives in the last `n/2` elements.
- For `n = 10` case :

- For `n = 13` case :

- **🕒 Time Complexity :** $$O(n)$$
- **📦 Space Complexity :** $$O(n)$$
---
**🛠️ Implementation**

---

_Explanation source: [original post](https://leetcode.com/problems/find-n-unique-integers-sum-up-to-zero/solutions/7162996/)_

```java
import java.util.*;

public class Solution1304_FindNUniqueIntegersSumUpToZero_Approach3 {
    public int[] sumZero(int n) {
        int[] a = new int[n];
        int idx = 0;

        if (n % 2 != 0) {
            a[idx++] = 0;
        }

        for (int i = 1; i <= n / 2; i++) {
            a[idx++] = i;
            a[idx++] = -i;
        }

        return a;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1304_FindNUniqueIntegersSumUpToZero_Approach1Test.java`](../../../../../../test/java/leetcode/math_bits/lc_1304_find_n_unique_integers_sum_up_to_zero/java/Solution1304_FindNUniqueIntegersSumUpToZero_Approach1Test.java)
- [`Solution1304_FindNUniqueIntegersSumUpToZero_Approach2Test.java`](../../../../../../test/java/leetcode/math_bits/lc_1304_find_n_unique_integers_sum_up_to_zero/java/Solution1304_FindNUniqueIntegersSumUpToZero_Approach2Test.java)
- [`Solution1304_FindNUniqueIntegersSumUpToZero_Approach3Test.java`](../../../../../../test/java/leetcode/math_bits/lc_1304_find_n_unique_integers_sum_up_to_zero/java/Solution1304_FindNUniqueIntegersSumUpToZero_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
