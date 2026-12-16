<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #640 — Solve the Equation

### *Bit Manipulation & Math · Math, String, Simulation, Linear Algebra*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#640** | 🟡 Medium | Math, String, Simulation, Linear Algebra | [`Solution0640_SolveTheEquation_Approach1.java`](./Solution0640_SolveTheEquation_Approach1.java) · [`Solution0640_SolveTheEquation_Approach2.java`](./Solution0640_SolveTheEquation_Approach2.java) | [Open Problem](https://leetcode.com/problems/solve-the-equation/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Solve a given equation and return the value of `'x'` in the form of a string `"x=#value"`. The equation contains only `'+'`, `'-'` operation, the variable `'x'` and its coefficient. You should return `"No solution"` if there is no solution for the equation, or `"Infinite solutions"` if there are infinite solutions for the equation.

If there is exactly one solution for the equation, we ensure that the value of `'x'` is an integer.

**Example 1:**
    
    
    **Input:** equation = "x+5-3+x=6+x-2"
    **Output:** "x=2"
    

**Example 2:**
    
    
    **Input:** equation = "x=x"
    **Output:** "Infinite solutions"
    

**Example 3:**
    
    
    **Input:** equation = "2x=x"
    **Output:** "x=0"
    

**Constraints:**

  * `3 <= equation.length <= 1000`
  * `equation` has exactly one `'='`.
  * `equation` consists of integers with an absolute value in the range `[0, 100]` without any leading zeros, and the variable `'x'`.
  * The input is generated that if there is a single solution, it will be an integer.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution0640_SolveTheEquation_Approach1.java`](./Solution0640_SolveTheEquation_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

we split the string into two RHS and LHS.
Evaluate both.

Based on them return result.

_Explanation source: [original post](https://leetcode.com/problems/solve-the-equation/solutions/1491207/)_

```java
import java.util.*;

public class Solution0640_SolveTheEquation_Approach1 {
    public String coeff(String x) {
        if (x.length() > 1 && x.charAt(x.length() - 2) >= '0' && x.charAt(x.length() - 2) <= '9')
            return x.replace("x", "");
        return x.replace("x", "1");
    }
    public String solveEquation(String equation) {
        String[] lr = equation.split("=");
        int lhs = 0, rhs = 0;
        for (String x: breakIt(lr[0])) {
            if (x.indexOf("x") >= 0) {
                lhs += Integer.parseInt(coeff(x));
            } else
                rhs -= Integer.parseInt(x);
        }
        for (String x: breakIt(lr[1])) {
            if (x.indexOf("x") >= 0)
                lhs -= Integer.parseInt(coeff(x));
            else
                rhs += Integer.parseInt(x);
        }
        if (lhs == 0) {
            if (rhs == 0)
                return "Infinite solutions";
            else
                return "No solution";
        }
        return "x=" + rhs / lhs;
    }
    public List < String > breakIt(String s) {
        List < String > res = new ArrayList < > ();
        String r = "";
        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == '+' || s.charAt(i) == '-') {
                if (r.length() > 0)
                    res.add(r);
                r = "" + s.charAt(i);
            } else
                r += s.charAt(i);
        }
        res.add(r);
        return res;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution0640_SolveTheEquation_Approach2.java`](./Solution0640_SolveTheEquation_Approach2.java)

```java
import java.util.*;

public class Solution0640_SolveTheEquation_Approach2 {
    public String coeff(String x) {
        if (x.length() > 1 && x.charAt(x.length() - 2) >= '0' && x.charAt(x.length() - 2) <= '9')
            return x.replace("x", "");
        return x.replace("x", "1");
    }
    public String solveEquation(String equation) {
        String[] lr = equation.split("=");
        int lhs = 0, rhs = 0;
        for (String x: lr[0].split("(?=\\+)|(?=-)")) {
            if (x.indexOf("x") >= 0) {

                lhs += Integer.parseInt(coeff(x));
            } else
                rhs -= Integer.parseInt(x);
        }
        for (String x: lr[1].split("(?=\\+)|(?=-)")) {
            if (x.indexOf("x") >= 0)
                lhs -= Integer.parseInt(coeff(x));
            else
                rhs += Integer.parseInt(x);
        }
        if (lhs == 0) {
            if (rhs == 0)
                return "Infinite solutions";
            else
                return "No solution";
        } else
            return "x=" + rhs / lhs;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0640_SolveTheEquation_Approach1Test.java`](../../../../../../test/java/leetcode/math_bits/lc_0640_solve_the_equation/java/Solution0640_SolveTheEquation_Approach1Test.java)
- [`Solution0640_SolveTheEquation_Approach2Test.java`](../../../../../../test/java/leetcode/math_bits/lc_0640_solve_the_equation/java/Solution0640_SolveTheEquation_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
