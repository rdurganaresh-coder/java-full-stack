<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #3461 — Check If Digits Are Equal in String After Operations I

### *Bit Manipulation & Math · Math, String, Simulation, Combinatorics, Number Theory*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3461** | 🟢 Easy | Math, String, Simulation, Combinatorics, Number Theory | [`Solution3461_CheckIfDigitsAreEqualInStringAfterOperationsI_Approach1.java`](./Solution3461_CheckIfDigitsAreEqualInStringAfterOperationsI_Approach1.java) · [`Solution3461_CheckIfDigitsAreEqualInStringAfterOperationsI_Approach2.java`](./Solution3461_CheckIfDigitsAreEqualInStringAfterOperationsI_Approach2.java) · [`Solution3461_CheckIfDigitsAreEqualInStringAfterOperationsI_Approach3.java`](./Solution3461_CheckIfDigitsAreEqualInStringAfterOperationsI_Approach3.java) | [Open Problem](https://leetcode.com/problems/check-if-digits-are-equal-in-string-after-operations-i/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a string `s` consisting of digits. Perform the following operation repeatedly until the string has **exactly** two digits:

  * For each pair of consecutive digits in `s`, starting from the first digit, calculate a new digit as the sum of the two digits **modulo** 10.
  * Replace `s` with the sequence of newly calculated digits, _maintaining the order_ in which they are computed.



Return `true` if the final two digits in `s` are the **same** ; otherwise, return `false`.

**Example 1:**

**Input:** s = "3902"

**Output:** true

**Explanation:**

  * Initially, `s = "3902"`
  * First operation: 
    * `(s[0] + s[1]) % 10 = (3 + 9) % 10 = 2`
    * `(s[1] + s[2]) % 10 = (9 + 0) % 10 = 9`
    * `(s[2] + s[3]) % 10 = (0 + 2) % 10 = 2`
    * `s` becomes `"292"`
  * Second operation: 
    * `(s[0] + s[1]) % 10 = (2 + 9) % 10 = 1`
    * `(s[1] + s[2]) % 10 = (9 + 2) % 10 = 1`
    * `s` becomes `"11"`
  * Since the digits in `"11"` are the same, the output is `true`.



**Example 2:**

**Input:** s = "34789"

**Output:** false

**Explanation:**

  * Initially, `s = "34789"`.
  * After the first operation, `s = "7157"`.
  * After the second operation, `s = "862"`.
  * After the third operation, `s = "48"`.
  * Since `'4' != '8'`, the output is `false`.



**Constraints:**

  * `3 <= s.length <= 100`
  * `s` consists of only digits.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution3461_CheckIfDigitsAreEqualInStringAfterOperationsI_Approach1.java`](./Solution3461_CheckIfDigitsAreEqualInStringAfterOperationsI_Approach1.java)

```java
import java.util.*;

public class Solution3461_CheckIfDigitsAreEqualInStringAfterOperationsI_Approach1 {

    public boolean hasSameDigits(String s) {
        int n = s.length();
        char[] sArray = s.toCharArray();
        for (int i = 1; i <= n - 2; i++) {
            for (int j = 0; j <= n - 1 - i; j++) {
                int digit1 = sArray[j] - '0';
                int digit2 = sArray[j + 1] - '0';
                sArray[j] = (char) (((digit1 + digit2) % 10) + '0');
            }
        }
        return sArray[0] == sArray[1];
    }
}
```

### 💡 Approach 2: ✅ O(n) -> O(1) Space [C++/Python/Java] — [`Solution3461_CheckIfDigitsAreEqualInStringAfterOperationsI_Approach2.java`](./Solution3461_CheckIfDigitsAreEqualInStringAfterOperationsI_Approach2.java)

#### 📝 Explanation

**🚀 Approach**

- We simply traverse through the string and store the modulo `10` of **adjacent characters** in a different string.
- Then once we've reached the end of our string, we reset our `i` and update our **main string** and **keep continuing** this process while the size of our main string `s`, is `> 2`.
- We simply check for the condition at the end and accordingly return the output.
- **Space Complexity :** $$O(n)$$
---
**💻 Implementation**

---
**💡 Using O(1) Space**

- We can further reduce our previous approach to $$O(1)$$ space [For C++] by simply performing **changes in the original string** while traversing.
---
**🛠️ Implementation**

---

_Explanation source: [original post](https://leetcode.com/problems/check-if-digits-are-equal-in-string-after-operations-i/solutions/7293684/)_

```java
import java.util.*;

