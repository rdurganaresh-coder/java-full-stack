<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #592 — Fraction Addition and Subtraction

### *Bit Manipulation & Math · Math, String, Simulation, Euclidean Algorithm, Greatest Common Divisor*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#592** | 🟡 Medium | Math, String, Simulation, Euclidean Algorithm, Greatest Common Divisor | [`Solution0592_FractionAdditionAndSubtraction_Approach1.java`](./Solution0592_FractionAdditionAndSubtraction_Approach1.java) · [`Solution0592_FractionAdditionAndSubtraction_Approach2.java`](./Solution0592_FractionAdditionAndSubtraction_Approach2.java) | [Open Problem](https://leetcode.com/problems/fraction-addition-and-subtraction/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given a string `expression` representing an expression of fraction addition and subtraction, return the calculation result in string format.

The final result should be an [irreducible fraction](https://en.wikipedia.org/wiki/Irreducible_fraction). If your final result is an integer, change it to the format of a fraction that has a denominator `1`. So in this case, `2` should be converted to `2/1`.

**Example 1:**
    
    
    **Input:** expression = "-1/2+1/2"
    **Output:** "0/1"
    

**Example 2:**
    
    
    **Input:** expression = "-1/2+1/2+1/3"
    **Output:** "1/3"
    

**Example 3:**
    
    
    **Input:** expression = "1/3-1/2"
    **Output:** "-1/6"
    

**Constraints:**

  * The input string only contains `'0'` to `'9'`, `'/'`, `'+'` and `'-'`. So does the output.
  * Each fraction (input and output) has the format `±numerator/denominator`. If the first input fraction or the output is positive, then `'+'` will be omitted.
  * The input only contains valid **irreducible fractions** , where the **numerator** and **denominator** of each fraction will always be in the range `[1, 10]`. If the denominator is `1`, it means this fraction is actually an integer in a fraction format defined above.
  * The number of given fractions will be in the range `[1, 10]`.
  * The numerator and denominator of the **final result** are guaranteed to be valid and in the range of **32-bit** int.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution0592_FractionAdditionAndSubtraction_Approach1.java`](./Solution0592_FractionAdditionAndSubtraction_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Intuition \u2712\uFE0F**

**When we see the problem, the goal is to add and subtract fractions represented as a string expression. Since fractions have different denominators, we\'ll need to manage this by finding a common denominator when adding or subtracting them. We also need to simplify the result to ensure it\'s in its irreducible form.**

---
**Approach \uD83D\uDE80**

**`Extract the Fractions`*: First, we extract all the numerators and denominators from the string using regular expressions. This helps in breaking down the problem into smaller, manageable pieces.**

**`Initialize the Result`*: Start with a fraction represented by a numerator of 0 and a denominator of 1, which effectively means 0/1.**

**`Add/Subtract Fractions`*: Iterate over the extracted numerators and denominators, adding each fraction to the result using cross multiplication to handle the different denominators. This step effectively reduces multiple fraction operations to basic arithmetic.**

**`Simplify the Result`*: After computing the final fraction, simplify it by dividing the numerator and denominator by their greatest common divisor (GCD).**

**`Return the Fraction`*: Finally, return the result in the form of "numerator/denominator".**

---

- # Time complexity:
**The time complexity is $$O(n)$$, where $$n$$ is the length of the input string. This is because we are processing each character of the input string to extract numerators and denominators and then performing a fixed amount of work for each fraction.**

- # Space complexity:
**The space complexity is $$O(1)$$, excluding the input and output, since we\'re only using a fixed amount of extra space for the numerator, denominator, and a few variables for calculations. The space used by the regular expression for extracting numbers is proportional to the number of fractions but remains constant with respect to the length of the input.**

---

_Explanation source: [original post](https://leetcode.com/problems/fraction-addition-and-subtraction/solutions/5677041/)_

```java
import java.util.*;

public class Solution0592_FractionAdditionAndSubtraction_Approach1 {

    public String fractionAddition(String expression) {
        int num = 0;
        int denom = 1;

        int i = 0;
        while (i < expression.length()) {
            int currNum = 0;
            int currDenom = 0;

            boolean isNegative = false;

            // check for sign
            if (expression.charAt(i) == '-' || expression.charAt(i) == '+') {
                if (expression.charAt(i) == '-') {
                    isNegative = true;
                }
                // move to next character
                i++;
            }

            // build numerator
            while (Character.isDigit(expression.charAt(i))) {
                int val = expression.charAt(i) - '0';
                currNum = currNum * 10 + val;
                i++;
            }

            if (isNegative) currNum *= -1;

            //skip divisor
            i++;

            // build denominator
            while (
                i < expression.length() &&
                Character.isDigit(expression.charAt(i))
            ) {
                int val = expression.charAt(i) - '0';
                currDenom = currDenom * 10 + val;
                i++;
            }

            // add fractions together using common denominator
            num = num * currDenom + currNum * denom;
            denom = denom * currDenom;
        }

        int gcd = Math.abs(FindGCD(num, denom));

        // reduce fractions
        num /= gcd;
        denom /= gcd;

        return num + "/" + denom;
    }

    private int FindGCD(int a, int b) {
        if (a == 0) return b;
        return FindGCD(b % a, a);
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution0592_FractionAdditionAndSubtraction_Approach2.java`](./Solution0592_FractionAdditionAndSubtraction_Approach2.java)

```java
import java.util.*;

public class Solution0592_FractionAdditionAndSubtraction_Approach2 {

    public String fractionAddition(String expression) {
        int num = 0;
        int denom = 1;

        // separate expression into signed numbers
        String[] nums = expression.split("/|(?=[-+])");

        for (int i = 0; i < nums.length; i += 2) {
            int currNum = Integer.valueOf(nums[i]);
            int currDenom = Integer.valueOf(nums[i + 1]);

            num = num * currDenom + currNum * denom;
            denom = denom * currDenom;
        }

        int gcd = Math.abs(FindGCD(num, denom));

        num /= gcd;
        denom /= gcd;

        return num + "/" + denom;
    }

    private int FindGCD(int a, int b) {
        if (a == 0) return b;
        return FindGCD(b % a, a);
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0592_FractionAdditionAndSubtraction_Approach1Test.java`](../../../../../../test/java/leetcode/math_bits/lc_0592_fraction_addition_and_subtraction/java/Solution0592_FractionAdditionAndSubtraction_Approach1Test.java)
- [`Solution0592_FractionAdditionAndSubtraction_Approach2Test.java`](../../../../../../test/java/leetcode/math_bits/lc_0592_fraction_addition_and_subtraction/java/Solution0592_FractionAdditionAndSubtraction_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
