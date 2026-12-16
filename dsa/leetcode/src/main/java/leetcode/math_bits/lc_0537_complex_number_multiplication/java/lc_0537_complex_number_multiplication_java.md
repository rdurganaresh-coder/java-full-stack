<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #537 — Complex Number Multiplication

### *Bit Manipulation & Math · Math, String, Simulation*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#537** | 🟡 Medium | Math, String, Simulation | [`Solution0537_ComplexNumberMultiplication_Approach1.java`](./Solution0537_ComplexNumberMultiplication_Approach1.java) · [`Solution0537_ComplexNumberMultiplication_Approach2.java`](./Solution0537_ComplexNumberMultiplication_Approach2.java) · [`Solution0537_ComplexNumberMultiplication_Approach3.java`](./Solution0537_ComplexNumberMultiplication_Approach3.java) | [Open Problem](https://leetcode.com/problems/complex-number-multiplication/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

A [complex number](https://en.wikipedia.org/wiki/Complex_number) can be represented as a string on the form `"**real** +**imaginary** i"` where:

  * `real` is the real part and is an integer in the range `[-100, 100]`.
  * `imaginary` is the imaginary part and is an integer in the range `[-100, 100]`.
  * `i^2 == -1`.



Given two complex numbers `num1` and `num2` as strings, return _a string of the complex number that represents their multiplications_.

**Example 1:**
    
    
    **Input:** num1 = "1+1i", num2 = "1+1i"
    **Output:** "0+2i"
    **Explanation:** (1 + i) * (1 + i) = 1 + i2 + 2 * i = 2i, and you need convert it to the form of 0+2i.
    

**Example 2:**
    
    
    **Input:** num1 = "1+-1i", num2 = "1+-1i"
    **Output:** "0+-2i"
    **Explanation:** (1 - i) * (1 - i) = 1 + i2 - 2 * i = -2i, and you need convert it to the form of 0+-2i.
    

**Constraints:**

  * `num1` and `num2` are valid complex numbers.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution0537_ComplexNumberMultiplication_Approach1.java`](./Solution0537_ComplexNumberMultiplication_Approach1.java)

```java
import java.util.*;

public class Solution0537_ComplexNumberMultiplication_Approach1 {

    public String complexNumberMultiply(String a, String b) {
        String x[] = a.split("\\+|i");
        String y[] = b.split("\\+|i");
        int a_real = Integer.parseInt(x[0]);
        int a_img = Integer.parseInt(x[1]);
        int b_real = Integer.parseInt(y[0]);
        int b_img = Integer.parseInt(y[1]);
        return (a_real * b_real - a_img * b_img) + "+" + (a_real * b_img + a_img * b_real) + "i";

    }
}
```

### 💡 Approach 2: Easy solution | 100% beats using string manipulation — [`Solution0537_ComplexNumberMultiplication_Approach2.java`](./Solution0537_ComplexNumberMultiplication_Approach2.java)

#### 📝 Explanation

**Intuition & Approach**

<!-- Describe your first thoughts on how to solve this problem. -->
- **Split each number using '+' and remove 'i' to get real and imaginary parts.**

- **Convert the parts to integers.**

- # **Apply formula:**

- **(𝑎+𝑏𝑖)(𝑐+𝑑𝑖)=(𝑎𝑐−𝑏𝑑)+(a𝑑+𝑏𝑐)𝑖**
- **(a+bi)(c+di)=(ac−bd)+(ad+bc)i**
Return the result as a string in "x+yi" format.

**Complexity**

- Time complexity:$$O(n)$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:$$O(1)$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/complex-number-multiplication/solutions/6387759/)_

```java
import java.util.*;

public class Solution0537_ComplexNumberMultiplication_Approach2 {
    public String complexNumberMultiply(String num1, String num2) {
        int plusPos1 = num1.indexOf('+');
        int r1 = Integer.parseInt(num1.substring(0, plusPos1));
        int i1 = Integer.parseInt(num1.substring(plusPos1 + 1, num1.length() - 1));

        int plusPos2 = num2.indexOf('+');
        int r2 = Integer.parseInt(num2.substring(0, plusPos2));
        int i2 = Integer.parseInt(num2.substring(plusPos2 + 1, num2.length() - 1));

        int realPart = r1 * r2 - i1 * i2;
        int imagPart = r1 * i2 + r2 * i1;

        return realPart + "+" + imagPart + "i";
    }
}
```

### 💡 Approach 3: Easy JAVA Solution || Beats as well || Easy Approach ,Beginner Friendly. — [`Solution0537_ComplexNumberMultiplication_Approach3.java`](./Solution0537_ComplexNumberMultiplication_Approach3.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
-   Parse the Input: The complex numbers are given as strings. First, we extract the real and imaginary parts of both complex numbers using the parseComplex method. This method removes the 'i' character, splits the string by the '+' sign, and converts both parts into integers.

-   Multiply the Complex Numbers: Using the formula mentioned above, we compute the real and imaginary parts of the result.

-   Return the Result: The result is formatted as a string of the form "real+imagi", where real is the real part and imaginary is the imaginary part followed by the letter 'i'.

**Approach**

<!-- Describe your approach to solving the problem. -->
-   We are given two complex numbers as strings in the form "a+bi", where:

-   a is the real part.
-   b is the imaginary part.

    We need to multiply these two complex numbers and return the result as a string in the format "a+bi".

-   To achieve this, the multiplication of two complex numbers follows the formula:
(𝑎+𝑏𝑖)∗(𝑐+𝑑𝑖)=(𝑎∗𝑐−𝑏∗𝑑)+(𝑎∗𝑑+𝑏∗𝑐)𝑖
(a+bi)∗(c+di)=(a∗c−b∗d)+(a∗d+b∗c)i
Thus:

The real part of the result is 𝑎∗𝑐−𝑏∗𝑑a∗c−b∗d.
The imaginary part of the result is 𝑎∗𝑑+𝑏∗𝑐a∗d+b∗c.

**Complexity**

- Time complexity: O(n)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:O(1)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/complex-number-multiplication/solutions/6181048/)_

```java
import java.util.*;

public class Solution0537_ComplexNumberMultiplication_Approach3 {
    public String complexNumberMultiply(String num1, String num2) {
        int[] complex1 = parseComplex(num1);
        int real1 = complex1[0];    // Real part of first number
        int img1 = complex1[1];     // Imaginary part of first number

        int[] complex2 = parseComplex(num2);
        int real2 = complex2[0];    // Real part of second number
        int img2 = complex2[1];     // Imaginary part of second number

        int realPart = (real1 * real2) - (img1 * img2);
        int imgPart = (real1 * img2) + (real2 * img1);

        return realPart + "+" + imgPart + "i";
        
    }
    private static int[] parseComplex(String complex) {
        // Remove the 'i' at the end
        complex = complex.replace("i", "");
        String[] parts = complex.split("\\+"); // Split by '+'
        int real = Integer.parseInt(parts[0]); // Real part
        int imaginary = Integer.parseInt(parts[1]); // Imaginary part
        return new int[]{real, imaginary};
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0537_ComplexNumberMultiplication_Approach1Test.java`](../../../../../../test/java/leetcode/math_bits/lc_0537_complex_number_multiplication/java/Solution0537_ComplexNumberMultiplication_Approach1Test.java)
- [`Solution0537_ComplexNumberMultiplication_Approach2Test.java`](../../../../../../test/java/leetcode/math_bits/lc_0537_complex_number_multiplication/java/Solution0537_ComplexNumberMultiplication_Approach2Test.java)
- [`Solution0537_ComplexNumberMultiplication_Approach3Test.java`](../../../../../../test/java/leetcode/math_bits/lc_0537_complex_number_multiplication/java/Solution0537_ComplexNumberMultiplication_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
