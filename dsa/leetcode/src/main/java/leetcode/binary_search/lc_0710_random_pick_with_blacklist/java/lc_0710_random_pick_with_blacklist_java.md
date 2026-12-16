<a id="top"></a>

[← Back to Binary Search](../../README.md)

<div align="center">

# 🧩 #710 — Random Pick with Blacklist

### *Binary Search · Array, Hash Table, Math, Binary Search, Sorting, Randomized*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#710** | 🔴 Hard | Array, Hash Table, Math, Binary Search, Sorting, Randomized | [`Solution0710_RandomPickWithBlacklist.java`](./Solution0710_RandomPickWithBlacklist.java) | [Open Problem](https://leetcode.com/problems/random-pick-with-blacklist/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an integer `n` and an array of **unique** integers `blacklist`. Design an algorithm to pick a random integer in the range `[0, n - 1]` that is **not** in `blacklist`. Any integer that is in the mentioned range and not in `blacklist` should be **equally likely** to be returned.

Optimize your algorithm such that it minimizes the number of calls to the **built-in** random function of your language.

Implement the `Solution` class:

  * `Solution(int n, int[] blacklist)` Initializes the object with the integer `n` and the blacklisted integers `blacklist`.
  * `int pick()` Returns a random integer in the range `[0, n - 1]` and not in `blacklist`.



**Example 1:**
    
    
    **Input**
    ["Solution", "pick", "pick", "pick", "pick", "pick", "pick", "pick"]
    [[7, [2, 3, 5]], [], [], [], [], [], [], []]
    **Output**
    [null, 0, 4, 1, 6, 1, 0, 4]
    
    **Explanation**
    Solution solution = new Solution(7, [2, 3, 5]);
    solution.pick(); // return 0, any integer from [0,1,4,6] should be ok. Note that for every call of pick,
                     // 0, 1, 4, and 6 must be equally likely to be returned (i.e., with probability 1/4).
    solution.pick(); // return 4
    solution.pick(); // return 1
    solution.pick(); // return 6
    solution.pick(); // return 1
    solution.pick(); // return 0
    solution.pick(); // return 4
    

**Constraints:**

  * `1 <= n <= 10^9`
  * `0 <= blacklist.length <= min(10^5, n - 1)`
  * `0 <= blacklist[i] < n`
  * All the values of `blacklist` are **unique**.
  * At most `2 * 10^4` calls will be made to `pick`.

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution0710_RandomPickWithBlacklist.java`](./Solution0710_RandomPickWithBlacklist.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Intuition**

First of all, let\'s forget about random calls minimization requirement, this problem can be interesting even without this requirement.

Assume that we need to pick up random integer $x$ such that $0 \\leq x < n$ and we have $k$ blocked integers. So, we have $n - k$ allowed integers.
We have 2 cases:
1. if $n - k < k$ then we can find all allowed integers and then just randomly pick up them
2. if $n - k >= k$ then number of allowed integers can be too large (e.g when $n = 1e9$). But when we\'ll randomly pick up integers from range $[0, n)$ then probability to pick up blocked number will be equal to $k/n \\leq 1/2$. So, we can randomly pick up numbers, and ***on average*** it will require only constant number of random calls ($\\mathrm{avg} \\leq 2$, see proof below)

**Approach**

One can easiliy implement solution using algorithm description from the Intuition section.

But we need to prove that case 2 will have average pick time $O(1)$.
Let\'s assume that $q$ is blocked numbers fraction ($q = k/n
\\leq 1/2$)
What will be probability of the event: we called random generator $i$ times in single `pick` in order to generate allowed number?
It will be $p(i) = q^{i-1} (1-q)$ (we randomly selected blocked numbers for the first $i-1$ attempts, and on $i$-th attempt we picked up allowed number). Let\'s calculate expected time for `pick` procedure:
$$
\\mathsf{E} [\\mathrm{pick \\; time }]
    = \\sum\\limits_{i = 1}^{\\infty} i \\; p(i)
    = \\sum\\limits_{i = 1}^{\\infty} i \\; q^{i-1} (1 - q)
    = \\frac{1}{(1-q)^2} (1 - q)
    = \\frac{1}{1-q}

$$
$$
\\;\\;\\;\\;\\;\\; \\left| \\;
\\sum\\limits_{i = 1}^{\\infty} i \\; q^{i-1}
    = \\frac{\\partial}{\\partial q}\\left(
            \\sum\\limits_{i = 0}^{\\infty} q^{i} \\right)
    = \\frac{\\partial}{\\partial q}\\left( \\frac{1}{1-q} \\right)
    = \\frac{1}{(1-q)^2}
\\right.
$$
So, on average we will use $\\frac{1}{1-q}$ random calls in case 2, and because $q \\leq 1/2$ in this case we\'ll use on average no more than $2$ random calls.

**Complexity**

- Time complexity: init - $O(k)$, pick - $O(1)$

- Space complexity: $O(k)$

_Explanation source: [original post](https://leetcode.com/problems/random-pick-with-blacklist/solutions/4296646/)_

```java
import java.util.*;

public class Solution0710_RandomPickWithBlacklist {

    public Solution0710_RandomPickWithBlacklist(int n, int[] blacklist) {
        
    }
    
    public int pick() {
        
    }
}

/**
 * Your Solution object will be instantiated and called as such:
 * Solution obj = new Solution0710_RandomPickWithBlacklist(n, blacklist);
 * int param_1 = obj.pick();
 */
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0710_RandomPickWithBlacklistTest.java`](../../../../../../test/java/leetcode/binary_search/lc_0710_random_pick_with_blacklist/java/Solution0710_RandomPickWithBlacklistTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
