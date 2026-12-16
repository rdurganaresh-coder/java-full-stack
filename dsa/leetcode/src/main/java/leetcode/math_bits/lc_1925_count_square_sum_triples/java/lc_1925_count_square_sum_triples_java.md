<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #1925 — Count Square Sum Triples

### *Bit Manipulation & Math · Math, Enumeration*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1925** | 🟢 Easy | Math, Enumeration | [`Solution1925_CountSquareSumTriples_Approach1.java`](./Solution1925_CountSquareSumTriples_Approach1.java) · [`Solution1925_CountSquareSumTriples_Approach2.java`](./Solution1925_CountSquareSumTriples_Approach2.java) · [`Solution1925_CountSquareSumTriples_Approach3.java`](./Solution1925_CountSquareSumTriples_Approach3.java) | [Open Problem](https://leetcode.com/problems/count-square-sum-triples/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

A **square triple** `(a,b,c)` is a triple where `a`, `b`, and `c` are **integers** and `a^2 + b^2 = c^2`.

Given an integer `n`, return _the number of**square triples** such that _`1 <= a, b, c <= n`.

**Example 1:**
    
    
    **Input:** n = 5
    **Output:** 2
    **Explanation** : The square triples are (3,4,5) and (4,3,5).
    

**Example 2:**
    
    
    **Input:** n = 10
    **Output:** 4
    **Explanation** : The square triples are (3,4,5), (4,3,5), (6,8,10), and (8,6,10).
    

**Constraints:**

  * `1 <= n <= 250`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution1925_CountSquareSumTriples_Approach1.java`](./Solution1925_CountSquareSumTriples_Approach1.java)

```java
import java.util.*;

public class Solution1925_CountSquareSumTriples_Approach1 {

    public int countTriples(int n) {
        int res = 0;
        // enumerate a and b
        for (int a = 1; a <= n; ++a) {
            for (int b = 1; b <= n; ++b) {
                // determine if it meets the requirements
                int c = (int) Math.sqrt(a * a + b * b + 1.0);
                if (c <= n && c * c == a * a + b * b) {
                    ++res;
                }
            }
        }
        return res;
    }
}
```

### 💡 Approach 2: Euclid's formula+ Euclidean Algo in O(n)|beats 100% — [`Solution1925_CountSquareSumTriples_Approach2.java`](./Solution1925_CountSquareSumTriples_Approach2.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
Consider the Diophatine Equation $a^2+b^2=c^2$. Pythagorean triple $(a, b, c)$ is primitive if $\gcd(a, b, c)=1$

Use **Euclid's formula** to find primitive Pythagorean triple $(a, b, c)$:

 $(a, b, c)=(s^2-t^2, 2st, s^2+t^2)$!
 where $s, t$ have different parities & $\gcd(s, t)=1$
 $(b, a, c)$ is other primitive Pythagorean triple.

The  triples $(ka, kb, kc)$ & $(kb, ka, kc)$ for $k=1,\cdots, \lfloor n/c\rfloor$  are the valid Pythagorean triples!
**Approach**

<!-- Describe your approach to solving the problem. -->
Provide 2 variants: They are different only the methods to compute gcd, let's focus on the main part.
1. let `cnt=0, int nsqrt=sqrt(n)`
2. Proceed the double loop to use the Euclid's formula to find all valid Pythagorean triple as follows:

3. 1st C++ computes the gcd by using a variant of Euclidean algorithm
4. 2nd C++ computes gcd by using a table which is really of $O(n)$ time.
5. Python code is done during the filming.
6. Add a C code by using table method computing gcd.
7. Add a Java
**Theorem for Euclid's Formula**

Let $a, b, c$ be postive integers satisfying the Diophatine equation $a^2+b^2=c^2$. This Pythagorean triple $(a, b, c)$ is primtive $\iff$
There exist postive intergers $s>t$ such that
- $s , t$ have different parities & $\gcd(s, t)=1$
- either $(a, b, c)=(s^2-t^2, 2st, s^2+t^2)$ or $(a, b, c)=( 2st,s^2-t^2, s^2+t^2)$
**Sketch of Proof for Theorem**

By substitutions of $(a, b, c)=(s^2-t^2, 2st, s^2+t^2)$ or $(a, b, c)=( 2st,s^2-t^2, s^2+t^2)$:
$$
(s^2-t^2)^2+(2st)^2
=s^4+2s^2t^2+t^4=(s^2+t^2)^2
$$
the triple $(a, b, c)$ is Pythagorean triple.
($\Leftarrow$) $s, t$ are coprime. Then $s^2, t^2$ are coprime. $s^2-t^2, s^2+t^2$ might have common factor 2; but $s , t$ have different parities, they must be coprime. So $\gcd(a, b, c)=1$
($\Rightarrow$) $\gcd(s, t)\not=1$ or $s, t$ have the same parity, So $\gcd(a, b, c)\not=1$ **Q.E.D.**
**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
$O(n\log n)\to O(n)$
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
$O(1)$
GCD table: $O(n)$
**Code |C++ Java 0ms**

**Code Euclid's formula+ GCD table|C, C++ 0ms**

**Python code|0ms**

_Explanation source: [original post](https://leetcode.com/problems/count-square-sum-triples/solutions/7399102/)_

```java
import java.util.*;

