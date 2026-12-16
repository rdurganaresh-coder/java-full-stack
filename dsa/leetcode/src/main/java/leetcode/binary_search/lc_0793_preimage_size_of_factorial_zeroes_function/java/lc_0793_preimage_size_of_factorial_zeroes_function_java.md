<a id="top"></a>

[← Back to Binary Search](../../README.md)

<div align="center">

# 🧩 #793 — Preimage Size of Factorial Zeroes Function

### *Binary Search · Math, Binary Search*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#793** | 🔴 Hard | Math, Binary Search | [`Solution0793_PreimageSizeOfFactorialZeroesFunction_Approach1.java`](./Solution0793_PreimageSizeOfFactorialZeroesFunction_Approach1.java) · [`Solution0793_PreimageSizeOfFactorialZeroesFunction_Approach2.java`](./Solution0793_PreimageSizeOfFactorialZeroesFunction_Approach2.java) | [Open Problem](https://leetcode.com/problems/preimage-size-of-factorial-zeroes-function/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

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

## ☕ Java Solutions

### 💡 Approach 1: Preimage Size of Factorial Zeroes Function | Numerical Methods — [`Solution0793_PreimageSizeOfFactorialZeroesFunction_Approach1.java`](./Solution0793_PreimageSizeOfFactorialZeroesFunction_Approach1.java)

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

```java
import java.util.*;

public class Solution0793_PreimageSizeOfFactorialZeroesFunction_Approach1 {
    public int preimageSizeFZF(int k) {
        int start = k * 4;
        while (true) {
            int H = trailingZeroes(start);
            if (H == k) return 5;
            if (H > k) break;
            start++;
        }
        return 0;
    }

    private int trailingZeroes(int n) {
        int sum = 0;
        for (int i = 1; i <= 13; i++) {
            sum += n / (int) Math.pow(5, i);
        }
        return sum;
    }
}
```

### 💡 Approach 2: Java[Searching - 6] : Interview Prep[Bootcamp] — [`Solution0793_PreimageSizeOfFactorialZeroesFunction_Approach2.java`](./Solution0793_PreimageSizeOfFactorialZeroesFunction_Approach2.java)

#### 📝 Explanation

**Intuition**

The number of trailing zeroes in `x!` depends on the number of factors of `5`.

There are always enough factors of `2`, so we only need to count factors of `5`.

For example:

`25!` has 6 trailing zeroes because `25 = 5 × 5`, so it contributes two factors of `5`.

Therefore:

The function `count(x)` is monotonically increasing:

This allows us to use **binary search**.

Instead of directly searching for all `x` such that:

we find:

Every value between these two boundaries has exactly `k` trailing zeroes.

Therefore:

---

**Approach**

**1. Count trailing zeroes**

The `count()` function calculates the number of trailing zeroes in `n!`.

We repeatedly divide `n` by `5`:

and add all the results.

For example:

So `25!` has 6 trailing zeroes.

---

**2. Find the first valid position**

The `first(k)` function finds the smallest `x` such that:

Because `count(x)` is monotonically increasing, we can use binary search.

For every `mid`:

If:

then `mid` might be the first valid position, so we keep `mid`:

Otherwise:

so `mid` is too small:

> **Note**
>
> We use `right = mid`, not `right = mid - 1`, because `mid` itself could be the first valid position.

---

**3. Why `first(k + 1)`?**

Suppose:

Then:

all have exactly `k` trailing zeroes.

Therefore:

values have exactly `k` trailing zeroes.

So:

---

**4. Important Observation**

`count(x)` does not always increase by exactly `1`.

For Example 2:

we have:

So the value `5` is skipped completely.

Therefore:

and:

There is no `x` such that:

For this problem, the answer is always either:

or:

---

**5. Edge Case: `k = 0`**

For:

there are no factors of `5`.

Therefore:

for all five values.

So the answer is:

---

**Dry Run**

**Input**

**Initially**

The main function calculates:

So we need to find `first(0)` and `first(1)`.

---

**Finding `first(0)`**

We need the first `x` such that:

Initial range:

**Iteration 1**

Calculate:

Condition:

So:

Current state:

**Iteration 2**

Calculate:

Condition:

So:

Current state:

**Iteration 3**

Calculate:

Condition:

So:

Now:

Binary search ends.

Therefore:

---

**Finding `first(1)`**

We need the first `x` such that:

Initial range:

**Iteration 1**

Calculate:

Condition:

So:

Current state:

**Iteration 2**

Calculate:

Condition:

So:

Current state:

**Iteration 3**

Calculate:

Condition:

So:

Now:

Binary search ends.

Therefore:

---

**Final Calculation**

We found:

Therefore:

The five valid values are:

Their factorials all have zero trailing zeroes.

**Final Output**

---

**Dry Run (Example 2) *(Just for my reference)**

The following illustration shows the complete step-by-step execution for **Example 2**.

<p align="center">

</p>

---

**Complexity**

**Time Complexity**

**O(log² k)**

The `first()` function performs a binary search, which takes:

iterations.

For every binary-search iteration, `count()` repeatedly divides the number by `5`, which takes:

time.

Therefore:

which is commonly written as:

The `first()` function is called twice, but constant factors are ignored.

---

**Space Complexity**

**Input Space + Output Space + Auxiliary Space**

**Input Space**

The input consists of a single integer `k`:

**Output Space**

The function returns a single integer:

**Auxiliary Space**

Only a few primitive variables are used for binary search and counting.

No additional data structures are required:

Therefore, the overall space complexity is:

---

**Java Code**

---

**If you found this solution helpful...**

If this explanation was **clear, well-structured, and easy to follow**, please consider giving it a **Thumbs Up**. Your support motivates me to keep sharing detailed and beginner-friendly solutions with the community.

**Stay Connected**

<p align="center">

</p>

_Explanation source: [original post](https://leetcode.com/problems/preimage-size-of-factorial-zeroes-function/solutions/8476051/)_

```java
import java.util.*;

public class Solution0793_PreimageSizeOfFactorialZeroesFunction_Approach2 {
    public int preimageSizeFZF(int k) {
        long left = first(k);
        long right = first((long) k + 1);
        return (int) (right - left);
    }

    private long first(long k) {
        long left = 0, right = 5 * (k + 1);

        while (left < right) {

            long mid = left + (right - left) / 2;

            if (count(mid) >= k) {
                right = mid;
            } else {
                left = mid + 1;
            }
        }

        return left;
    }

    private long count(long n) {
        long zeros = 0;

        while (n > 0) {
            n /= 5;
            zeros += n;
        }

        return zeros;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0793_PreimageSizeOfFactorialZeroesFunction_Approach1Test.java`](../../../../../../test/java/leetcode/binary_search/lc_0793_preimage_size_of_factorial_zeroes_function/java/Solution0793_PreimageSizeOfFactorialZeroesFunction_Approach1Test.java)
- [`Solution0793_PreimageSizeOfFactorialZeroesFunction_Approach2Test.java`](../../../../../../test/java/leetcode/binary_search/lc_0793_preimage_size_of_factorial_zeroes_function/java/Solution0793_PreimageSizeOfFactorialZeroesFunction_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
