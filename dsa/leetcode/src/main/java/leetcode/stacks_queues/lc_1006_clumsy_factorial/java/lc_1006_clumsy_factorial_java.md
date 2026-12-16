<a id="top"></a>

[← Back to Stacks & Queues](../../README.md)

<div align="center">

# 🧩 #1006 — Clumsy Factorial

### *Stacks & Queues · Math, Stack, Simulation*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1006** | 🟡 Medium | Math, Stack, Simulation | [`Solution1006_ClumsyFactorial_Approach1.java`](./Solution1006_ClumsyFactorial_Approach1.java) · [`Solution1006_ClumsyFactorial_Approach2.java`](./Solution1006_ClumsyFactorial_Approach2.java) · [`Solution1006_ClumsyFactorial_Approach3.java`](./Solution1006_ClumsyFactorial_Approach3.java) | [Open Problem](https://leetcode.com/problems/clumsy-factorial/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

The **factorial** of a positive integer `n` is the product of all positive integers less than or equal to `n`.

  * For example, `factorial(10) = 10 * 9 * 8 * 7 * 6 * 5 * 4 * 3 * 2 * 1`.



We make a **clumsy factorial** using the integers in decreasing order by swapping out the multiply operations for a fixed rotation of operations with multiply `'*'`, divide `'/'`, add `'+'`, and subtract `'-'` in this order.

  * For example, `clumsy(10) = 10 * 9 / 8 + 7 - 6 * 5 / 4 + 3 - 2 * 1`.



However, these operations are still applied using the usual order of operations of arithmetic. We do all multiplication and division steps before any addition or subtraction steps, and multiplication and division steps are processed left to right.

Additionally, the division that we use is floor division such that `10 * 9 / 8 = 90 / 8 = 11`.

Given an integer `n`, return _the clumsy factorial of_`n`.

**Example 1:**
    
    
    **Input:** n = 4
    **Output:** 7
    **Explanation:** 7 = 4 * 3 / 2 + 1
    

**Example 2:**
    
    
    **Input:** n = 10
    **Output:** 12
    **Explanation:** 12 = 10 * 9 / 8 + 7 - 6 * 5 / 4 + 3 - 2 * 1
    

**Constraints:**

  * `1 <= n <= 10^4`

---

## ☕ Java Solutions

### 💡 Approach 1: 💤 You don't understand? You'll understand NOW! 💤 — [`Solution1006_ClumsyFactorial_Approach1.java`](./Solution1006_ClumsyFactorial_Approach1.java)

#### 📝 Explanation

> Important: When solving logical problems, especially on LeetCode, it is extremely important to understand every detail of the condition and keep all the necessary information in memory throughout the solution. This is the key to finding the right approach.

---

**<span style="color:#1E90FF">THE ESSENCE OF THE PROBLEM</span>**

We need to evaluate an expression where we take numbers from N down to 1 and apply operations in a repeating cycle: multiply (*), divide (/), add (+), subtract (-). The tricky part is that we must respect the standard order of operations - multiplication and division come before addition and subtraction, and all operations are performed from left to right with integer division rounding down.

**Key Insight:** Instead of actually building and evaluating the complex expression, we can find a mathematical pattern that depends only on N modulo 4.

---

The pattern becomes clear once N reaches 5 or more. It's like the expression has a natural rhythm that repeats every 4 numbers, and most of the terms cancel each other out in a predictable way.

> We need to compute `clumsy(N)` which expands to something like `N * (N-1) / (N-2) + (N-3) - (N-4) * (N-5) / (N-6) + ...` and so on. But instead of evaluating this mess, we can just look at what happens when you simplify it.

For N ≥ 5, the expression naturally groups into chunks of 4 operations, and after working through the math, you find that the result follows a simple pattern based on N mod 4:
- If N mod 4 == 0 → result = N + 1
- If N mod 4 == 1 or 2 → result = N + 2
- If N mod 4 == 3 → result = N - 1

---

**EXAMPLES OF WORK**

**💠 **Example 1: N = 4**

**💠 **Example 2: N = 5**

**💠 **Example 3: N = 10**

---

**LINE-BY-LINE EXPLANATION OF THE CODE**

**<span style="color:#1E90FF">STEP 1: HANDLING SMALL CASES</span>**

