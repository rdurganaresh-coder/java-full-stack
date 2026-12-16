<a id="top"></a>

[← Back to Strings](../../README.md)

<div align="center">

# 🧩 #2496 — Maximum Value of a String in an Array

### *Strings · Array, String*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2496** | 🟢 Easy | Array, String | [`Solution2496_MaximumValueOfAStringInAnArray_Approach1.java`](./Solution2496_MaximumValueOfAStringInAnArray_Approach1.java) · [`Solution2496_MaximumValueOfAStringInAnArray_Approach2.java`](./Solution2496_MaximumValueOfAStringInAnArray_Approach2.java) | [Open Problem](https://leetcode.com/problems/maximum-value-of-a-string-in-an-array/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

The **value** of an alphanumeric string can be defined as:

  * The **numeric** representation of the string in base `10`, if it comprises of digits **only**.
  * The **length** of the string, otherwise.



Given an array `strs` of alphanumeric strings, return _the**maximum value** of any string in _`strs`.

**Example 1:**
    
    
    **Input:** strs = ["alic3","bob","3","4","00000"]
    **Output:** 5
    **Explanation:** 
    - "alic3" consists of both letters and digits, so its value is its length, i.e. 5.
    - "bob" consists only of letters, so its value is also its length, i.e. 3.
    - "3" consists only of digits, so its value is its numeric equivalent, i.e. 3.
    - "4" also consists only of digits, so its value is 4.
    - "00000" consists only of digits, so its value is 0.
    Hence, the maximum value is 5, of "alic3".
    

**Example 2:**
    
    
    **Input:** strs = ["1","01","001","0001"]
    **Output:** 1
    **Explanation:** 
    Each string in the array has value 1. Hence, we return 1.
    

**Constraints:**

  * `1 <= strs.length <= 100`
  * `1 <= strs[i].length <= 9`
  * `strs[i]` consists of only lowercase English letters and digits.

---

## ☕ Java Solutions

### 💡 Approach 1: Beats 92.34%✅| JAVA/C++/Python/JS | Optimized and Easy Solution 🚀 — [`Solution2496_MaximumValueOfAStringInAnArray_Approach1.java`](./Solution2496_MaximumValueOfAStringInAnArray_Approach1.java)

#### 📝 Explanation

**🧠 Intuition**

Each string can represent either:
- a **number** (if it contains only digits), or
- a **word** (if it contains any non-digit character)

So for every string:
- If it is numeric → convert it to an integer and consider its value
- Otherwise → consider its length

The goal is to return the **maximum value** among all strings.

---

**🚀 Approach**

1. Initialize `maxValue = 0`
2. Iterate through each string `s` in the array:
   - Check if `s` is a valid integer using `isInteger()`
   - If true:
     - Convert using `Integer.parseInt(s)`
     - Update `maxValue`
   - Else:
     - Take `s.length()` and update `maxValue`
3. Return `maxValue`

Helper function:
- `isInteger(s)` checks if all characters are digits using `Character.isDigit()`

---

**⏱ Complexity**

- Time complexity:
  $$O(n \cdot m)$$
  where `n` = number of strings and `m` = length of each string

- Space complexity:
  $$O(1)$$
  (no extra space used apart from variables)

_Explanation source: [original post](https://leetcode.com/problems/maximum-value-of-a-string-in-an-array/solutions/8119886/)_

```java
import java.util.*;

public class Solution2496_MaximumValueOfAStringInAnArray_Approach1 {
    public int maximumValue(String[] strs) {
        int n = strs.length, maxValue = 0;

        for(String s : strs){
            if(isInteger(s)){
                maxValue = Math.max(maxValue, Integer.parseInt(s));
            }
            else{
                maxValue = Math.max(maxValue, s.length());
            }
        }
        return maxValue;
    }
    private boolean isInteger(String s) {
        for (char c : s.toCharArray()) {
            if (!Character.isDigit(c)) {
                return false;
            }
        }
        return true;
    }
}
```

### 💡 Approach 2: Clean ✅ | Simple ✨ | Beats 💯% | Easy to Understand 💡 | Efficient ⚡ — [`Solution2496_MaximumValueOfAStringInAnArray_Approach2.java`](./Solution2496_MaximumValueOfAStringInAnArray_Approach2.java)

#### 📝 Explanation

**Intuition**

When I first read this problem, I realized that each string needs to be evaluated differently based on its content. If it's purely alphabetic, we use its length. If it's purely numeric, we convert it to an integer. Otherwise (mixed alphanumeric), we use its length. We need to track the maximum value across all strings.

**Approach**

The solution follows these steps:
1. Initialize a variable `mcount` to 0 to track the maximum value found
2. Iterate through each string in the `strs` list
3. For each string, determine its type:
   - If it contains only letters (checked with `isalpha()`), calculate its value as its length
   - If it contains only digits (checked with `isdigit()`), convert it to an integer for its value
   - If it's mixed (contains both letters and numbers), use its length as the value
4. Update `mcount` to be the maximum of the current `mcount` and the string's value
5. After checking all strings, return the maximum value found

For example, with `strs = ["alic3","bob","3","4","00000"]`:
- "alic3": mixed → length = 5
- "bob": alphabetic → length = 3
- "3": numeric → value = 3
- "4": numeric → value = 4
- "00000": numeric → value = 0
- Maximum: 5

**Complexity**

- Time complexity: $$O(n \cdot m)$$ Where `n` is the number of strings and `m` is the average length of each string. We iterate through all strings, and for each string, `isalpha()` and `isdigit()` check each character, which takes $$O(m)$$ time.

- Space complexity: $$O(1)$$ We only use a single variable to track the maximum value. No additional data structures are needed.

_Explanation source: [original post](https://leetcode.com/problems/maximum-value-of-a-string-in-an-array/solutions/7262239/)_

```java
import java.util.*;

public class Solution2496_MaximumValueOfAStringInAnArray_Approach2 {
    public int maximumValue(String[] strs) {
        int mcount = 0;
        for (String s : strs) {
            if (s.chars().allMatch(Character::isLetter)) {
                mcount = Math.max(mcount, s.length());
            } else if (s.chars().allMatch(Character::isDigit)) {
                mcount = Math.max(mcount, Integer.parseInt(s));
            } else {
                mcount = Math.max(mcount, s.length());
            }
        }
        return mcount;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2496_MaximumValueOfAStringInAnArray_Approach1Test.java`](../../../../../../test/java/leetcode/strings/lc_2496_maximum_value_of_a_string_in_an_array/java/Solution2496_MaximumValueOfAStringInAnArray_Approach1Test.java)
- [`Solution2496_MaximumValueOfAStringInAnArray_Approach2Test.java`](../../../../../../test/java/leetcode/strings/lc_2496_maximum_value_of_a_string_in_an_array/java/Solution2496_MaximumValueOfAStringInAnArray_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