public class Solution1925_CountSquareSumTriples_Approach2 {
    public static int GCD(int x, int y){
        final int bx=Integer.numberOfTrailingZeros(x);
        final int by=Integer.numberOfTrailingZeros(y);
        final int bb=(bx<by)?bx:by;
        x>>=bx; y>>=by;
        for(int r; y>0; y=Math.min(y, r)){
            r=x%y;
            x=y;
            y=r;
        }
        return x<<bb;
    }
    static public int countTriples(int n) {
        int cnt=0;
        int nsqrt=(int)Math.sqrt((double)n);
        for (int s=2; s<=nsqrt; s++) {
            for (int t=1+(s&1); t<s; t+=2) {
                if (GCD(s, t)!=1) continue;

                int c=s*s+t*t;

                if (c>n) break;

                // k multiples: ka, kb, kc
                int kmax=n/c;
                // count (a,b,c) and (b,a,c)
                cnt+=2*kmax;
            }
        }
        return cnt;
    }
}
```

### 💡 Approach 3: 💤 You don't understand? You'll understand NOW! 💤 — [`Solution1925_CountSquareSumTriples_Approach3.java`](./Solution1925_CountSquareSumTriples_Approach3.java)

#### 📝 Explanation

> Important: When solving logical problems, especially on LeetCode, it is extremely important to understand every detail of the condition and keep all the necessary information in memory throughout the solution. This is the key to finding the right approach.

---

**<span style="color:#1E90FF">THE ESSENCE OF THE PROBLEM</span>**

We need to count all ordered pairs (a, b) where both are between 1 and n, such that a² + b² equals some perfect square c², and c is also between 1 and n.

**Key Insight:** This is essentially finding Pythagorean triples within a limited range. The simplest approach is to check every possible pair (a, b) and see if their sum of squares produces a perfect square c that's within bounds.

---

**EXAMPLES OF WORK**

**💠 **Example 1: n = 5**

**Analysis:**
- Check pairs from (1,1) to (5,5)
- (3,4): 3² + 4² = 9 + 16 = 25 → √25 = 5 (integer) and 5 ≤ 5 ✓
- (4,3): 4² + 3² = 16 + 9 = 25 → √25 = 5 (integer) and 5 ≤ 5 ✓
- No other pairs work
- **Answer:** 2

**💠 **Example 2: n = 10**

**Analysis:**
- From previous: (3,4,5) and (4,3,5) still work
- (6,8): 6² + 8² = 36 + 64 = 100 → √100 = 10 (integer) and 10 ≤ 10 ✓
- (8,6): 8² + 6² = 64 + 36 = 100 → √100 = 10 (integer) and 10 ≤ 10 ✓
- **Answer:** 4

**💠 **Example 3: n = 13**

**Analysis:**
- All from previous examples: (3,4,5), (4,3,5), (6,8,10), (8,6,10)
- Plus: (5,12,13) and (12,5,13)
- **Answer:** 6

---

**LINE-BY-LINE EXPLANATION OF THE CODE**

**<span style="color:#1E90FF">STEP 1: SETTING UP THE COUNTER</span>**

**What this means:**
- We start with `count = 0` because we haven't found any valid triples yet
- Every time we find a valid (a, b, c) combination, we'll increment this counter

**Simply put:** We're preparing to count how many valid Pythagorean triples we find.

---

**<span style="color:#1E90FF">STEP 2: THE OUTER LOOP FOR 'a'</span>**

**What's happening here:**
- `int a = 1` → Start with a = 1
- `a <= n` → Continue as long as a is ≤ n
- `a++` → Increase a by 1 after each iteration

**The point:** We need to check every possible value for the first number. Since n can be up to 250, this loop runs at most 250 times for the outer part.

**Example:** If n = 5, this loop checks a = 1, 2, 3, 4, 5

---

**<span style="color:#1E90FF">STEP 3: THE INNER LOOP FOR 'b'</span>**

**What's happening here:**
- For every fixed value of a, we check every possible b
- This creates all ordered pairs (a, b)
- Since we have nested loops, we check a total of n × n pairs

**Example:** When a = 3 and n = 5, this inner loop checks b = 1, 2, 3, 4, 5
- So we check: (3,1), (3,2), (3,3), (3,4), (3,5)

**Why both loops start at 1:** Because the problem says 1 ≤ a, b ≤ n

---

**<span style="color:#1E90FF">STEP 4: COMPUTING THE SUM OF SQUARES</span>**

**What's happening here:**
- `a * a` calculates a²
- `b * b` calculates b²
- `+` adds them together
- The result is stored in `c_sq` (c squared)

**Example:** If a = 3 and b = 4:
- a * a = 3 × 3 = 9
- b * b = 4 × 4 = 16
- c_sq = 9 + 16 = 25

**Simply put:** We're computing the value that would need to be a perfect square for (a, b, c) to be a Pythagorean triple.

---

**<span style="color:#1E90FF">STEP 5: CHECKING IF IT'S A PERFECT SQUARE</span>**

**What's happening here:**
- `Math.sqrt(c_sq)` calculates the square root of c_sq (returns a double)
- `(int)` converts that double to an integer by truncating the decimal part
- This gives us the largest integer ≤ the actual square root

**Example:**
- If c_sq = 25 → Math.sqrt(25) = 5.0 → (int) 5.0 = 5
- If c_sq = 26 → Math.sqrt(26) ≈ 5.099 → (int) 5.099 = 5

**The key insight:** If c_sq is a perfect square, then `c * c` will equal `c_sq`. If it's not a perfect square, then `c * c` will be less than `c_sq`.

---

**<span style="color:#1E90FF">STEP 6: VALIDATING THE TRIPLE</span>**

**Breaking down the condition:**
- **First part: `c * c == c_sq`** → Checks if c_sq is a perfect square
  - If c_sq = 25 and c = 5 → 5 × 5 = 25 ✓
  - If c_sq = 26 and c = 5 → 5 × 5 = 25 ≠ 26 ✗

- **Second part: `c <= n`** → Checks if c is within the allowed range
  - Even if we have a valid Pythagorean triple, c must be ≤ n
  - Example: n = 5, c = 5 ✓ but c = 13 ✗

**When both are true:** We've found a valid square triple, so we increment the counter.

**Example flow for a=3, b=4, n=5:**
- c_sq = 9 + 16 = 25
- c = (int)√25 = 5
- Check: 5×5 = 25 ✓ and 5 ≤ 5 ✓
- → count increases from 0 to 1

---

---

**🌐 Building a self-contained ecosystem from scratch, and also creating new algorithms/ideas.**

**Currently laying the **foundation**

- Writing the social **network core** in **C/Assembly**
  - my own **transcendent bridge at L2-L7 levels**
  - my own **onion router**, **firewall**, **cam_table (virtual)**, **lsm-tree** and etc.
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

_Explanation source: [original post](https://leetcode.com/problems/count-square-sum-triples/solutions/7399664/)_

```java
import java.util.*;

public class Solution1925_CountSquareSumTriples_Approach3 {
    public int countTriples(int n) {
        int count = 0;  // → Initialize counter to zero. This will hold our final answer.
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1925_CountSquareSumTriples_Approach1Test.java`](../../../../../../test/java/leetcode/math_bits/lc_1925_count_square_sum_triples/java/Solution1925_CountSquareSumTriples_Approach1Test.java)
- [`Solution1925_CountSquareSumTriples_Approach2Test.java`](../../../../../../test/java/leetcode/math_bits/lc_1925_count_square_sum_triples/java/Solution1925_CountSquareSumTriples_Approach2Test.java)
- [`Solution1925_CountSquareSumTriples_Approach3Test.java`](../../../../../../test/java/leetcode/math_bits/lc_1925_count_square_sum_triples/java/Solution1925_CountSquareSumTriples_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
