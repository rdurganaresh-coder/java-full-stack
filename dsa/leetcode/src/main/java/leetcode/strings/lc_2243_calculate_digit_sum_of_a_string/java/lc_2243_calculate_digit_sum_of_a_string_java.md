<a id="top"></a>

[← Back to Strings](../../README.md)

<div align="center">

# 🧩 #2243 — Calculate Digit Sum of a String

### *Strings · String, Simulation*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2243** | 🟢 Easy | String, Simulation | [`Solution2243_CalculateDigitSumOfAString_Approach1.java`](./Solution2243_CalculateDigitSumOfAString_Approach1.java) · [`Solution2243_CalculateDigitSumOfAString_Approach2.java`](./Solution2243_CalculateDigitSumOfAString_Approach2.java) · [`Solution2243_CalculateDigitSumOfAString_Approach3.java`](./Solution2243_CalculateDigitSumOfAString_Approach3.java) | [Open Problem](https://leetcode.com/problems/calculate-digit-sum-of-a-string/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a string `s` consisting of digits and an integer `k`.

A **round** can be completed if the length of `s` is greater than `k`. In one round, do the following:

  1. **Divide** `s` into **consecutive groups** of size `k` such that the first `k` characters are in the first group, the next `k` characters are in the second group, and so on. **Note** that the size of the last group can be smaller than `k`.
  2. **Replace** each group of `s` with a string representing the sum of all its digits. For example, `"346"` is replaced with `"13"` because `3 + 4 + 6 = 13`.
  3. **Merge** consecutive groups together to form a new string. If the length of the string is greater than `k`, repeat from step `1`.



Return `s` _after all rounds have been completed_.

**Example 1:**
    
    
    **Input:** s = "11111222223", k = 3
    **Output:** "135"
    **Explanation:** 
    - For the first round, we divide s into groups of size 3: "111", "112", "222", and "23".
      ​​​​​Then we calculate the digit sum of each group: 1 + 1 + 1 = 3, 1 + 1 + 2 = 4, 2 + 2 + 2 = 6, and 2 + 3 = 5. 
      So, s becomes "3" + "4" + "6" + "5" = "3465" after the first round.
    - For the second round, we divide s into "346" and "5".
      Then we calculate the digit sum of each group: 3 + 4 + 6 = 13, 5 = 5. 
      So, s becomes "13" + "5" = "135" after second round. 
    Now, s.length <= k, so we return "135" as the answer.
    

**Example 2:**
    
    
    **Input:** s = "00000000", k = 3
    **Output:** "000"
    **Explanation:** 
    We divide s into "000", "000", and "00".
    Then we calculate the digit sum of each group: 0 + 0 + 0 = 0, 0 + 0 + 0 = 0, and 0 + 0 = 0. 
    s becomes "0" + "0" + "0" = "000", whose length is equal to k, so we return "000".
    

**Constraints:**

  * `1 <= s.length <= 100`
  * `2 <= k <= 100`
  * `s` consists of digits only.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution2243_CalculateDigitSumOfAString_Approach1.java`](./Solution2243_CalculateDigitSumOfAString_Approach1.java)

```java
import java.util.*;

public class Solution2243_CalculateDigitSumOfAString_Approach1 {

    public String digitSum(String s, int k) {
        while (s.length() > k) {
            StringBuilder tmp = new StringBuilder(); // The string after each round
            int n = s.length();
            for (int i = 0; i < n; i += k) {
                int val = 0;
                for (int j = i; j < Math.min(i + k, n); ++j) {
                    val += s.charAt(j) - '0';
                }
                tmp.append(val);
            }
            s = tmp.toString();
        }
        return s;
    }
}
```

### 💡 Approach 2: ✅ Squeeze Until It Fits | Cut, Sum, Glue in One Line | O(n) Proof — [`Solution2243_CalculateDigitSumOfAString_Approach2.java`](./Solution2243_CalculateDigitSumOfAString_Approach2.java)

#### 📝 Explanation

**What We Need to Do**

We keep shrinking a string of digits until it has at most  of them. One shrink, a round, chops the string into pieces of  digits and replaces every piece with the sum of its digits. Let's see how it works on example.

Example 1, , :

Now  has only 3 digits, so it's the answer.

**The Procedure**

We do rounds while .
Each round:
1. Cut  into groups of  digits from the left. The last one may be shorter.

2. Replace each group with the sum of its digits.

3. Glue the sums together into the new .

Put together, these three lines are the single line inside the loop at the top.

**Complexity | O(n) Proof**

$$O(n)$$ Time and $$O(n)$$ Space.

A round costs about as much as the current length. At worst, the length stays the same for one round and then halves, so all the rounds together cost:
$$n + n + \frac{n}{2} + \frac{n}{2} + \frac{n}{4} + \frac{n}{4} + \dots = 2\left(n + \frac{n}{2} + \frac{n}{4} + \dots\right) \le 4n$$

**Bonus: One Line Recursive**

_Explanation source: [original post](https://leetcode.com/problems/calculate-digit-sum-of-a-string/solutions/8614022/)_

```java
import java.util.*;

