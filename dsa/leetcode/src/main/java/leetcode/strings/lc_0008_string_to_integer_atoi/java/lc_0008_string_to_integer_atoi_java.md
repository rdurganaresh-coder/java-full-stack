<a id="top"></a>

[← Back to Strings](../../README.md)

<div align="center">

# 🧩 #8 — String to Integer (atoi)

### *Strings · String*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#8** | 🟡 Medium | String | [`Solution0008_StringToIntegerAtoi_Approach1.java`](./Solution0008_StringToIntegerAtoi_Approach1.java) · [`Solution0008_StringToIntegerAtoi_Approach2.java`](./Solution0008_StringToIntegerAtoi_Approach2.java) | [Open Problem](https://leetcode.com/problems/string-to-integer-atoi/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Implement the `myAtoi(string s)` function, which converts a string to a 32-bit signed integer.

The algorithm for `myAtoi(string s)` is as follows:

  1. **Whitespace** : Ignore any leading whitespace (`" "`).
  2. **Signedness** : Determine the sign by checking if the next character is `'-'` or `'+'`, assuming positivity if neither present.
  3. **Conversion** : Read the integer by skipping leading zeros until a non-digit character is encountered or the end of the string is reached. If no digits were read, then the result is 0.
  4. **Rounding** : If the integer is out of the 32-bit signed integer range `[-2^31, 2^31 - 1]`, then round the integer to remain in the range. Specifically, integers less than `-2^31` should be rounded to `-2^31`, and integers greater than `2^31 - 1` should be rounded to `2^31 - 1`.



Return the integer as the final result.

**Note:** ​​​​​​​ You must not use any built-in library function that converts a string to a number (for example, `atoi`, `stoi`, `Integer.parseInt`, `int()`, `parseInt`, `Number()`). Perform the conversion manually.

**Example 1:**

**Input:** s = "42"

**Output:** 42

**Explanation:**
    
    
    The underlined characters are what is read in and the caret is the current reader position.
    Step 1: "42" (no characters read because there is no leading whitespace)
             ^
    Step 2: "42" (no characters read because there is neither a '-' nor '+')
             ^
    Step 3: "_42_ " ("42" is read in)
               ^
    

**Example 2:**

**Input:** s = " -042"

**Output:** -42

**Explanation:**
    
    
    Step 1: "__ -042" (leading whitespace is read and ignored)
                ^
    Step 2: "   _-_ 042" ('-' is read, so the result should be negative)
                 ^
    Step 3: "   -_042_ " ("042" is read in, leading zeros ignored in the result)
                   ^
    

**Example 3:**

**Input:** s = "1337c0d3"

**Output:** 1337

**Explanation:**
    
    
    Step 1: "1337c0d3" (no characters read because there is no leading whitespace)
             ^
    Step 2: "1337c0d3" (no characters read because there is neither a '-' nor '+')
             ^
    Step 3: "_1337_ c0d3" ("1337" is read in; reading stops because the next character is a non-digit)
                 ^
    

**Example 4:**

**Input:** s = "0-1"

**Output:** 0

**Explanation:**
    
    
    Step 1: "0-1" (no characters read because there is no leading whitespace)
             ^
    Step 2: "0-1" (no characters read because there is neither a '-' nor '+')
             ^
    Step 3: "_0_ -1" ("0" is read in; reading stops because the next character is a non-digit)
              ^
    

**Example 5:**

**Input:** s = "words and 987"

**Output:** 0

**Explanation:**

Reading stops at the first non-digit character 'w'.

**Constraints:**

  * `0 <= s.length <= 200`
  * `s` consists of English letters (lower-case and upper-case), digits (`0 - 9`), `' '`, `'+'`, `'-'`, and `'.'`.

---

## ☕ Java Solutions

### 💡 Approach 1: 【Video】O(n) time and O(1) space — [`Solution0008_StringToIntegerAtoi_Approach1.java`](./Solution0008_StringToIntegerAtoi_Approach1.java)

