<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #2930 — Number of Strings Which Can Be Rearranged to Contain Substring

### *Dynamic Programming · Math, Dynamic Programming, Combinatorics*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2930** | 🟡 Medium | Math, Dynamic Programming, Combinatorics | [`Solution2930_NumberOfStringsWhichCanBeRearrangedToContainSubstring.java`](./Solution2930_NumberOfStringsWhichCanBeRearrangedToContainSubstring.java) | [Open Problem](https://leetcode.com/problems/number-of-strings-which-can-be-rearranged-to-contain-substring/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an integer `n`.

A string `s` is called **good** if it contains only lowercase English characters **and** it is possible to rearrange the characters of `s` such that the new string contains `"leet"` as a **substring**.

For example:

  * The string `"lteer"` is good because we can rearrange it to form `"leetr"` .
  * `"letl"` is not good because we cannot rearrange it to contain `"leet"` as a substring.



Return _the**total** number of good strings of length _`n`.

Since the answer may be large, return it **modulo**`10^9 + 7`.

A **substring** is a contiguous sequence of characters within a string.

**Example 1:**
    
    
    **Input:** n = 4
    **Output:** 12
    **Explanation:** The 12 strings which can be rearranged to have "leet" as a substring are: "eelt", "eetl", "elet", "elte", "etel", "etle", "leet", "lete", "ltee", "teel", "tele", and "tlee".
    

**Example 2:**
    
    
    **Input:** n = 10
    **Output:** 83943898
    **Explanation:** The number of strings with length 10 which can be rearranged to have "leet" as a substring is 526083947580. Hence the answer is 526083947580 % (10^9 + 7) = 83943898.
    