public class Solution3461_CheckIfDigitsAreEqualInStringAfterOperationsI_Approach2 {
    public boolean hasSameDigits(String s) {
        int i = 0;
        String res = "";
        while (s.length() > 2 && i < s.length() - 1) {
            res += (char) ((((s.charAt(i) - '0') + (s.charAt(i + 1) - '0')) % 10) + '0');
            i++;
            if (i == s.length() - 1) {
                s = res;
                i = 0;
                res = "";
            }
        }
        return s.length() == 2 && s.charAt(0) == s.charAt(1);
    }
}
```

### 💡 Approach 3: Beats 100% in runtime | C++ | Java | Python | In-place Reduction — [`Solution3461_CheckIfDigitsAreEqualInStringAfterOperationsI_Approach3.java`](./Solution3461_CheckIfDigitsAreEqualInStringAfterOperationsI_Approach3.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
- We repeatedly replace the string with the string of sums of adjacent digits (each sum taken mod 10) until only two digits remain.
- At each reduction layer we only need the current adjacent values to compute the next layer’s digits. That means we can perform the operation in-place on the same string buffer rather than allocating new strings each time.
- This yields a simple and memory-efficient solution: we overwrite the left side of the string in each pass, and we track how many layers we’ve reduced using a counter. Stop when only two characters remain (i.e., when `len - layers == 2`).
**Approach**

<!-- Describe your approach to solving the problem. -->
1. Convert the input to a mutable buffer (in C++ the `string` is already mutable).
2. Maintain a counter `iteration` (how many reduction passes we’ve done).
3. While the length remaining (`s.size() - iteration`) is more than 2:
    - For `i` from `0` to `(s.size() - 1 - iteration) - 1`, set` s[i] = ((s[i]-'0') + (s[i+1]-'0')) % 10 + '0'`.
    - Increment `iteration` to indicate one layer reduced.
4. After the loop, we have the final two digits in `s[0]` and `s[1]`. Return `s[0] == s[1]`.
5. This works in-place so extra space is constant (O(1)), and time is dominated by repeated passes shrinking the active prefix one by one.
**Complexity**

- Time complexity: $$O(n^2)$$, the first pass does ~n operations, the second ~n-1, and so on, summing to $$O(n*(n-1)/2)$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: $$O(1)$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
**Example**

Input: `s = "999"`

Step 1 (iteration 0): compute adjacent sums mod 10
- s[0] = (9+9)%10 = 8 → s becomes `"989"` (we only overwrite left positions; conceptual buffer)
- s[1] = (9+9)%10 = 8 → s becomes `"889"`
Now `iteration = 1`. Active length = `3 - 1 = 2` → stop.

Final two digits: `"88"` → equal → return `true`.
So `hasSameDigits("999") == true`.

---

_Explanation source: [original post](https://leetcode.com/problems/check-if-digits-are-equal-in-string-after-operations-i/solutions/7293710/)_

```java
import java.util.*;

public class Solution3461_CheckIfDigitsAreEqualInStringAfterOperationsI_Approach3 {
    public boolean hasSameDigits(String s) {
        int iteration = 0; // Tracks how many layers of reduction have been done
        char[] arr = s.toCharArray();

        // Continue reducing until only two digits remain
        while (arr.length - iteration != 2) {
            // Replace each character with the sum of adjacent digits (mod 10)
            for (int i = 0; i < arr.length - 1 - iteration; i++) {
                arr[i] = (char)(((arr[i] - '0') + (arr[i + 1] - '0')) % 10 + '0');
            }
            iteration++;
        }

        // Return true if the final two digits are equal
        return arr[0] == arr[1];
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3461_CheckIfDigitsAreEqualInStringAfterOperationsI_Approach1Test.java`](../../../../../../test/java/leetcode/math_bits/lc_3461_check_if_digits_are_equal_in_string_after_operations_i/java/Solution3461_CheckIfDigitsAreEqualInStringAfterOperationsI_Approach1Test.java)
- [`Solution3461_CheckIfDigitsAreEqualInStringAfterOperationsI_Approach2Test.java`](../../../../../../test/java/leetcode/math_bits/lc_3461_check_if_digits_are_equal_in_string_after_operations_i/java/Solution3461_CheckIfDigitsAreEqualInStringAfterOperationsI_Approach2Test.java)
- [`Solution3461_CheckIfDigitsAreEqualInStringAfterOperationsI_Approach3Test.java`](../../../../../../test/java/leetcode/math_bits/lc_3461_check_if_digits_are_equal_in_string_after_operations_i/java/Solution3461_CheckIfDigitsAreEqualInStringAfterOperationsI_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
