<a id="top"></a>

[← Back to Strings](../../README.md)

<div align="center">

# 🧩 #2264 — Largest 3-Same-Digit Number in String

### *Strings · String*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2264** | 🟢 Easy | String | [`Solution2264_Largest3SameDigitNumberInString_Approach1.java`](./Solution2264_Largest3SameDigitNumberInString_Approach1.java) · [`Solution2264_Largest3SameDigitNumberInString_Approach2.java`](./Solution2264_Largest3SameDigitNumberInString_Approach2.java) · [`Solution2264_Largest3SameDigitNumberInString_Approach3.java`](./Solution2264_Largest3SameDigitNumberInString_Approach3.java) | [Open Problem](https://leetcode.com/problems/largest-3-same-digit-number-in-string/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a string `num` representing a large integer. An integer is **good** if it meets the following conditions:

  * It is a **substring** of `num` with length `3`.
  * It consists of only one unique digit.



Return _the**maximum good** integer as a **string** or an empty string _`""`_if no such integer exists_.

Note:

  * A **substring** is a contiguous sequence of characters within a string.
  * There may be **leading zeroes** in `num` or a good integer.



**Example 1:**
    
    
    **Input:** num = "6** _777_** 133339"
    **Output:** "777"
    **Explanation:** There are two distinct good integers: "777" and "333".
    "777" is the largest, so we return "777".
    

**Example 2:**
    
    
    **Input:** num = "23** _000_** 19"
    **Output:** "000"
    **Explanation:** "000" is the only good integer.
    

**Example 3:**
    
    
    **Input:** num = "42352338"
    **Output:** ""
    **Explanation:** No substring of length 3 consists of only one unique digit. Therefore, there are no good integers.
    

**Constraints:**

  * `3 <= num.length <= 1000`
  * `num` only consists of digits.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution2264_Largest3SameDigitNumberInString_Approach1.java`](./Solution2264_Largest3SameDigitNumberInString_Approach1.java)

```java
import java.util.*;

public class Solution2264_Largest3SameDigitNumberInString_Approach1 {
    private List<String> sameDigitNumbers = List.of("999", "888", "777", "666", "555", "444", "333", "222", "111", "000");

    // Check whether the 'num' string contains the 'sameDigitNumber' string or not.
    private boolean contains(String sameDigitNumber, String num) {
        for (int index = 0; index <= num.length() - 3; ++index) {
            if (num.charAt(index) == sameDigitNumber.charAt(0) &&
                num.charAt(index + 1) == sameDigitNumber.charAt(1) &&
                num.charAt(index + 2) == sameDigitNumber.charAt(2)) {
                return true;
            }
        }
        return false;
    }

