<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #50 — Pow(x, n)

### *Bit Manipulation & Math · Math, Recursion*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#50** | 🟡 Medium | Math, Recursion | [`Solution0050_PowXN.java`](./Solution0050_PowXN.java) | [Open Problem](https://leetcode.com/problems/powx-n/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Implement [pow(x, n)](http://www.cplusplus.com/reference/valarray/pow/), which calculates `x` raised to the power `n` (i.e., `x^n`).

**Example 1:**
    
    
    **Input:** x = 2.00000, n = 10
    **Output:** 1024.00000
    

**Example 2:**
    
    
    **Input:** x = 2.10000, n = 3
    **Output:** 9.26100
    

**Example 3:**
    
    
    **Input:** x = 2.00000, n = -2
    **Output:** 0.25000
    **Explanation:** 2^-2 = 1/2^2 = 1/4 = 0.25
    

**Constraints:**

  * `-100.0 < x < 100.0`
  * `-2^31 <= n <= 2^31-1`
  * `n` is an integer.
  * Either `x` is not zero or `n > 0`.
  * `-10^4 <= x^n <= 10^4`

---

## ☕ Java Solutions

### 💡 Approach 1: NeetCode Optimal Java — [`Solution0050_PowXN.java`](./Solution0050_PowXN.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

* <u>**FIRST APPROACH**</u>

\tWe can solve this problem by multiplying x by n times
\teg:
\t`x = 7 and n = 11`
\t**7 * 7 * 7 * 7 * 7 * 7 * 7 * 7 * 7 * 7 * 7 = 1977326743**
\tHere we have **multiplied 7 for 11 times**, which will result in **O(n)**
\tBut, Suppose `x = 1 and n = 2147483647`
\tIf we follow this approach then, **1 will be multiplied 2147483647 times** which is not efficient at all.
\t
* <u>**COMPLEXITY**</u>
\t* **Time: O(n)**, where `n` is the given power
\t* **Space: O(1)**, in-place

<hr>

* <u>**SECOND  APPROACH**</u>

\tIn order to improve efficiency we will opt for **Binary Exponentiation using which we can calculate x<sup>n</sup> using O log<sub>2</sub>(N) multiplications.**

\t**Basic Idea is to divide the work using binary representation of exponents**
\ti.e. is to keep multiplying pow with x, if the bit is odd, and multiplying x with itself until we get 0
\tWe will use very **1st example of 1st Approach** i.e.
\t`x = 7, n = 11 and pow = 1`
\tHere, we have to calculate 7<sup>11</sup>
\t**Binary of n i.e. (11)<sub>10</sub> is (1011)<sub>2</sub>**
\t**1 &nbsp; 0 &nbsp; 1 &nbsp; 1**
\t2<sup>3 &nbsp;</sup>2<sup>2</sup>&nbsp; 2<sup>1</sup> &nbsp;2<sup>0</sup>&nbsp;&nbsp;  <-- Corresponding **place values** of each bit

\tOR we can also write this as
\t**1  0  1  1**
\t8 4 2 1  <-- Corresponding **place values** of each bit

\tNow, **7<sup>8</sup> &#215; 7<sup>2</sup> &#215; 7<sup>1</sup>** == **7<sup>11</sup>** as **7<sup>(8 + 2 + 1)</sup>** == **7<sup>11</sup>**
**NOTE:**  We have not considered **7<sup>4</sup>** in this case as the **4th place bit is OFF**

\tSo, **7<sup>8</sup> &#215; 7<sup>2</sup> &#215; 7<sup>1</sup>** == **5764801 &#215; 49 &#215; 7** == **1977326743** **<-- Desired Output**
\tNow, applying logic keeping this concept in mind

\t
*   <u>**PROCESS**</u>
\t* \t**Iteration 1**
\tpow = <u>1 &#215; 7</u> = 7
\tx = 7 \xD7 7 = 49
\tn = 11 >>> 1 = 5

\t* \t**Iteration 2**
\tpow = <u>7 \xD7 49</u> = 343
\tx = 49 \xD7 49 = 2401
\tn = 5 >>> 1 = 2

\t* \t**Iteration 3**
\tx = 2401 \xD7 2401 = 5764801
\tn = 2 >>> 1 = 1

\t* \t**Iteration 4**
\tpow = <u>343 \xD7 5764801</u> = 1977326743
\tx = 5764801 \xD7 5764801 = 3.323293057 \xD7 10\xB9\xB3
\tn = 1 >>> 1 = 0

We exit the loop as the number has become 0 and we got pow as **1977326743 which is the desired output**
In this binary exponentiation approach, the loop iterated for only 4 times which is nothing but (O log<sub>2</sub>(N) + 1) ~ **(O log<sub>2</sub>(N))**

And for **2nd example of 1st Approach** where
`x = 1 and n = 2147483647`
This loop executed for only 31 times **(O log<sub>2</sub>(N))** which is far far less than 2147483647 times(in case of O(N) approach)<br>

* <u>**JAVA / C++ CODE**</u>

\t

* <u>**COMPLEXITY**</u>
\t* **Time: O(log<sub>2</sub>(n))**, where `n` is the given power
\t* **Space: O(1),** in-place

<br><br><br>

<br><br>

<u>**Refer to the following github repsitory for more leetcode solutions**</u>
https://github.com/Akshaya-Amar/LeetCodeSolutions

**Please UPVOTE if you find this post helpful :)**

_Explanation source: [original post](https://leetcode.com/problems/powx-n/solutions/1337794/)_

```java
import java.util.*;

//Instead of using the classic recursive approach i.e. x*pow(x, n-1) just have (x*x), i.e., pow(x*x, n/2).
//This will make the TC logarithmic instead of linear.
//Just take care of the edge cases like Integer.MIN_VALUE, negative power, odd cases.
//Asked in Amazon, Meta, Google, Linkedin, Bloomberg
public class Solution0050_PowXN {

    public double myPow(double x, int n) {
        if (n == 0) {
            return 1;
        }
        //Make the negative values positive
        else if (n < 0) {
            //whenever even just divide it by 2
            //this will also include Integer.MIN_VALUE
            //We're doing this because if I do -N and N=Integer.MIN_VALUE it'll become a value which is greater than the max value of Integer.MAX_VALUE
            if (n % 2 == 0) {
                n = n / 2;
                n = -n;
                x = (1 / x) * (1 / x);
            } else { //Odds don't need to be divided as their negative is in the positive limit
                n = -n;
                x = 1 / x;
            }
        }
        if (n % 2 == 0) { //even
            return myPow(x * x, n / 2);
        } else { //odd
            return x * myPow(x * x, n / 2);
        }
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0050_PowXNTest.java`](../../../../../../test/java/leetcode/math_bits/lc_0050_pow_x_n/java/Solution0050_PowXNTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
