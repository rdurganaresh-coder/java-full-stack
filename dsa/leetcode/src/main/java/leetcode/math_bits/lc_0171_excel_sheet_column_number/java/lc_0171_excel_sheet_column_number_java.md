<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #171 — Excel Sheet Column Number

### *Bit Manipulation & Math · Math, String*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#171** | 🟢 Easy | Math, String | [`Solution0171_ExcelSheetColumnNumber_Approach1.java`](./Solution0171_ExcelSheetColumnNumber_Approach1.java) · [`Solution0171_ExcelSheetColumnNumber_Approach2.java`](./Solution0171_ExcelSheetColumnNumber_Approach2.java) | [Open Problem](https://leetcode.com/problems/excel-sheet-column-number/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given a string `columnTitle` that represents the column title as appears in an Excel sheet, return _its corresponding column number_.

For example:
    
    
    A -> 1
    B -> 2
    C -> 3
    ...
    Z -> 26
    AA -> 27
    AB -> 28 
    ...
    

**Example 1:**
    
    
    **Input:** columnTitle = "A"
    **Output:** 1
    

**Example 2:**
    
    
    **Input:** columnTitle = "AB"
    **Output:** 28
    

**Example 3:**
    
    
    **Input:** columnTitle = "ZY"
    **Output:** 701
    

**Constraints:**

  * `1 <= columnTitle.length <= 7`
  * `columnTitle` consists only of uppercase English letters.
  * `columnTitle` is in the range `["A", "FXSHRXW"]`.

---

## ☕ Java Solutions

### 💡 Approach 1: Excel Base-26 Magic Explained (Very Easy) ⚡ — [`Solution0171_ExcelSheetColumnNumber_Approach1.java`](./Solution0171_ExcelSheetColumnNumber_Approach1.java)

#### 📝 Explanation

**Intuition**

This is a **positional number system** problem, exactly like decimal and binary. In decimal, `321` means `3*10^2 + 2*10^1 + 1*10^0`. In binary, `1010` means `1*2^3 + 0*2^2 + 1*2^1 + 0*2^0`. Excel columns follow the same idea but with base 26 and letters: `A=1, B=2, ..., Z=26`.

For example, `CBA` becomes `3, 2, 1`, so value is:
`3*26^2 + 2*26^1 + 1*26^0`.

The left-to-right update `ans = ans*26 + value` is just a compact way to build that positional value step by step.

**Approach**

1. Initialize `ans = 0`.
2. Traverse each character from left to right.
3. Convert character to number:
- `A -> 1`, `B -> 2`, ..., `Z -> 26`.
4. Update running answer:
- `ans = ans * 26 + currentValue`.
5. Return `ans`.

Why multiply first?
- Multiplying by 26 shifts previous digits one position left (exactly like multiplying by 10 in decimal parsing).
- Then we add current digit value at the new least-significant place.

Quick mini walkthrough for `AB`:
- Start `ans=0`
- `A(1)`: `ans = 0*26 + 1 = 1`
- `B(2)`: `ans = 1*26 + 2 = 28`
So `AB = 28`.

**Complexity**

- **Time complexity**: `O(n)` — we scan each character once.
- **Space complexity**: `O(1)` — only a few variables are used.

- Important detail: this is not a standard 0-based alphabet system (`A=0`), it is **1-based** (`A=1`).
- That is why `A` becomes `1` (not `0`) and `Z` becomes `26`.
- The exact same parsing pattern appears in many base-conversion style problems.

_Explanation source: [original post](https://leetcode.com/problems/excel-sheet-column-number/solutions/7698712/)_

```java
import java.util.*;

public class Solution0171_ExcelSheetColumnNumber_Approach1 {
    public int titleToNumber(String columnTitle) {
        long ans = 0;

        // Same idea as decimal parsing, but base is 26.
        for (int i = 0; i < columnTitle.length(); i++) {
            char ch = columnTitle.charAt(i);
            ans = ans * 26 + (ch - 'A' + 1);
        }

        return (int) ans;
    }
}
```

### 💡 Approach 2: CPP / JAVA / PYTHON ||🫅Math ||👍100% beats ||😊easy to understand — [`Solution0171_ExcelSheetColumnNumber_Approach2.java`](./Solution0171_ExcelSheetColumnNumber_Approach2.java)

#### 📝 Explanation

**Intuition ⬆️**

The Excel column title system is similar to a base-26 number system, where 'A' represents 1, 'B' is 2, ..., and 'Z' is 26. Just like converting a base-10 number, we process characters from right to left (least significant to most significant), multiplying each character’s mapped value by a power of 26.

---
**Approach ⬆️**

- Start with an initial value of 0.
- Iterate over each character from the end to the beginning of the string.
- Convert each character to its numeric value (`'A'` → 1, `'B'` → 2, ..., `'Z'` → 26).
- Multiply that value by \(26^{position}\), where position starts at 0 for the rightmost character.
- Accumulate the results to get the final integer.

---
**Complexity ⬆️**

- **Time complexity**: $$O(n)$$ where $$n$$ is the length of the column title.
- **Space complexity**: $$O(1)$$

---
**Code ⬆️**

_Explanation source: [original post](https://leetcode.com/problems/excel-sheet-column-number/solutions/6844651/)_

```java
import java.util.*;

public class Solution0171_ExcelSheetColumnNumber_Approach2 {
    public int titleToNumber(String columnTitle) {
        int result = 0;
        for (int i = 0; i < columnTitle.length(); i++) {
            result = result * 26 + (columnTitle.charAt(i) - 'A' + 1);
        }
        return result;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0171_ExcelSheetColumnNumber_Approach1Test.java`](../../../../../../test/java/leetcode/math_bits/lc_0171_excel_sheet_column_number/java/Solution0171_ExcelSheetColumnNumber_Approach1Test.java)
- [`Solution0171_ExcelSheetColumnNumber_Approach2Test.java`](../../../../../../test/java/leetcode/math_bits/lc_0171_excel_sheet_column_number/java/Solution0171_ExcelSheetColumnNumber_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
