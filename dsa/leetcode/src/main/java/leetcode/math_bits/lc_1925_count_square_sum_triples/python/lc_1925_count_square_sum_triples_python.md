[← Back to Bit Manipulation & Math](../../README.md)

# 🧩 #1925 — Count Square Sum Triples (Python)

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

## 🐍 Python Solutions

**Python tests:** [`Solution1925_CountSquareSumTriples_Approach1_test.py`](../../../../../../test/python/math_bits/lc_1925_count_square_sum_triples/Solution1925_CountSquareSumTriples_Approach1_test.py) · [`Solution1925_CountSquareSumTriples_Approach2_test.py`](../../../../../../test/python/math_bits/lc_1925_count_square_sum_triples/Solution1925_CountSquareSumTriples_Approach2_test.py) · [`Solution1925_CountSquareSumTriples_Approach3_test.py`](../../../../../../test/python/math_bits/lc_1925_count_square_sum_triples/Solution1925_CountSquareSumTriples_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution1925_CountSquareSumTriples_Approach1.py`](./Solution1925_CountSquareSumTriples_Approach1.py)

```python
from math import sqrt


class Solution1925_CountSquareSumTriples_Approach1:
    def countTriples(self, n: int) -> int:
        res = 0
        # enumerate a and b
        for a in range(1, n + 1):
            for b in range(1, n + 1):
                # determine if it meets the requirements
                c = int(sqrt(a**2 + b**2 + 1))
                if c <= n and c**2 == a**2 + b**2:
                    res += 1
        return res
```

### 🐍 Python 2: Euclid's formula+ Euclidean Algo in O(n)|beats 100% — [`Solution1925_CountSquareSumTriples_Approach2.py`](./Solution1925_CountSquareSumTriples_Approach2.py)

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

```python
class Solution1925_CountSquareSumTriples_Approach2:
    def countTriples(self, n: int) -> int:
        cnt=0
        nsqrt=int(sqrt(n))
        for s in range(2, nsqrt+1):
            for t in range((s&1)+1, s, 2):
                if gcd(s,t)!=1: continue
                c=s*s+t*t
                if c>n: break
                k=n//c
                cnt+=2*k
        return cnt
```

### 🐍 Python 3: 🐍 BEST Solution🔥 | BEATS 100% Solutions | Clear Easy Explanation | O(n²) Time — [`Solution1925_CountSquareSumTriples_Approach3.py`](./Solution1925_CountSquareSumTriples_Approach3.py)

#### 📝 Explanation

**Solution 🎯**

---

**🧠 Intuition**

When I first saw this problem, I thought: **"This is the classic Pythagorean theorem problem!"** 🎯

**The Core Challenge:**
Count all valid Pythagorean triples (a, b, c) where:
- a² + b² = c²
- All values ≤ n 💡

**Key Insight #1:**
A Pythagorean triple needs 3 positive integers where the sum of squares of two numbers equals the square of the third! ✨

**Key Insight #2:**
If we precompute all perfect squares up to n², we can check in O(1) time whether a sum is a perfect square! 🔍

**Key Insight #3:**
For each valid triple (a, b, c), we count it twice because both (a, b, c) and (b, a, c) are valid! 💪

My algorithmic intuition screams: **"Precompute squares, check all pairs, use hash set for fast lookup!"** 🎪

---

**🛠️ Approach**

**"Let me unveil this elegant Pythagorean triple counting strategy..."**

**🏗️ The Strategic Framework**

**Core Principle:** Precompute perfect squares, iterate through all pairs (a, b), and check if a² + b² forms a perfect square! 🎯

**The Algorithm Flow**

**1. **Precompute Perfect Squares**

**2. **Iterate Through All Pairs**

**3. **Count Valid Triples**

---

**🎭 The Mathematical Magic**

**State Transitions**

**Why This Works**

---

**📝 Step-by-Step Walkthrough**

**Example:** n = 5

**Grid Visualization**

**Execution Flow**

**📌 STEP 1: Precompute Perfect Squares**

**📌 STEP 2: Check Pair (i=3, j=4)**

**Visual:**

**📌 STEP 3: Continue Checking Other Pairs**

**Why the Answer is 2**

---

**⚡ Complexity**

**⏰ Time Complexity: **O(n²)**

- **Precompute squares:** O(n) to create the set
- **Nested loops:** O(n²) to check all pairs
- **Hash set lookup:** O(1) per check
- **Total:** O(n) + O(n²) = **O(n²)** ⚡

**💾 Space Complexity: **O(n)**

- **sq set:** O(n) to store n perfect squares
- **Variables:** O(1) for counters
- **Total:** **O(n)** 🎯

---

**🎯 Visual Algorithm Flow**

---

**🏆 Why This Solution is Brilliant**

✅ **Hash Set Efficiency:** O(1) lookup for perfect squares! 🚀
✅ **Precomputation:** Avoids repeated square calculations! 💾
✅ **Smart Iteration:** i < j avoids duplicate pair checks! ⚡
✅ **Correct Counting:** Properly counts both orderings! 📊
✅ **Clear Logic:** Easy to understand the checking! 🎯
✅ **Optimal:** Can't avoid checking all pairs! 🔄

---

**🎓 Master's Pattern Recognition Wisdom**

**"This problem beautifully demonstrates the power of precomputation and hash sets! The key insight is recognizing that we can trade space for time by storing all perfect squares. Instead of computing square roots repeatedly (which may have precision issues), we use a hash set for instant verification. The careful handling of counting both orderings (a,b,c) and (b,a,c) shows attention to the problem's requirements. This is a perfect example of how simple data structures can make brute force elegant!"** 🔑✨

---

**🔑 Key Insights Explained**

**Insight #1: Why Precompute Squares?**

**Insight #2: The Iteration Strategy**

**Insight #3: Why Add 2?**

**Insight #4: The Perfect Square Check**

---

**🎓 Professor's Pro Tips**

**🔑 Tip #1: Understanding the Problem**

**🔑 Tip #2: Why Hash Set is Perfect**

**🔑 Tip #3: Edge Cases to Consider**

**🔑 Tip #4: Optimization Potential**

---

**🌟 The Algorithmic Philosophy**

**"Sometimes the best solution combines simple data structures with mathematical insight!"**

✨ **Precomputation** eliminates repeated work
💾 **Hash sets** provide instant verification
🎯 **Smart iteration** avoids duplicates
🔑 **Careful counting** handles orderings correctly

**Clean code beats complex optimizations!** 🚀

---

**💡 Alternative Perspective**

Think of this problem as **"treasure hunting in number space"**:

This is like searching a grid where treasures (perfect squares) are pre-marked on a map!

**Hash sets are your treasure map! 🗺️✨**

---

**Happy Coding! May your triangles always be right-angled!** 🎯✨

_Explanation source: [original post](https://leetcode.com/problems/count-square-sum-triples/solutions/7399163/)_

```python
class Solution1925_CountSquareSumTriples_Approach3(object):
    def countTriples(self, n):
        """
        Count Pythagorean triples where a² + b² = c² and a,b,c ≤ n

        :type n: int
        :rtype: int
        """
        sq = {i*i for i in range(1, n+1)}  # precompute all perfect squares
        r = 0                               # total triple count

        # 🔄 CHECK ALL PAIRS: For each possible (a,b) combination
        for i in range(1, n+1):
            temp = i*i                      # a²
            for j in range(i+1, n+1):
                s = temp + j*j              # a² + b²

                # ✅ VERIFY: Check if sum is a perfect square
                if s in sq:
                    r += 2                  # count both (a,b,c) and (b,a,c)

        return r
```