public class Solution2243_CalculateDigitSumOfAString_Approach2 {
    public String digitSum(String s, int k) {
        while (s.length() > k) {
            StringBuilder next = new StringBuilder();
            for (int i = 0; i < s.length(); i += k)
                next.append(s.substring(i, Math.min(i + k, s.length())).chars().map(d -> d - '0').sum());  // the digit sum of one group
            s = next.toString();
        }
        return s;
    }
}
```

### 💡 Approach 3: Simulation | Group-wise Digit Sum | Iterative → Recursive → Digit Array — [`Solution2243_CalculateDigitSumOfAString_Approach3.java`](./Solution2243_CalculateDigitSumOfAString_Approach3.java)

#### 📝 Explanation

**🐢 Approach 1: Iterative Simulation (Brute Force)**

**⚡ Approach 2: Recursion**

**🚀 Approach 3: Digit Array (No String Building)**

**Intuition**

The problem describes the exact procedure, so there is no hidden formula to find. We **simulate the rounds**, and the whole question is how cleanly we can do one round.

One round has three steps:

1. Cut the string into consecutive groups of size $k$ (the last group may be shorter).
2. Replace each group by the **decimal string of its digit sum**.
3. Join the results. If the new length is still $> k$, repeat.

$$
\boxed{\text{round}(s) = \Big\Vert_{g=0}^{\lceil n/k \rceil - 1} \ \text{str}\Big(\sum_{j \in \text{group}_g} s_j\Big)}
$$

The group sum can have **more than one digit** (for example $3 + 4 + 6 = 13$). So the output is built by concatenating strings, not by writing one digit per group.

**🔍 Key Observation**

**Why the process always stops.** For $k \ge 2$, a group of $k$ digits has sum at most $9k$, and the number of digits of $9k$ never exceeds $k$. So a round never makes the string longer. The digit values also keep shrinking, so the length eventually drops to $\le k$ and the loop ends.

**Approach 1, Iterative.** A direct `while (len > k)` loop. This is the brute force, because it follows the statement word for word. Easy to write, and it passes comfortably because $n \le 100$.

**Approach 2, Recursion.** The same round, but the "repeat" step becomes a recursive call on the new string:

$$
\text{digitSum}(s, k) = \begin{cases} s & |s| \le k \\ \text{digitSum}\big(\text{round}(s), k\big) & |s| > k \end{cases}
$$

The base case is exactly the stopping rule from the statement. Recursion depth equals the number of rounds, which is small.

**Approach 3, Digit array.** Approaches 1 and 2 convert every sum to text and parse it back on the next round. Here we keep the string as an array of **integer digits** instead:

- The group sum is a plain integer addition, with no `'0'` offset and no character parsing.
- To append a sum, split it into digits with `% 10` and `/ 10`, then reverse them so the most significant digit goes first.
- A sum of $0$ must still append a single `0`, because `while (sum > 0)` alone would append nothing. This is the most common bug, and Example 2 (`"00000000"`) tests it.
- Convert back to a string only once, at the very end.

$$
\begin{array}{|c|c|c|}
\hline
\textbf{Approach} & \textbf{Idea} & \textbf{Extra space} \\
\hline
\text{Iterative} & \text{loop over rounds, string concat} & O(n) \\
\hline
\text{Recursive} & \text{one round, then recurse} & O(n) + \text{call stack} \\
\hline
\text{Digit array} & \text{ints only, convert once} & O(n) \\
\hline
\end{array}
$$

All three do the same work in the same order. With $n \le 100$ the difference is only style and constant factor.

**📊 Visual**

**💡 Approach**

1. If $|s| \le k$, return $s$ (this is the stopping rule).
2. Split $s$ into groups of $k$ characters, with the last group possibly shorter.
3. For each group, add its digits and append the **decimal digits** of the sum to a new string.
4. Replace $s$ by the new string and repeat from step 1. Use a loop (Approach 1), a recursive call (Approach 2), or an integer digit array (Approach 3).

**⏱️ Complexity**

$$
\boxed{\text{Approach 1: } O(n \cdot R) \text{ time},\ O(n) \text{ space}}
$$

$$
\boxed{\text{Approach 2: } O(n \cdot R) \text{ time},\ O(n) \text{ space} + O(R) \text{ stack}}
$$

$$
\boxed{\text{Approach 3: } O(n \cdot R) \text{ time},\ O(n) \text{ space}}
$$

where $R$ is the number of rounds. Each round costs $O(n)$ because every character is read once. Since $n \le 100$, $R$ is tiny in practice.

---

<div align="center">

</div>

_Explanation source: [original post](https://leetcode.com/problems/calculate-digit-sum-of-a-string/solutions/8614115/)_

```java
import java.util.*;

public class Solution2243_CalculateDigitSumOfAString_Approach3 {
    public String digitSum(String s, int k) {
        while (s.length() > k) {
            StringBuilder next = new StringBuilder();
            for (int i = 0; i < s.length(); i += k) {
                int sum = 0;
                for (int j = i; j < s.length() && j < i + k; j++)
                    sum += s.charAt(j) - '0';
                next.append(sum);
            }
            s = next.toString();
        }
        return s;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2243_CalculateDigitSumOfAString_Approach1Test.java`](../../../../../../test/java/leetcode/strings/lc_2243_calculate_digit_sum_of_a_string/java/Solution2243_CalculateDigitSumOfAString_Approach1Test.java)
- [`Solution2243_CalculateDigitSumOfAString_Approach2Test.java`](../../../../../../test/java/leetcode/strings/lc_2243_calculate_digit_sum_of_a_string/java/Solution2243_CalculateDigitSumOfAString_Approach2Test.java)
- [`Solution2243_CalculateDigitSumOfAString_Approach3Test.java`](../../../../../../test/java/leetcode/strings/lc_2243_calculate_digit_sum_of_a_string/java/Solution2243_CalculateDigitSumOfAString_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
