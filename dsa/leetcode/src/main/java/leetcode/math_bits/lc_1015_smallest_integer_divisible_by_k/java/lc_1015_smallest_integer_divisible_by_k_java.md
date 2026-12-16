<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #1015 — Smallest Integer Divisible by K

### *Bit Manipulation & Math · Hash Table, Math, Pigeonhole Principle*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1015** | 🟡 Medium | Hash Table, Math, Pigeonhole Principle | [`Solution1015_SmallestIntegerDivisibleByK_Approach1.java`](./Solution1015_SmallestIntegerDivisibleByK_Approach1.java) · [`Solution1015_SmallestIntegerDivisibleByK_Approach2.java`](./Solution1015_SmallestIntegerDivisibleByK_Approach2.java) · [`Solution1015_SmallestIntegerDivisibleByK_Approach3.java`](./Solution1015_SmallestIntegerDivisibleByK_Approach3.java) | [Open Problem](https://leetcode.com/problems/smallest-integer-divisible-by-k/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given a positive integer `k`, you need to find the **length** of the **smallest** positive integer `n` such that `n` is divisible by `k`, and `n` only contains the digit `1`.

Return _the**length** of _`n`. If there is no such `n`, return -1.

**Note:** `n` may not fit in a 64-bit signed integer.

**Example 1:**
    
    
    **Input:** k = 1
    **Output:** 1
    **Explanation:** The smallest answer is n = 1, which has length 1.
    

**Example 2:**
    
    
    **Input:** k = 2
    **Output:** -1
    **Explanation:** There is no such positive integer n divisible by 2.
    

**Example 3:**
    
    
    **Input:** k = 3
    **Output:** 3
    **Explanation:** The smallest answer is n = 111, which has length 3.
    

**Constraints:**

  * `1 <= k <= 10^5`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution1015_SmallestIntegerDivisibleByK_Approach1.java`](./Solution1015_SmallestIntegerDivisibleByK_Approach1.java)

```java
import java.util.*;

public class Solution1015_SmallestIntegerDivisibleByK_Approach1 {
    public int smallestRepunitDivByK(int K) {
        int remainder = 0;
        for (int length_N = 1; length_N <= K; length_N++) {
            remainder = (remainder * 10 + 1) % K;
            if (remainder == 0) {
                return length_N;
            }
        }
        return -1;
    }
}
```

### 💡 Approach 2: ☠️Super Duper Easy Solution☠️ Just Remainder Trick 🔥🔥 — [`Solution1015_SmallestIntegerDivisibleByK_Approach2.java`](./Solution1015_SmallestIntegerDivisibleByK_Approach2.java)

#### 📝 Explanation

**Intuition**

We want the smallest number made only of 1s (like 1, 11, 111, 1111...) that is divisible by k.

We can’t actually build numbers like 1, 11, 111… because they grow extremely fast.
To check divisibility, we don’t need the whole number ,we just need the remainder.

Also, there’s one simple observation:
Any number made only of 1’s always ends with 1, so it can never be divisible by 2 or 5.
That means if k has 2 or 5 as a factor, we already know the answer is -1.

Instead of creating the actual number, we grow it one digit at a time just by tracking its remainder.

If the current remainder is rem and we append another 1, the new remainder becomes:
rem = (rem * 10 + 1) % k

This is basically simulating the numbers 1, 11, 111, 1111… but without ever storing the full value.

Now, why do we only loop up to k times?
Because there are only k possible remainders: 0, 1, 2, ..., k-1.

If we go beyond k steps, some remainder will repeat, which means we’ve entered a cycle and will never reach a remainder of 0.

So if we don’t hit 0 within those k checks, it’s never going to happen.

just return -1 at the end.
**Approach**

If k == 1 → answer is 1.
If k is divisible by 2 or 5 → return -1.

Start with remainder 0.

For each length i from 1 to k:

Update remainder:
rem = (rem * 10 + 1) % k

If remainder becomes 0, we found the answer → return i.

If we finish the loop, no such number made only of 1s exists → return -1.

**Complexity**

- Time complexity: O(k)

- Space complexity: O(1)

_Explanation source: [original post](https://leetcode.com/problems/smallest-integer-divisible-by-k/solutions/7372933/)_

```java
import java.util.*;

