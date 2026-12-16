<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #2469 — Convert the Temperature

### *Bit Manipulation & Math · Math*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2469** | 🟢 Easy | Math | [`Solution2469_ConvertTheTemperature_Approach1.java`](./Solution2469_ConvertTheTemperature_Approach1.java) · [`Solution2469_ConvertTheTemperature_Approach2.java`](./Solution2469_ConvertTheTemperature_Approach2.java) | [Open Problem](https://leetcode.com/problems/convert-the-temperature/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a non-negative floating point number rounded to two decimal places `celsius`, that denotes the **temperature in Celsius**.

You should convert Celsius into **Kelvin** and **Fahrenheit** and return it as an array `ans = [kelvin, fahrenheit]`.

Return _the array`ans`. _Answers within `10^-5` of the actual answer will be accepted.

**Note that:**

  * `Kelvin = Celsius + 273.15`
  * `Fahrenheit = Celsius * 1.80 + 32.00`



**Example 1:**
    
    
    **Input:** celsius = 36.50
    **Output:** [309.65000,97.70000]
    **Explanation:** Temperature at 36.50 Celsius converted in Kelvin is 309.65 and converted in Fahrenheit is 97.70.
    

**Example 2:**
    
    
    **Input:** celsius = 122.11
    **Output:** [395.26000,251.79800]
    **Explanation:** Temperature at 122.11 Celsius converted in Kelvin is 395.26 and converted in Fahrenheit is 251.798.
    

**Constraints:**

  * `0 <= celsius <= 1000`

---

## ☕ Java Solutions

### 💡 Approach 1: Beats 100% 💯 | Clean & Simple ✨ | Easy Explanation 🧠 | Efficient ⚡ — [`Solution2469_ConvertTheTemperature_Approach1.java`](./Solution2469_ConvertTheTemperature_Approach1.java)

#### 📝 Explanation

**Intuition**

This problem asks us to convert a temperature from Celsius to both Kelvin and Fahrenheit scales. We need to apply the standard temperature conversion formulas and return both results in an array. The conversions are straightforward mathematical transformations using well-established constants.

**Approach**

We'll use direct formula application:
1. **Kelvin conversion**: Add 273.15 to Celsius (K = C + 273.15)
2. **Fahrenheit conversion**: Apply the formula F = C × 1.8 + 32
3. **Dual calculation**: Perform both conversions independently
4. **Array packaging**: Return results as [Kelvin, Fahrenheit] in the specified order
5. **Precision handling**: Use floating-point arithmetic to maintain decimal precision

This approach applies the standard physics formulas for temperature scale conversion.

**Complexity**

- Time complexity: $$O(1)$$
  We perform only constant-time arithmetic operations regardless of input value.

- Space complexity: $$O(1)$$
  We use only constant space for the calculations and result array.

_Explanation source: [original post](https://leetcode.com/problems/convert-the-temperature/solutions/7224601/)_

```java
import java.util.*;

public class Solution2469_ConvertTheTemperature_Approach1 {
    public double[] convertTemperature(double celsius) {
        return new double[] { celsius + 273.15, celsius * 1.80 + 32.00 };
    }
}
```

### 💡 Approach 2: 2469.  Covert the Temperature (0 ms Beats 100.00%) — [`Solution2469_ConvertTheTemperature_Approach2.java`](./Solution2469_ConvertTheTemperature_Approach2.java)

#### 📝 Explanation

**Problem: Convert Celsius to Fahrenheit and Kelvin**

---

**Intuition**

We need to convert a temperature given in Celsius to both Fahrenheit and Kelvin scales. The formulas are straightforward and well-known:

* Fahrenheit (F) = Celsius \* 1.8 + 32
* Kelvin (K) = Celsius + 273.15

---

**Approach**

1. Use the formulas to calculate Fahrenheit and Kelvin from the Celsius input.
2. Return the results in an array (or vector/list) with Kelvin as the first element and Fahrenheit as the second.

---

**Complexity**

* **Time complexity:** O(1) — only constant time operations.
* **Space complexity:** O(1) — only a fixed-size array/vector is used for output.

---

**Java**

---

**C++**

---

**Python**

---

**C**

> Note: Remember to free the allocated memory after use to avoid memory leaks.

---

**Go**

---

**THANKS**

:]

_Explanation source: [original post](https://leetcode.com/problems/convert-the-temperature/solutions/6942205/)_

```java
import java.util.*;

public class Solution2469_ConvertTheTemperature_Approach2 {
    public double[] convertTemperature(double celsius) {
        double f = celsius * 1.8 + 32.0;
        double k = celsius + 273.15;

        double[] arr = new double[2];
        arr[0] = k;
        arr[1] = f;
        return arr;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2469_ConvertTheTemperature_Approach1Test.java`](../../../../../../test/java/leetcode/math_bits/lc_2469_convert_the_temperature/java/Solution2469_ConvertTheTemperature_Approach1Test.java)
- [`Solution2469_ConvertTheTemperature_Approach2Test.java`](../../../../../../test/java/leetcode/math_bits/lc_2469_convert_the_temperature/java/Solution2469_ConvertTheTemperature_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
