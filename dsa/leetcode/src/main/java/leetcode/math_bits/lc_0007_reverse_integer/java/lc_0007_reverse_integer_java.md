<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #7 — Reverse Integer

### *Bit Manipulation & Math · Math*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#7** | 🟡 Medium | Math | [`Solution0007_ReverseInteger_Approach1.java`](./Solution0007_ReverseInteger_Approach1.java) · [`Solution0007_ReverseInteger_Approach2.java`](./Solution0007_ReverseInteger_Approach2.java) · [`Solution0007_ReverseInteger_Approach3.java`](./Solution0007_ReverseInteger_Approach3.java) | [Open Problem](https://leetcode.com/problems/reverse-integer/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given a signed 32-bit integer `x`, return `x` _with its digits reversed_. If reversing `x` causes the value to go outside the signed 32-bit integer range `[-2^31, 2^31 - 1]`, then return `0`.

**Assume the environment does not allow you to store 64-bit integers (signed or unsigned).**

**Example 1:**
    
    
    **Input:** x = 123
    **Output:** 321
    

**Example 2:**
    
    
    **Input:** x = -123
    **Output:** -321
    

**Example 3:**
    
    
    **Input:** x = 120
    **Output:** 21
    

**Constraints:**

  * `-2^31 <= x <= 2^31 - 1`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution0007_ReverseInteger_Approach1.java`](./Solution0007_ReverseInteger_Approach1.java)

```java
import java.util.*;

public class Solution0007_ReverseInteger_Approach1 {
    public int reverse(int x) {
        int rev = 0;
        while (x != 0) {
            int pop = x % 10;
            x /= 10;
            if (
                rev > Integer.MAX_VALUE / 10 ||
                (rev == Integer.MAX_VALUE / 10 && pop > 7)
            ) return 0;
            if (
                rev < Integer.MIN_VALUE / 10 ||
                (rev == Integer.MIN_VALUE / 10 && pop < -8)
            ) return 0;
            rev = rev * 10 + pop;
        }
        return rev;
    }
}
```

### 💡 Approach 2: 【Video】Using remainder — [`Solution0007_ReverseInteger_Approach2.java`](./Solution0007_ReverseInteger_Approach2.java)

#### 📝 Explanation

**Intuition**

Convert input to string or use remainders.

**Solution Video Link**

**[⭐️ 7. Reverse Integer video is available from here](https://youtu.be/Y_NCKgC3BiM)**

**You can understand my solution with visualization and I have more +450 videos for technical interviews.**

Thank you for your support!

---

**Approach**

This question doesn't allow us to use 64-bit integer, so the first two solution are wrong but I think it's good to have multiple solutions for real interview. I'll show you three ways to solve this question.

**Solution 1 - Convert to string**

**We may use 64 bit integers.**

Simply, if we convert input number to string, we can reverse the string number then convert it to integer again.

Convert to string.

Then reverse "123".

Then Convert it to integer again.

Be careful! We have also negative case. In that case, start reversing the string from `index 1`, not `index 0`.

Easy!😄
Let's see a solution codes and step by step algorithm!

---

⭐️ I recently created a video on how I've been using LeetCode to learn.

**[How To Use LeetCode effectively video is available from here](https://youtu.be/bU_dXCOWHls)**

---

**Step by step algorithm**

1. **Initialize the result variable `res`**:

    - We start by initializing the variable `res` to store the reversed integer.

2. **Check if the input number `x` is negative**:

    - We check if the given integer `x` is negative.

3. **Reverse the digits of the integer**:

    - If `x` is negative, we convert it to a string, remove the negative sign (`str(x)[1:]`), reverse the string (`[::-1]`), convert it back to an integer, and then multiply by -1 to keep the sign negative.

4. **Handle positive integers**:

    - If `x` is positive, we simply convert it to a string, reverse the string, and then convert it back to an integer.

5. **Check for overflow**:

    - We check if the reversed integer `res` is within the range of a 32-bit signed integer. If it exceeds this range, we return 0 to indicate overflow.

6. **Return the reversed integer**:

    - Finally, we return the reversed integer.

Overall, the code efficiently reverses the digits of the given integer while handling negative numbers and checking for overflow. It demonstrates a concise approach to solve the problem.

---

**Solution 2 - Using remainder**

**We may use 64 bit integers.**

Let me use the same input.

In the end, we want to return `321`, so how we can move `3` to the first position?

My strategy is to use remainder divided by `10`.

We can get `3` easily and add `3` to result variable(=`res`).

But the next question is "How can we get `2` from `123`?"

My answer is to divide `123` by `10` so that we can get `12` for the next process. This time not remainder, we use the answer.

We will get remainder of

The next problem is now `res = 3` and we got `2`. We want to create `32` right? Because in the end we want to return `321`. How can we create `32` with `3` and `2`?

My answer is to multiply `10` with `res`, then add remainder(= `2`) to it.

---

⭐️ Points

---

We got `32`. Next, we want `1` to create `321`, so devide `12` by `10`.

Then we use the same formula above.

When we reach `0`, we finish iteration.

Of course, we handle negative case, but I believe you can understand it easily if you see the solution codes. Just convert a negative to a positive, reverse numbers, then convert the positive to a negative before we return output.

---

**Step by step algorithm**

1. **Initialize a boolean variable to track negativity**:

    - We initialize a boolean variable `is_negative` to keep track of whether the input integer `x` is negative.

2. **Check if the input number `x` is negative**:

    - If the input integer `x` is negative, we set `is_negative` to `True` and make `x` positive by multiplying it by -1.

3. **Reverse the digits of the integer**:

    - We initialize a variable `res` to store the reversed integer.
    - Inside the `while` loop, we repeatedly extract the last digit of `x` using the modulo operator `%`, add it to the current value of `res` multiplied by 10, and then update `x` by removing its last digit using integer division `//`.