#### 📝 Explanation

**Solution Video Link**

**[⭐️ 8. String to Integer(ATOI) video is available from here](https://youtu.be/X8fROypQSog)**

**You can understand my solution with visualization and I have more +450 videos for technical interviews.**

Thank you for your support!

---

**Approach**

The problem statement already provides hints for the algorithm, so there's not much to explain. We will just follow the steps.

**Problem Requirements**

We need to implement a function that converts a string to a 32-bit signed integer with the following requirements:

1. **Skip leading whitespace characters**
2. **Handle optional signs (+ or -)**
3. **Read and convert digits**
4. **Apply sign and return**

**Algorithm Overview**

**Step by Step Breakdown**

**Step 1: Skip Leading Whitespace**

**Logic:**
- Ignore all leading whitespace characters (spaces)
- Advance the index `i` to the first non-whitespace character
- **Time Complexity**: O(k) where k is the number of leading whitespace characters

**Step 2: Handle Signs**

**Logic:**
- Default to positive (`sign = 1`)
- If `+` or `-` is found, set the sign and advance the index
- Only the first sign is valid (`"+-2"` is invalid)

**Key Points:**
- If no sign is present, proceed to the next step
- Only advance the index when a sign is found

**Step 3: Read and Convert Digits**

**Logic:**
- Continue reading digits and build the integer
- Use `res = res * 10 + digit` to multiply by 10 for the next digit place and add the new digit
- Check for overflow after each digit processing

**Number Construction Example:**

**Step 4: Apply Sign and Return Result**

**Logic:**
- Apply the sign to the final result
- Overflow checks are already completed at this point

**Overflow Handling Details**

The core of this algorithm is **efficient overflow detection**.

**Basic Approach**

**Why This Method Works Well:**

1. **Real-time Detection**: Check for overflow while processing each digit
2. **Simple Conditions**: No complex pre-calculations needed
3. **Early Termination**: Return immediately when overflow is detected

**Concrete Examples**

**Positive Number Overflow:**

**Negative Number Overflow:**

**Edge Case Handling**

**1. Empty String or Whitespace Only**

**2. Invalid Format**

**Examples:**
- `"words and 987"` → `0` (non-digit at start)
- `"4193 with words"` → `4193` (stop at non-digit)

**3. Sign Only**

---

How I Studied LeetCode as a Beginner (That Actually Worked)
**[⭐️ How to Use LeetCode Effectively video is available from here](https://youtu.be/bU_dXCOWHls)**

**Key Takeaways**

Important design principles learned from this `atoi` algorithm:

1. **Step-by-Step Processing**: Break complex problems into smaller steps
2. **Edge Case Consideration**: Account for various input patterns
3. **Efficient Overflow Detection**: Real-time detection rather than pre-checking
4. **Single-Pass Processing**: Achieve O(n) time complexity with one string traversal

This algorithm demonstrates fundamental patterns in string processing and is applicable to many similar problems. The state management and boundary condition handling are particularly important concepts that appear in many algorithmic challenges.

**Conclusion**

The `atoi` implementation showcases how seemingly simple problems can involve sophisticated design considerations. The real-time overflow detection technique and systematic approach to edge case handling make this solution both efficient and robust. Understanding these principles will help you tackle similar string processing and numerical conversion problems with confidence.

**Complexity**

- Time complexity: $$O(n)$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: $$O(1)$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

---

Thank you for reading my post.

---

**⭐️ Next Question**

**[⭐️ Palindrome Number video is available from here](https://youtu.be/CijisxopxqM)**

_Explanation source: [original post](https://leetcode.com/problems/string-to-integer-atoi/solutions/6924378/)_

```java
import java.util.*;

public class Solution0008_StringToIntegerAtoi_Approach1 {
    public int myAtoi(String s) {
        if (s == null || s.length() == 0) {
            return 0;
        }
        
        // Constants for 32-bit signed integer range
        final int INT_MAX = Integer.MAX_VALUE;
        final int INT_MIN = Integer.MIN_VALUE;
        
        int i = 0;
        int n = s.length();
        
        // Step 1: Skip leading whitespace
        while (i < n && s.charAt(i) == ' ') {
            i++;
        }
        
        // Check if we've reached the end
        if (i == n) {
            return 0;
        }
        
        // Step 2: Check for sign
        int sign = 1;
        if (s.charAt(i) == '+') {
            i++;
        } else if (s.charAt(i) == '-') {
            sign = -1;
            i++;
        }
        
        // Step 3: Read digits and convert
        long res = 0;
        while (i < n && Character.isDigit(s.charAt(i))) {
            int digit = s.charAt(i) - '0';
            res = res * 10 + digit;
            
            if (sign * res <= INT_MIN) {
                return INT_MIN;
            }
            if (sign * res >= INT_MAX) {
                return INT_MAX;
            }
            
            i++;
        }
        
        // Step 4: Apply sign and return
        return (int)(res * sign);        
    }
}
```

### 💡 Approach 2: [Beats 100% 🔥] | Beginner Friendly Explanation🚀 | Java, Python, C++, JavaScript — [`Solution0008_StringToIntegerAtoi_Approach2.java`](./Solution0008_StringToIntegerAtoi_Approach2.java)

#### 📝 Explanation

**Intuition**

The problem requires converting a given string into an integer while following specific rules. Key challenges include handling whitespace, signs (`+` and `-`), non-numeric characters, and integer overflow.

A simple **string parsing approach** can be used:
1. Ignore leading whitespace.
2. Determine the sign (`+` or `-`).
3. Convert valid numeric characters to an integer.
4. Stop conversion when a non-numeric character appears.
5. Handle integer overflow by capping the value at `INT_MAX` or `INT_MIN`.

**Approach**

1. **Trim leading spaces** using `trim()`.
2. **Check for sign** at the beginning (`+` or `-`).
3. **Iterate through characters** while they are numeric:
   - Convert each character to a digit.
   - Multiply the existing result by 10 and add the new digit.
   - Check for integer overflow conditions.
4. **Return the final computed integer** with the correct sign.

This approach ensures we efficiently extract and convert the number in **O(n) time complexity**.

**Complexity**

- **Time Complexity:** $$O(n)$$ (where n is the length of the string)
- **Space Complexity:** $$O(1)$$ (constant extra space used)

_Explanation source: [original post](https://leetcode.com/problems/string-to-integer-atoi/solutions/6540523/)_

```java
import java.util.*;

public class Solution0008_StringToIntegerAtoi_Approach2 {
    public int myAtoi(String s) {
        s = s.trim(); // Remove leading whitespace
        int sign = 1, i = 0;
        long res = 0; // Using long to handle overflow cases

        if (s.length() == 0) return 0;

        // Check for sign
        if (s.charAt(0) == '-') { sign = -1; i++; }
        else if (s.charAt(0) == '+') { i++; }

        // Process numerical characters
        while (i < s.length()) {
            char ch = s.charAt(i);
            if (ch < '0' || ch > '9') break; // Stop at non-numeric character

            res = res * 10 + (ch - '0'); // Convert char to number
            if (sign * res > Integer.MAX_VALUE) return Integer.MAX_VALUE; // Handle overflow
            if (sign * res < Integer.MIN_VALUE) return Integer.MIN_VALUE;

            i++;
        }
        return (int) (sign * res);
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0008_StringToIntegerAtoi_Approach1Test.java`](../../../../../../test/java/leetcode/strings/lc_0008_string_to_integer_atoi/java/Solution0008_StringToIntegerAtoi_Approach1Test.java)
- [`Solution0008_StringToIntegerAtoi_Approach2Test.java`](../../../../../../test/java/leetcode/strings/lc_0008_string_to_integer_atoi/java/Solution0008_StringToIntegerAtoi_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