**Constraints:**

  * `1 <= n <= 10^5`

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution2930_NumberOfStringsWhichCanBeRearrangedToContainSubstring.java`](./Solution2930_NumberOfStringsWhichCanBeRearrangedToContainSubstring.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Intuition**

Happy Diwali!!
I\'ll be sharing my though process during contest.

As we can see that we need atleast 1 L, 1 T and 2 E somewhere in our string. They need not be present in order as it can be rearranged afterwards. Hence, out of $n$ letters, $4$ are fixed and for the rest of $n-4$ letters we have to make permutations and combinations.

Out of those $n-4$ letters, suppose we take

Therefore, in total we have

Number of ways to arrange these letters on $n$ indices is given by:

$$\\displaystyle\\frac{n!}{x_{1}!x_{2}!...(x_{5}+2)!...(x_{12}+1)!...(x_{20}+1)!...x_{26}!}$$

And, ofcourse we can precompute factorials, mod inverse factorials. But the problem is we have to try all possible combinations of variables $(x_1,x_2,...,x_{26})$.

It is not feasible to do it the forward way. Hence, start thinking backwards.
What are the total number of strings regardless good or bad? Since, every index has $26$ choices, it is $26^n$.
What if we somehow calculate number of bad strings and subtract the answer from it to get good strings?

What makes a string bad?

These 4 cases $(C_1, C_2, C_3, C_4)$ make a string bad, or a combination of them.
This gives the intuition of Inclusion Exclusion Principle.

Count of bad strings can be written as

$$singletons - pairs + triplets - quadruples$$

$$= \\bigcup_{i} |C_i| - \\bigcup_{i,j} |C_i \\cap C_j| + \\bigcup_{i,j,k} |C_i \\cap C_j \\cap C_k| - \\bigcup_{i,j,k,l} |C_i \\cap C_j \\cap C_k \\cap C_l|
$$

Expanding, it can be written as
$$+(|C_1| + |C_2| + |C_3| + |C_4|)$$

$$-(|C_1 \\cap C_2| + |C_1 \\cap C_3| + |C_1 \\cap C_4| + |C_2 \\cap C_3| + |C_2 \\cap C_4| + |C_3 \\cap C_4|)$$

$$+(|C_1 \\cap C_2 \\cap C_3| + |C_1 \\cap C_2 \\cap C_4| + |C_1 \\cap C_3 \\cap C_4| + |C_2 \\cap C_3 \\cap C_4|)$$

$$-(|C_1 \\cap C_2 \\cap C_3 \\cap C_4|)$$

Now,
1. $C_3 \\cap C_4 = \\phi$ (a string can\'t have 0 E and 1 E simultaneously)
2. $|C_1|$ can be calculated as the number of ways to form string with 0 L. Means we have $25$ choices for all $n$ letters. $|C_1|=25^n$.
3. $|C_4|$ can be calculated as the number of ways to form string with 1 E. First select $1$ position out of $n$ indices on which E should be placed (${}^nC_1$ choices). Then for remaining $n-1$ letters we have $25^{n-1}$ choices. $|C_4| = {}^nC_1.25^{n-1}$.

Similarly, calculate other values.

Number of bad strings will be
$$+(25^n + 25^n + 25^n + {}^nC_1.25^{n-1})$$

$$-(24^n + 24^n + {}^nC_1.24^{n-1} + 24^n + {}^nC_1.24^{n-1} + 0)$$

$$+(23^n + {}^nC_1.23^{n-1} + 0 + 0)$$

$$-(0)$$

$$
=(n+75).25^{n-1} - (2n+72).24^{n-1} + (n+23).23^{n-1}
$$

Number of good strings will be
$$
26^n - (n+75).25^{n-1} + (2n+72).24^{n-1} - (n+23).23^{n-1}
$$

**Approach**

**Modulo Arithmetic and Binary Exponentiation**
We need a function to calculate power with modulo. Library functions can\'t be used (in most of the langugages) because powers can be much larger than the numbers stored in $int$ data type. We need to handle overflow while calculating power using the fact:

$$(a * b) \\mod m = ((a \\mod m) * (b \\mod m)) \\mod m$$

And power can be calculated as
$$
x^n \\mod m = ((x \\mod m) * (x \\mod m) * ... n \\enspace times ... * (x \\mod m)) \\mod m
$$
$$
x^n \\mod m = ((x^{n-1} \\mod m) * (x \\mod m)) \\mod m
$$

Time complexity of this approach would be $O(n)$. But, there is another method to calculate powers using binary exponentiation with time $O(\\log n)$.

Taking an example, calculate $2^{11} \\mod 1000$:
- Convert exponent in binary form $(11)_{10}=(1011)_2$.
- Result can be written as
  $2^{1011}=2^{2^3 + 2^1 + 2^0}=2^{2^3}.2^{2^1}.2^{2^0}$
- In below program, we maintain variable $p$ having value of $2^{2^b} \\mod m$.
- $2^{2^{b+1}} \\mod m$ can be calculated by squaring $p$.
  $2^{2^{b+1}} \\mod m = (2^{2^b} \\mod m)^2 \\mod m$
- Traversing on the exponent bit by bit, whenever the Least Signifacnt Bit is $1$, we multiply this value of $p$ to the $result$.

**Complexity**

- Time complexity: $O(\\log n)$
- Space complexity: $O(1)$

---

> Another way to think from the factorial formula.

Number of ways to arrange these letters on $n$ indices is given by:

$$\\displaystyle\\frac{n!}{x_{1}!x_{2}!...(x_{5}+2)!...(x_{12}+1)!...(x_{20}+1)!...x_{26}!}$$

Iterating over all possible values of $(x_1,x_2,...x_{26})$ where each one of them will have a loop for $0$ to $n-4$. That\'s 26 nested loops (or 25 if you use $x_{26} =n-4-(x_1+x_2+...+x_{25})$) having times complexity $n^{26}$.

Mathematically it will work too and give correct answer.

This summation of all terms can be reduced to single formula using multinomial theorem.
The factorial term is just the coefficient of term $a^{x_1}...z^{x_{26}}$ in the expansion of $(a+b+...z)^n$. Sum of all these coefficients can be calculated by putting $a=b=...=z=1$ which comes out to be $26^n$.

But if we want sum of good coefficients only, then either we calculate them using loops or we calculate it by first calculating bad coefficients. Now this will be dependent on question, which one will be easier to calculate.

_Explanation source: [original post](https://leetcode.com/problems/number-of-strings-which-can-be-rearranged-to-contain-substring/solutions/4276710/)_

```java
import java.util.*;

public class Solution2930_NumberOfStringsWhichCanBeRearrangedToContainSubstring {
    public int stringCount(int n) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2930_NumberOfStringsWhichCanBeRearrangedToContainSubstringTest.java`](../../../../../../test/java/leetcode/dp/lc_2930_number_of_strings_which_can_be_rearranged_to_contain_substring/java/Solution2930_NumberOfStringsWhichCanBeRearrangedToContainSubstringTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