public class Solution1015_SmallestIntegerDivisibleByK_Approach2 {
    public int smallestRepunitDivByK(int k) {
        if(k==1) return 1;

        // Numbers made of only 1s can NEVER be divisible by 2 or 5
        if(k%2==0 || k%5==0) return -1;

        int rem = 0;
        for(int i=1;i<=k;i++){
            rem = (rem*10+1)%k;
            if(rem==0) return i;
        }
        return -1;
    }
}
```

### 💡 Approach 3: r=(10*r+1)%k for k coprime to 2, 5|beats 100% — [`Solution1015_SmallestIntegerDivisibleByK_Approach3.java`](./Solution1015_SmallestIntegerDivisibleByK_Approach3.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
Find the pattern to compute. It's never seen before!
If k is a multple of 2 or 5, it's impossible to find the $x=1111\cdots 111$ such that x is divisible by k.

Suppose there is some such $x_i$ satisfying $x_i \pmod{ k}=r$, Since the next $x_{i+1}=10x_i+1$, it's clear $x_{i+1}\pmod{k}=10r+1\pmod{k}$. Since k is coprime to 10 (coprime to 2, 5), We can find $j$ such that $x_j\pmod{k}=0$

*Implementations: C++ Py3 Java C Rust*
**Approach**

<!-- Describe your approach to solving the problem. -->
1. Declare the global C-array `int X[6]={1,11,111,1111,11111, 111111}`
2. When k is not coprime to 10 return -1.
3. Use binary search to find the least x in X with length `len0` such that `k<=x` & compute `r=x%k`
4. if `r==0` return `len0`
5. Use a loop to finish the job

6. Python uses the similar idea in C++
7. Simplify the C++ code by removing the part for binary search, & set r=1 initially.
8. Add Java C Rust codes.
**Proof of len0<=k if gcd(k, 10)>1**

Let  $k$ be given with $\gcd(k, 10)=1$. Suppose there are 2 distinct remainders $r, r'$ such that
$10r+1\equiv 10r'+1 \pmod{k}$ which means the loop will never stop.
Then $10(r-r')\equiv 0 \pmod{k}$
Since $\gcd(k, 10)=1$ there exists a modular inverse integer $inv=10^{-1}\pmod{k}$
Hence $(r-r')\equiv10^{-1}10(r-r')\pmod{k}$
Therefore $r\equiv r'\pmod{k}$ a contradiction.
Since there are  $k$ distinct equivalent classes, the loop will terminate at most k steps.
 **Q.E.D.**
**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
$O(k)$
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
1st : $O(1)$
2nd: $O(k)$
**Code| 1st C++ 0ms| 2nd C++ 1ms**

**Python written in the video**

**simple version|C++ C Rust 0ms|Java 1ms**

_Explanation source: [original post](https://leetcode.com/problems/smallest-integer-divisible-by-k/solutions/7372514/)_

```java
import java.util.*;

public class Solution1015_SmallestIntegerDivisibleByK_Approach3 {
    public int smallestRepunitDivByK(int k) {
        if ( (k&1)==0|| k%5==0) return -1; 
        if (k==1) return 1; 
        int r=1;        
        for(int len0=2; ; len0++){
            r=(10*r+1)%k;
            if (r==0) return len0;
        }
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1015_SmallestIntegerDivisibleByK_Approach1Test.java`](../../../../../../test/java/leetcode/math_bits/lc_1015_smallest_integer_divisible_by_k/java/Solution1015_SmallestIntegerDivisibleByK_Approach1Test.java)
- [`Solution1015_SmallestIntegerDivisibleByK_Approach2Test.java`](../../../../../../test/java/leetcode/math_bits/lc_1015_smallest_integer_divisible_by_k/java/Solution1015_SmallestIntegerDivisibleByK_Approach2Test.java)
- [`Solution1015_SmallestIntegerDivisibleByK_Approach3Test.java`](../../../../../../test/java/leetcode/math_bits/lc_1015_smallest_integer_divisible_by_k/java/Solution1015_SmallestIntegerDivisibleByK_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