**What's happening here:**
- For N = 1, there's just the number 1 → `1`
- For N = 2, it's simply `2 * 1` → `2`
- For N = 3, it's `3 * 2 / 1` = `6 / 1` → `6`
- For N = 4, it's `4 * 3 / 2 + 1` = `12 / 2 + 1` = `6 + 1` → `7`

**Why this matters:** These small cases don't fit the general pattern we'll discover for larger N, so we handle them separately. Think of it like learning to walk before you run - we handle the simple cases explicitly before tackling the general pattern.

---

**<span style="color:#1E90FF">STEP 2: THE MODULO PATTERN FOR N ≥ 5</span>**

**What's happening here:**
- `N % 4 == 0` → When N is divisible by 4, the result is N + 1
- `N % 4 <= 2` → When N leaves remainder 1 or 2 when divided by 4, result is N + 2
- Otherwise (remainder 3) → result is N - 1

**The mathematical insight behind this:**
When N is large (≥ 5), the expression breaks into groups of 4 terms each:

Each group simplifies to approximately 2, and they mostly cancel out. What remains depends on how many complete groups we have and what's left at the end.

**Example breakdown for N = 8 (8 % 4 == 0):**

**Example breakdown for N = 7 (7 % 4 == 3):**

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

_Explanation source: [original post](https://leetcode.com/problems/clumsy-factorial/solutions/7404521/)_

```java
import java.util.*;

public class Solution1006_ClumsyFactorial_Approach1 {
    public int clumsy(int N) {
        if (N == 1) return 1;
        if (N == 2) return 2;
        if (N == 3) return 6;
        if (N == 4) return 7;

        if (N % 4 == 0) return N + 1;
        if (N % 4 <= 2) return N + 2;
        return N - 1;
    }
}
```

### 💡 Approach 2: Factorial Went Rogue and Chose Violence (* / + -)😂 — [`Solution1006_ClumsyFactorial_Approach2.java`](./Solution1006_ClumsyFactorial_Approach2.java)

#### 📝 Explanation

**Intuition**

Clumsy factorial follows a repeating pattern of operations * / + -, where multiplication and division must be evaluated before addition and subtraction. To respect operator precedence, we need a way to delay + and - operations.
**Approach**

Start from n and iterate downward. Use a stack to immediately resolve * and / by popping the top element, while + is handled by pushing the number and - by pushing its negative. Finally, sum all stack values to get the result.
**Complexity**

- Time complexity:$$O(n)$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:$$O(n)$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/clumsy-factorial/solutions/7550703/)_

```java
import java.util.*;

public class Solution1006_ClumsyFactorial_Approach2 {
    public int clumsy(int n) {
        Stack<Integer> stack = new Stack<>();

        stack.push(n);
        int idx = 1;
        for(int i = n-1; i>0; i--){
            if(idx == 1){
                stack.push(stack.pop() * i);
            }
            else if(idx == 2){
                stack.push(stack.pop() / i);
            }
            else if(idx == 3){
                stack.push(i);
            }
            else{
                stack.push(-i);
                idx = 0;
            }
            idx++;
        }
        int ans = 0;
        while(!stack.isEmpty()){
            ans += stack.pop();
        }
        return ans;
    }

}
```

### 💡 Approach 3: Easy Solution for Clumsy Factorial || 100% Beats || 0ms — [`Solution1006_ClumsyFactorial_Approach3.java`](./Solution1006_ClumsyFactorial_Approach3.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/clumsy-factorial/solutions/8409675/)_

```java
import java.util.*;

public class Solution1006_ClumsyFactorial_Approach3 {
    public int clumsy(int n) {
        if(n == 1 || n == 2) {
            return n;
        }
        if(n == 3)  return 6;
        if(n == 4)  return 7;
        if(n % 4 == 0)  return n+1;
        if(n % 4 == 2 || n % 4 == 1)  return n+2;
        return n-1;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1006_ClumsyFactorial_Approach1Test.java`](../../../../../../test/java/leetcode/stacks_queues/lc_1006_clumsy_factorial/java/Solution1006_ClumsyFactorial_Approach1Test.java)
- [`Solution1006_ClumsyFactorial_Approach2Test.java`](../../../../../../test/java/leetcode/stacks_queues/lc_1006_clumsy_factorial/java/Solution1006_ClumsyFactorial_Approach2Test.java)
- [`Solution1006_ClumsyFactorial_Approach3Test.java`](../../../../../../test/java/leetcode/stacks_queues/lc_1006_clumsy_factorial/java/Solution1006_ClumsyFactorial_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
