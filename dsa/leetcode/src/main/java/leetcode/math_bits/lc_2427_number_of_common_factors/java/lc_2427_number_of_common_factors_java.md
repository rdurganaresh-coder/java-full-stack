<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #2427 — Number of Common Factors

### *Bit Manipulation & Math · Math, Enumeration, Number Theory, Euclidean Algorithm, Greatest Common Divisor*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2427** | 🟢 Easy | Math, Enumeration, Number Theory, Euclidean Algorithm, Greatest Common Divisor | [`Solution2427_NumberOfCommonFactors.java`](./Solution2427_NumberOfCommonFactors.java) | [Open Problem](https://leetcode.com/problems/number-of-common-factors/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given two positive integers `a` and `b`, return _the number of**common** factors of _`a` _and_`b`.

An integer `x` is a **common factor** of `a` and `b` if `x` divides both `a` and `b`.

**Example 1:**
    
    
    **Input:** a = 12, b = 6
    **Output:** 4
    **Explanation:** The common factors of 12 and 6 are 1, 2, 3, 6.
    

**Example 2:**
    
    
    **Input:** a = 25, b = 30
    **Output:** 2
    **Explanation:** The common factors of 25 and 30 are 1, 5.
    

**Constraints:**

  * `1 <= a, b <= 1000`

---

## ☕ Java Solutions

### 💡 Approach 1: 💤 You don't understand? You'll understand NOW! 💤 — [`Solution2427_NumberOfCommonFactors.java`](./Solution2427_NumberOfCommonFactors.java)

#### 📝 Explanation

> Important: When solving logical problems, especially on LeetCode, it is extremely important to understand every detail of the condition and keep all the necessary information in memory throughout the solution. This is the key to finding the right approach.

---

**<span style="color:#1E90FF">THE ESSENCE OF THE PROBLEM</span>**

We have two positive integers **a** and **b** (up to 1000 each). Our task is to count how many integers **x** divide both **a** and **b** without leaving a remainder. In other words, we need the number of common factors (or common divisors) of the two numbers.

**Key Insight:** Instead of checking every number from 1 to min(a, b) — which is fine for small limits but wouldn't scale — we can use a much smarter observation. Every common divisor of **a** and **b** is also a divisor of their **greatest common divisor (GCD)**. So if we first compute the GCD, the problem reduces to simply counting the divisors of that single number.

---

Let’s break it down: if **g = gcd(a, b)**, then any number that divides both **a** and **b** must also divide **g**. And conversely, any divisor of **g** automatically divides both **a** and **b** (because **g** itself divides them). So the set of common factors is exactly the set of divisors of **g**.

Now counting divisors of a number efficiently is a well‑known trick: we only need to check up to the square root. For each divisor **i** we find, we get a pair **(i, g/i)** — both are divisors, unless **i == g/i** (i.e., perfect square). That way we count all of them in **O(√g)** time.

---

**EXAMPLES OF WORK**

**💠 **Example 1**

- GCD(12, 6) = 6
- Divisors of 6: 1, 2, 3, 6 → count = 4
- **Output:** 4

**💠 **Example 2**

- GCD(25, 30) = 5
- Divisors of 5: 1, 5 → count = 2
- **Output:** 2

**💠 **Example 3 (edge)**

- GCD(1, 1) = 1
- Divisors of 1: just 1 → count = 1
- **Output:** 1

---

**LINE-BY-LINE EXPLANATION OF THE CODE**

**<span style="color:#1E90FF">STEP 1: COMPUTE THE GCD</span>**

**What's happening here:**
- This is the classic Euclidean algorithm, one of the oldest and most efficient ways to find the GCD.
- The idea: `gcd(a, b) = gcd(b, a % b)`. We repeatedly take remainders until one of the numbers becomes zero; the other is the GCD.
- Example: `gcd(12, 6)` → `6 != 0` → `temp = 6`, `b = 12 % 6 = 0`, `a = 6` → loop ends, return 6.
- It runs in **O(log(min(a, b)))** – lightning fast even for huge numbers.

---

**<span style="color:#1E90FF">STEP 2: MAIN METHOD – SETUP</span>**

**What's happening here:**
- First we call our helper to compute the GCD and store it in `common_max`.
- We set `count = 0` – we'll increment it every time we find a divisor.

---

**<span style="color:#1E90FF">STEP 3: COUNT DIVISORS UP TO SQUARE ROOT</span>**

**What's happening here:**
- We loop from 1 to √(common_max). Why only up to the square root? Because divisors come in pairs: if `i` divides `n`, then `n/i` also divides `n`. One of them is ≤ √n, the other ≥ √n.
- For each `i` that divides `common_max`:
  - We always count `i` itself.
  - Then we check if `i` is not equal to `common_max / i` (i.e., it's not the exact square root). If they're different, we also count the counterpart.
- This way we count every divisor exactly once.

**Example with `common_max = 12`:**
- i=1 → 12%1==0 → count++ (1) → 1 != 12/1 → count++ (12)
- i=2 → 12%2==0 → count++ (2) → 2 != 6 → count++ (6)
- i=3 → 12%3==0 → count++ (3) → 3 != 4 → count++ (4)
- i=4 > √12 ≈ 3.46 → loop stops
Result: count = 6 (divisors of 12: 1,2,3,4,6,12 – that's six)

---

**<span style="color:#1E90FF">STEP 4: RETURN THE ANSWER</span>**

**What's happening here:**
- After the loop, `count` holds the total number of divisors of the GCD, which is precisely the number of common factors of `a` and `b`.
- We return it directly – no extra processing needed.

---

---

**🌐 Building a self-contained ecosystem from scratch, and also creating new algorithms/ideas.**

**Currently laying the **foundation**

- Writing the social **network core** in **C/Assembly**
  - my own **transcendent bridge at L2-L7 levels**
  - my own **onion router**, **in-memory db**, **firewall**, **cam_table (virtual)**, **lsm-tree** and etc.
- Writing secure **memset**, **malloc/calloc**, **msgid_cache**.

**...and much more**

**The channel will feature**

- Deep **breakdowns** of topics from **books/articles** etc.
- **Details** of **security/cryptography** implementation
- **Algorithm** explanations (**CLRS** in practice)
- **IEEE/RFC** and standards breakdowns
- Regular progress reports

**🔗 [Telegram (RUS)](https://t.me/dima853_code) | 🔗 [Telegram (ENG)](https://t.me/dima853_eng)**

*Currently also working on my own algorithms: data integrity verification, complex-unpredictable PRG, etc.*

_Explanation source: [original post](https://leetcode.com/problems/number-of-common-factors/solutions/7647244/)_

```java
import java.util.*;

public class Solution2427_NumberOfCommonFactors {
    public int commonFactors(int a, int b) {
        int common_max = gcd(a, b);   // → Get the greatest common divisor
        int count = 0;                 // → Initialize counter for common factors
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2427_NumberOfCommonFactorsTest.java`](../../../../../../test/java/leetcode/math_bits/lc_2427_number_of_common_factors/java/Solution2427_NumberOfCommonFactorsTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