    public String largestGoodInteger(String num) {
        // Iterate on all 'sameDigitNumbers' and check if the string 'num' contains it.
        for (String sameDigitNumber : sameDigitNumbers) {
            if (contains(sameDigitNumber, num)) {
                // Return the current 'sameDigitNumbers'.
                return sameDigitNumber;
            }
        }
        // No 3 consecutive same digits are present in the string 'num'.
        return "";
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution2264_Largest3SameDigitNumberInString_Approach2.java`](./Solution2264_Largest3SameDigitNumberInString_Approach2.java)

```java
import java.util.*;

public class Solution2264_Largest3SameDigitNumberInString_Approach2 {
    public String largestGoodInteger(String num) {
        // Assign 'maxDigit' to the NUL character (smallest ASCII value character)
        char maxDigit = '\0';

        // Iterate on characters of the num string.
        for (int index = 0; index <= num.length() - 3; ++index) {
            // If 3 consecutive characters are the same, 
            // store the character in 'maxDigit' if it's bigger than what it already stores.
            if (num.charAt(index) == num.charAt(index + 1) && num.charAt(index) == num.charAt(index + 2)) {
                maxDigit = (char) Math.max(maxDigit, num.charAt(index));
            }
        }

        // If 'maxDigit' is NUL, return an empty string; otherwise, return a string of size 3 with 'maxDigit' characters.
        return maxDigit == '\0' ? "" : new String(new char[]{maxDigit, maxDigit, maxDigit});
    }
}
```

### 💡 Approach 3: ✅ Simple Trick💡|100% Runtime Beat⚡🧩🚀 Sliding Window 💡🚀|🔍Largest Good Integer via Direct Scan🎯 — [`Solution2264_Largest3SameDigitNumberInString_Approach3.java`](./Solution2264_Largest3SameDigitNumberInString_Approach3.java)

#### 📝 Explanation

**2264. Largest 3-Same-Digit Number in String**

**Problem Restatement**

We are given a string `num` that represents a large integer.
We need to find the **largest substring** of length **3** where all digits are the same.
If there is no such substring, return an empty string.

---

**Intuition**

A "good integer" is:
1. Exactly **3 digits long**.
2. All three digits are **identical**.

Example of good integers: `"000"`, `"777"`, `"555"`.
Example of non-good integers: `"123"`, `"455"`, `"989"`.

We just need to check each substring of length 3, verify if all digits match, and keep track of the largest one.

---

**Approach**

1. Loop through each possible starting index `i` from `0` to `len(num) - 3`.
2. Extract the substring `num[i:i+3]`.
3. Check if all three characters are equal (`num[i] == num[i+1] == num[i+2]`).
4. If yes, compare it with the current best substring and update if it's larger.
5. After the loop, return the best found substring. If none found, return an empty string.

---

**Example Walkthrough**

**Example 1**

num = "6777133339"

i=0: "677" → ❌
i=1: "777" → ✅ best = "777"
i=2: "771" → ❌
i=3: "713" → ❌
i=4: "133" → ❌
i=5: "333" → ✅ compare with "777" → keep "777"
i=6: "333" → ✅ keep "777"
i=7: "339" → ❌

Output: "777"

**Example 2**

num = "2300019"

i=0: "230" → ❌
i=1: "300" → ❌
i=2: "000" → ✅ best = "000"
i=3: "001" → ❌
i=4: "019" → ❌

Output: "000"

**Example 3**

num = "42352338"

No substring of length 3 has all same digits → return ""

---

**Complexity Analysis**

- **Time Complexity**: `O(n)` — We check each substring of length 3 once.
- **Space Complexity**: `O(1)` — We store only the best substring found.

---

**Method 2: Pre-Sorted Direct Match**

**Idea**

Instead of scanning the string character-by-character, we can take advantage of the fact that:
- There are **only 10 possible good integers** of length 3.
- They can be pre-sorted from largest to smallest:
  `"999", "888", "777", ..., "000"`.
- If we check in descending order, the **first one found** will be the largest good integer.

---

**Approach**

1. Create a fixed array of all possible 3-digit repeated numbers, sorted from largest to smallest.
2. Iterate through this array:
   - Use `String.contains()` to check if the given string contains this pattern.
   - If found, return it immediately (since it's the largest possible match).
3. If none match, return an empty string.

---

**Example Walkthrough**

**Example: `num = "6777133339"`**

- `"999"` → ❌
- `"888"` → ❌
- `"777"` → ✅ → Return `"777"` immediately.

---

**Complexity Analysis**

- **Time Complexity**:
  At most 10 checks. Each `contains` is O(n), so `O(10 * n)` → O(n) in total.
- **Space Complexity**:
  O(1) — Only a fixed-size array is used.

---

_Explanation source: [original post](https://leetcode.com/problems/largest-3-same-digit-number-in-string/solutions/7077567/)_

```java
import java.util.*;

public class Solution2264_Largest3SameDigitNumberInString_Approach3 {
    public String largestGoodInteger(String num) {
        String best = "";
        for (int i = 0; i + 2 < num.length(); i++) {
            if (num.charAt(i) == num.charAt(i+1) && num.charAt(i) == num.charAt(i+2)) {
                best = best.compareTo(num.substring(i, i+3)) > 0 ? best : num.substring(i, i+3);
            }
        }
        return best;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2264_Largest3SameDigitNumberInString_Approach1Test.java`](../../../../../../test/java/leetcode/strings/lc_2264_largest_3_same_digit_number_in_string/java/Solution2264_Largest3SameDigitNumberInString_Approach1Test.java)
- [`Solution2264_Largest3SameDigitNumberInString_Approach2Test.java`](../../../../../../test/java/leetcode/strings/lc_2264_largest_3_same_digit_number_in_string/java/Solution2264_Largest3SameDigitNumberInString_Approach2Test.java)
- [`Solution2264_Largest3SameDigitNumberInString_Approach3Test.java`](../../../../../../test/java/leetcode/strings/lc_2264_largest_3_same_digit_number_in_string/java/Solution2264_Largest3SameDigitNumberInString_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