4. **Check for integer overflow**:

    - We check if the reversed integer `res` exceeds the range of a 32-bit signed integer. If it does, we return 0 to indicate integer overflow.

5. **Return the reversed integer**:

    - If the original input integer `x` was negative, we return the reversed integer with a negative sign. Otherwise, we return the reversed integer as is.

The code efficiently reverses the digits of the given integer while handling negative numbers and checking for integer overflow. It demonstrates a concise approach to solve the problem.

---

**Solution 3**

To aovid 64 bit integer, let me modify solution 2. We use almost the same logic. Just we check the current `res` before we create the next digit with `res`.

---

---

⭐️ Related Question - Palindrome Number #9

**[⭐️ Palindrome Number video is available from here](https://youtu.be/CijisxopxqM)**

[

_Explanation source: [original post](https://leetcode.com/problems/reverse-integer/solutions/5428589/)_

```java
import java.util.*;

public class Solution0007_ReverseInteger_Approach2 {
    public int reverse(int x) {
        int res = 0;
        boolean isNegative = x < 0;
        String strX = String.valueOf(Math.abs(x));
        StringBuilder sb = new StringBuilder(strX).reverse();
        
        try {
            res = Integer.parseInt(sb.toString());
        } catch (NumberFormatException e) {
            return 0;
        }
        
        return isNegative ? -res : res;       
    }
}
```

### 💡 Approach 3: [Beats 100%🔥] | Recursive Method in Easy Form 🚀 | C++, Java, Python3, JavaScript — [`Solution0007_ReverseInteger_Approach3.java`](./Solution0007_ReverseInteger_Approach3.java)

#### 📝 Explanation

**🧠 Intuition**

The problem is to reverse the digits of an integer while handling overflow. A recursive approach can simulate reversing digit-by-digit while carrying an accumulating result. The idea is to peel off the last digit and push it to the reversed number until the original number is exhausted.

---

**🛠️ Approach**

We use a recursive function that takes the current number `x` and the reversed number built so far `rev`.
At each step:

* **Base case**: If `x == 0`, we have reversed all digits, so return `rev`.
* **Overflow check**: Before multiplying `rev` by 10 and adding a digit, ensure it won’t overflow 32-bit signed integer limits.

  * If `rev > Integer.MAX_VALUE / 10`, any further digit would cause overflow.
  * Similarly for negative values with `Integer.MIN_VALUE / 10`.
* **Process digit**:

  * Extract the last digit using `x % 10`.
  * Remove the digit from `x` using `x / 10`.
  * Add this digit to `rev * 10` and continue recursion.

This continues until all digits are reversed or overflow is detected.

---

**⏱️ Complexity**

* **Time Complexity:** $O(\log_{10}(n))$ where `n` is the input number.
* **Space Complexity:** $O(\log_{10}(n))$ due to recursive call stack depth.

---

---

1.

_Explanation source: [original post](https://leetcode.com/problems/reverse-integer/solutions/6743679/)_

```java
import java.util.*;

public class Solution0007_ReverseInteger_Approach3 {
    public int reverse(int x) {
        return solution(x, 0);
    }

    public int solution(int x, int rev) {
        if (x == 0) return rev;
        if (rev > Integer.MAX_VALUE / 10 || rev < Integer.MIN_VALUE / 10) return 0;

        int rem = x % 10;
        x = x / 10;
        rev = rev * 10 + rem;

        return solution(x, rev);
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0007_ReverseInteger_Approach1Test.java`](../../../../../../test/java/leetcode/math_bits/lc_0007_reverse_integer/java/Solution0007_ReverseInteger_Approach1Test.java)
- [`Solution0007_ReverseInteger_Approach2Test.java`](../../../../../../test/java/leetcode/math_bits/lc_0007_reverse_integer/java/Solution0007_ReverseInteger_Approach2Test.java)
- [`Solution0007_ReverseInteger_Approach3Test.java`](../../../../../../test/java/leetcode/math_bits/lc_0007_reverse_integer/java/Solution0007_ReverseInteger_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
