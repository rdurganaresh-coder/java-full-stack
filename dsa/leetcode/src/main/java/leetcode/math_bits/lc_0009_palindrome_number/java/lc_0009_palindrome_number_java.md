<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #9 — Palindrome Number

### *Bit Manipulation & Math · Math*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#9** | 🟢 Easy | Math | [`Solution0009_PalindromeNumber_Approach1.java`](./Solution0009_PalindromeNumber_Approach1.java) · [`Solution0009_PalindromeNumber_Approach2.java`](./Solution0009_PalindromeNumber_Approach2.java) · [`Solution0009_PalindromeNumber_Approach3.java`](./Solution0009_PalindromeNumber_Approach3.java) | [Open Problem](https://leetcode.com/problems/palindrome-number/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given an integer `x`, return `true` if `x` is a **palindrome** , and `false` otherwise.

**Example 1:**
    
    
    **Input:** x = 121
    **Output:** true
    **Explanation:** 121 reads as 121 from left to right and from right to left.
    

**Example 2:**
    
    
    **Input:** x = -121
    **Output:** false
    **Explanation:** From left to right, it reads -121. From right to left, it becomes 121-. Therefore it is not a palindrome.
    

**Example 3:**
    
    
    **Input:** x = 10
    **Output:** false
    **Explanation:** Reads 01 from right to left. Therefore it is not a palindrome.
    

**Constraints:**

  * `-2^31 <= x <= 2^31 - 1`



**Follow up:** Could you solve it without converting the integer to a string?

---

## ☕ Java Solutions

### 💡 Approach 1: 【Video】Using remainder — [`Solution0009_PalindromeNumber_Approach1.java`](./Solution0009_PalindromeNumber_Approach1.java)

#### 📝 Explanation

**Intuition**

Using remainder

---

**Solution Video Link**

