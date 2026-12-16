<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #415 — Add Strings

### *Bit Manipulation & Math · Math, String, Simulation*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#415** | 🟢 Easy | Math, String, Simulation | [`Solution0415_AddStrings_Approach1.java`](./Solution0415_AddStrings_Approach1.java) · [`Solution0415_AddStrings_Approach2.java`](./Solution0415_AddStrings_Approach2.java) | [Open Problem](https://leetcode.com/problems/add-strings/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given two non-negative integers, `num1` and `num2` represented as string, return _the sum of_ `num1` _and_ `num2` _as a string_.

You must solve the problem without using any built-in library for handling large integers (such as `BigInteger`). You must also not convert the inputs to integers directly.

**Example 1:**
    
    
    **Input:** num1 = "11", num2 = "123"
    **Output:** "134"
    

**Example 2:**
    
    
    **Input:** num1 = "456", num2 = "77"
    **Output:** "533"
    

**Example 3:**
    
    
    **Input:** num1 = "0", num2 = "0"
    **Output:** "0"
    

**Constraints:**

  * `1 <= num1.length, num2.length <= 10^4`
  * `num1` and `num2` consist of only digits.
  * `num1` and `num2` don't have any leading zeros except for the zero itself.

---

## ☕ Java Solutions

### 💡 Approach 1: simple solution — [`Solution0415_AddStrings_Approach1.java`](./Solution0415_AddStrings_Approach1.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
Given two non-negative integers, num1 and num2 represented as string, return the sum of num1 and num2 as a string.

You must solve the problem without using any built-in library for handling large integers (such as BigInteger). You must also not convert the inputs to integers directly.
**Approach**

<!-- Describe your approach to solving the problem. -->
So our approach is simple so we have to get the ascii values of the string numbers adn we apply the sum.
Now we would be having the carry so we would include that. From last we have to consider that characters from both numbers and add them.
By doin sum/10 we would get the number which has to be carried and sum510 which has to be the last units digit number which is fixed.
this process will be continued untill we have no more characters left in both the strings and even  no carry left.
Because some time we would have no digits left but still we would have carry like :-
999
+999
............
1000

At last the result which we append is actually in reverse so we have to convert that in to string and reverse it.
As we are using string Builder we can change the strings in java.

**Complexity**

- Time complexity: O(max(n, m)), where n is the length of num1 and m is the length of num2
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O(max(n, m))
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/add-strings/solutions/7043072/)_

```java
import java.util.*;

public class Solution0415_AddStrings_Approach1 {
    public String addStrings(String num1, String num2) {
        int i= num1.length()-1;
        int j = num2.length()-1;
        int carry =0;
        StringBuilder sb = new StringBuilder();
        while(i>=0||j>=0||carry!=0)
        {
            int d1=(i>=0)?num1.charAt(i)-'0':0;
            int d2=(j>=0)?num2.charAt(j)-'0':0;
            int sum = d1+d2+carry;
             carry = sum/10;
            sb.append(sum%10);
            i--;
            j--;
        }
        return sb.reverse().toString();
        
    }
}
```

### 💡 Approach 2: 💯✅BEST SOLUTION🗝️| BEATS 100% 🍨| (C++/Java/Python/Javascript) — [`Solution0415_AddStrings_Approach2.java`](./Solution0415_AddStrings_Approach2.java)

#### 📝 Explanation

**Intuition**

To add two large numbers represented as strings, we simulate manual addition from the least significant digit to the most significant digit, managing the carry at each step.

**Approach**

1. Initialize two pointers `i` and `j` to point to the last characters of `num1` and `num2` respectively.
2. Set `carry` to 0 and prepare an empty string `result` to store the output.
3. While either pointer is within bounds of their respective strings or `carry` is non-zero:
   - Fetch the current digit from `num1` if `i` is valid, otherwise use 0.
   - Fetch the current digit from `num2` if `j` is valid, otherwise use 0.
   - Compute the sum of the two digits and the carry.
   - Extract the least significant digit of the sum and append it to the `result`.
   - Update the carry to be the most significant digit of the sum.
   - Decrement both pointers `i` and `j`.
4. After exiting the loop, reverse the `result` string to reflect the correct order of the sum.
5. Return the `result`.

**Complexity**

- **Time Complexity:**
  - `O(max(m, n))`, where `m` and `n` are the lengths of `num1` and `num2`.
- **Space Complexity:**
  - `O(max(m, n))`, for storing the result string.

_Explanation source: [original post](https://leetcode.com/problems/add-strings/solutions/6272553/)_

```java
import java.util.*;

public class Solution0415_AddStrings_Approach2 {
    public String addStrings(String num1, String num2) {
        int i = num1.length() - 1, j = num2.length() - 1;
        int carry = 0;
        StringBuilder result = new StringBuilder();

        while (i >= 0 || j >= 0 || carry != 0) {
            int digit1 = i >= 0 ? num1.charAt(i) - '0' : 0;
            int digit2 = j >= 0 ? num2.charAt(j) - '0' : 0;

            int total = digit1 + digit2 + carry;
            carry = total / 10;

            result.append(total % 10);

            i--;
            j--;
        }

        return result.reverse().toString();
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0415_AddStrings_Approach1Test.java`](../../../../../../test/java/leetcode/math_bits/lc_0415_add_strings/java/Solution0415_AddStrings_Approach1Test.java)
- [`Solution0415_AddStrings_Approach2Test.java`](../../../../../../test/java/leetcode/math_bits/lc_0415_add_strings/java/Solution0415_AddStrings_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
