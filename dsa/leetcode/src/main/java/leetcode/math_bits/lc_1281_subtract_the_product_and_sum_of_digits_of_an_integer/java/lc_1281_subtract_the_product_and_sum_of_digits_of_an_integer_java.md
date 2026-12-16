<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #1281 — Subtract the Product and Sum of Digits of an Integer

### *Bit Manipulation & Math · Math*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1281** | 🟢 Easy | Math | [`Solution1281_SubtractTheProductAndSumOfDigitsOfAnInteger_Approach1.java`](./Solution1281_SubtractTheProductAndSumOfDigitsOfAnInteger_Approach1.java) · [`Solution1281_SubtractTheProductAndSumOfDigitsOfAnInteger_Approach2.java`](./Solution1281_SubtractTheProductAndSumOfDigitsOfAnInteger_Approach2.java) | [Open Problem](https://leetcode.com/problems/subtract-the-product-and-sum-of-digits-of-an-integer/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given an integer number `n`, return the difference between the product of its digits and the sum of its digits. 

**Example 1:**
    
    
    **Input:** n = 234
    **Output:** 15 
    **Explanation:** 
    Product of digits = 2 * 3 * 4 = 24 
    Sum of digits = 2 + 3 + 4 = 9 
    Result = 24 - 9 = 15
    

**Example 2:**
    
    
    **Input:** n = 4421
    **Output:** 21
    **Explanation:** Product of digits = 4 * 4 * 2 * 1 = 32 
    Sum of digits = 4 + 4 + 2 + 1 = 11 
    Result = 32 - 11 = 21
    

**Constraints:**

  * `1 <= n <= 10^5`

---

## ☕ Java Solutions

### 💡 Approach 1: 💻⌛EASY SOLUTION🗝️| BEATS 100% ✅⚡| (C++/Java/Python/Javascript)🍨 — [`Solution1281_SubtractTheProductAndSumOfDigitsOfAnInteger_Approach1.java`](./Solution1281_SubtractTheProductAndSumOfDigitsOfAnInteger_Approach1.java)

#### 📝 Explanation

**Intuition**

We are tasked with calculating the difference between the product and the sum of the digits of a number `n`. The core idea is to extract the digits of the number, compute their sum and product simultaneously, and then subtract the sum from the product.

**Approach**

1. Initialize two variables: `sum` to 0 (to store the sum of digits) and `product` to 1 (to store the product of digits).
2. Use a loop to iterate through each digit of the number:
   - Extract the last digit of `n` by taking `n % 10`.
   - Add this digit to `sum`.
   - Multiply this digit to `product`.
   - Remove the last digit of `n` by performing integer division `n //= 10`.
3. After processing all digits, return the difference between `product` and `sum`.

**Complexity**

- **Time Complexity:**
  - `O(d)`, where `d` is the number of digits in the number `n`. The loop runs once for each digit.
- **Space Complexity:**
  - `O(1)`, since we are using a constant amount of space for the sum and product.

_Explanation source: [original post](https://leetcode.com/problems/subtract-the-product-and-sum-of-digits-of-an-integer/solutions/6272476/)_

```java
import java.util.*;

public class Solution1281_SubtractTheProductAndSumOfDigitsOfAnInteger_Approach1 {
public:
    int subtractProductAndSum(int n) {
        int sum = 0;
        int product = 1;

        while (n > 0) {
            int digit = n % 10;
            sum += digit;
            product *= digit;
            n /= 10;
        }return product - sum;
    }
};
```

### 💡 Approach 2: ✨ Simple & Clean | 🧠 Easy Explanation | ✅ Straightforward | 🚀 Beats 100% | 🌱 Beginner-Friendly — [`Solution1281_SubtractTheProductAndSumOfDigitsOfAnInteger_Approach2.java`](./Solution1281_SubtractTheProductAndSumOfDigitsOfAnInteger_Approach2.java)

#### 📝 Explanation

**Intuition**

This problem asks us to find the difference between the product and sum of all digits in a number. We need to extract each digit, calculate both the product (multiply all digits) and sum (add all digits), then return their difference. The key is to process digits one by one using modular arithmetic.

**Approach**

We'll use digit extraction with mathematical operations:
1. **Initialize accumulators**: Start with sum=0 and product=1 (multiplicative identity)
2. **Digit extraction loop**: While n > 0, extract the rightmost digit using n % 10
3. **Update accumulators**: Add digit to sum, multiply digit with product
4. **Remove processed digit**: Use integer division n // 10 to remove the rightmost digit
5. **Final calculation**: Return product - sum

This approach processes digits from right to left, but since addition and multiplication are commutative, the order doesn't affect the final result.

**Complexity**

- Time complexity: $$O(\log n)$$
  Where n is the input number, as we process each digit once (number of digits = log₁₀(n)).

- Space complexity: $$O(1)$$
  We only use a constant amount of extra variables regardless of input size.

_Explanation source: [original post](https://leetcode.com/problems/subtract-the-product-and-sum-of-digits-of-an-integer/solutions/7143294/)_

```java
import java.util.*;

public class Solution1281_SubtractTheProductAndSumOfDigitsOfAnInteger_Approach2 {
    public int subtractProductAndSum(int n) {
        int dsum = 0;
        int dproduct = 1;

        while (n > 0) {
            int digit = n % 10;
            dsum += digit;
            dproduct *= digit;
            n = n / 10;
        }

        return dproduct - dsum;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1281_SubtractTheProductAndSumOfDigitsOfAnInteger_Approach1Test.java`](../../../../../../test/java/leetcode/math_bits/lc_1281_subtract_the_product_and_sum_of_digits_of_an_integer/java/Solution1281_SubtractTheProductAndSumOfDigitsOfAnInteger_Approach1Test.java)
- [`Solution1281_SubtractTheProductAndSumOfDigitsOfAnInteger_Approach2Test.java`](../../../../../../test/java/leetcode/math_bits/lc_1281_subtract_the_product_and_sum_of_digits_of_an_integer/java/Solution1281_SubtractTheProductAndSumOfDigitsOfAnInteger_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