**[⭐️ 9. Palindrome Number video is available from here](https://youtu.be/CijisxopxqM)**

**I have more +450 videos for technical interviews. Check it out!!**

Thank you for your support!

---

**Approach**

A point to solve question is that how we can reverse an input number.

To do that, we use an remainder of devided by `10`.

`1` is ones place of `121`. Next, we need `2` to create reversed number of `121`. How can we get `2` from `121`.

I think the easiest way to get `2` is that devide by `10` before we get `2`. This is just an answer of division, not an remainder.

We use `12` to get `2`.

Next, we do the same thing. Devide by `10` and get an remainder.

But problem is how can we create `12` as a reversed number. If we add `2` to `reverse`, we will get `3` which we don't want.

To create `12` as the reversed number, we should mutiply `10` with reversed number before we add the new remainder(= `2`).

After that, add `2` to `10`, so that we can create `12` as the reversed number.

We will repeat the same algorithm. I'll speed up.

Now, we have `121` as a complete reversed number. All we have to do is just compare the reversed number(= `121`) with original input number(= `121`).

But there is another problem. We divide the input number by `10`, so now the number is not `121`, it's actually `0` now.

To avoid the problem, we copy the input number before we start the main algorithm above, so that we can easily compare the two numbers.

Easy!😄
Let's see a real solution codes and step by step algorithm!

---

How I Studied LeetCode as a Beginner (That Actually Worked)
**[⭐️ How to Use LeetCode Effectively video is available from here](https://youtu.be/bU_dXCOWHls)**

---

**Complexity**

- Time complexity: $$O(log x)$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: $$O(1)$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

**Step by Step Algorithm**

1. **Check for Negative Number**:
   - If the input number `x` is negative, return `False`, as negative numbers cannot be palindromes.

2. **Initialize Variables**:
   - `reverse`: Initialize a variable to store the reverse of the input number. Start with 0.
   - `xcopy`: Create a copy of the original input number `x` to compare with the reversed number later.

3. **Reverse the Number**:
   - Start a while loop that continues until the input number `x` becomes 0.
   - In each iteration:
     - Get the last digit of `x` by taking the remainder when divided by 10 (this is `x % 10`).
     - Add this last digit to the `reverse` variable after shifting the existing digits one place to the left (`reverse * 10`).
     - Update `x` by removing its last digit (integer division by 10: `x //= 10`).

4. **Check for Palindrome**:
   - After reversing the number, compare the reversed number (`reverse`) with the original number (`xcopy`).
   - If they are equal, return `True`, indicating that the original number is a palindrome. Otherwise, return `False`.

This algorithm checks if a given integer is a palindrome by reversing its digits and comparing the reversed number with the original number. If they are the same, the number is a palindrome; otherwise, it's not.

---

Thank you for reading my post.

**⭐️ Subscribe URL**

---

**Next Question**

**[⭐️ Container With Most Water video is available from here](https://youtu.be/-nvQm6f84Yg)**

_Explanation source: [original post](https://leetcode.com/problems/palindrome-number/solutions/6044650/)_

```java
import java.util.*;

public class Solution0009_PalindromeNumber_Approach1 {
    public boolean isPalindrome(int x) {
        if (x < 0) {
            return false;
        }

        int reverse = 0;
        int xcopy = x;

        while (x > 0) {
            reverse = (reverse * 10) + (x % 10);
            x /= 10;
        }

        return reverse == xcopy;        
    }
}
```

### 💡 Approach 2: 💌EASYYYYY CODE✅🍨CLEAR & SIMPLE EXPLANATION || BEATS 💯🗝️[C++/Java/Py3/JS]⚡💌 — [`Solution0009_PalindromeNumber_Approach2.java`](./Solution0009_PalindromeNumber_Approach2.java)

#### 📝 Explanation

**Intuition**

The task is to determine if an integer reads the same backward as forward. For example:
- `121` is a palindrome because reversing it gives `121`.
- `-121` is not a palindrome because of the `-` sign, which doesn't match when reversed.

**Key Observations**

1. **Negative Numbers**: Any negative number is not a palindrome because the `-` sign introduces a mismatch.
2. **Ending with Zero**: Numbers like `10`, `100` are not palindromes because leading zeros are not valid (e.g., `10` reversed becomes `01`).
3. **Avoid Overflow**: When reversing the entire number, we risk exceeding integer limits, so we must handle overflow explicitly.

Instead of converting the number into a string, we use a mathematical approach:
- Reverse **half** of the digits and compare them with the other half.
- This avoids overflow and makes the algorithm space-efficient.

---

**Approach**

1. **Handle Edge Cases**:
   - If `x < 0`, immediately return `false`.
   - If `x % 10 == 0` and `x != 0`, return `false` (e.g., `10` is not a palindrome).

2. **Reverse Digits Safely**:
   - Extract digits from the number using modulo (`%`) and integer division (`//`).
   - Rebuild the reversed number step-by-step.
   - Check for integer overflow using the condition:
     `reversed > (INT_MAX - digit) / 10`.

3. **Compare Halves**:
   - Stop reversing once the reversed half is greater than or equal to the remaining half of the number.
   - Compare the two halves:
     - For numbers with an even number of digits, both halves will be identical.
     - For numbers with an odd number of digits, ignore the middle digit by dividing the reversed half by `10`.

---

**Why This Approach Works**

1. **Half-Reversal**:
   - By reversing only half the number, we avoid unnecessary computation and integer overflow.
2. **Mathematical Validation**:
   - Comparing the reversed half with the remaining half ensures correctness.

3. **Efficiency**:
   - The algorithm processes digits one-by-one, making it both time and space-efficient.

---

**Complexity**

- **Time Complexity**: `O(log10(x))`
  The number of digits in `x` determines the number of iterations. For a number with `d` digits, the complexity is proportional to `O(d)`.

- **Space Complexity**: `O(1)`
  We use only a few integer variables, so the space usage is constant.

---

_Explanation source: [original post](https://leetcode.com/problems/palindrome-number/solutions/6325628/)_

```java
import java.util.*;

public class Solution0009_PalindromeNumber_Approach2 {
    public boolean isPalindrome(int x) {
        if (x < 0 || (x % 10 == 0 && x != 0)) {
            return false;
        }

        int reversedHalf = 0;
        while (x > reversedHalf) {
            reversedHalf = reversedHalf * 10 + x % 10;
            x /= 10;
        }return x == reversedHalf || x == reversedHalf / 10;
    }
}
```

### 💡 Approach 3: NeetCode Optimal Java — [`Solution0009_PalindromeNumber_Approach3.java`](./Solution0009_PalindromeNumber_Approach3.java)

```java
import java.util.*;

public class Solution0009_PalindromeNumber_Approach3 {
    public boolean isPalindrome(int x) {
        if(x < 0) return false;
        
        long div = 1;
        while(x >= 10 * div)
            div *= 10;
        
        while(x > 0) {
            if(x / div != x % 10) return false;
            x = (int)((x % div) / 10);
            div = div / 100;
        }
        return true;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0009_PalindromeNumber_Approach1Test.java`](../../../../../../test/java/leetcode/math_bits/lc_0009_palindrome_number/java/Solution0009_PalindromeNumber_Approach1Test.java)
- [`Solution0009_PalindromeNumber_Approach2Test.java`](../../../../../../test/java/leetcode/math_bits/lc_0009_palindrome_number/java/Solution0009_PalindromeNumber_Approach2Test.java)
- [`Solution0009_PalindromeNumber_Approach3Test.java`](../../../../../../test/java/leetcode/math_bits/lc_0009_palindrome_number/java/Solution0009_PalindromeNumber_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
