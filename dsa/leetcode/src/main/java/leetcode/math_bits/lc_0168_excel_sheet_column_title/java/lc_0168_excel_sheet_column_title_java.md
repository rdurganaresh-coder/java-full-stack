<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #168 — Excel Sheet Column Title

### *Bit Manipulation & Math · Math, String*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#168** | 🟢 Easy | Math, String | [`Solution0168_ExcelSheetColumnTitle_Approach1.java`](./Solution0168_ExcelSheetColumnTitle_Approach1.java) · [`Solution0168_ExcelSheetColumnTitle_Approach2.java`](./Solution0168_ExcelSheetColumnTitle_Approach2.java) · [`Solution0168_ExcelSheetColumnTitle_Approach3.java`](./Solution0168_ExcelSheetColumnTitle_Approach3.java) | [Open Problem](https://leetcode.com/problems/excel-sheet-column-title/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given an integer `columnNumber`, return _its corresponding column title as it appears in an Excel sheet_.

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
    
    
    **Input:** columnNumber = 1
    **Output:** "A"
    

**Example 2:**
    
    
    **Input:** columnNumber = 28
    **Output:** "AB"
    

**Example 3:**
    
    
    **Input:** columnNumber = 701
    **Output:** "ZY"
    

**Constraints:**

  * `1 <= columnNumber <= 2^31 - 1`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution0168_ExcelSheetColumnTitle_Approach1.java`](./Solution0168_ExcelSheetColumnTitle_Approach1.java)

```java
import java.util.*;

public class Solution0168_ExcelSheetColumnTitle_Approach1 {
    public String convertToTitle(int columnNumber) {
        StringBuilder ans = new StringBuilder();

        while (columnNumber > 0) {
            columnNumber--;
            // Get the last character and append it at the end of the string.
            ans.append((char) (((columnNumber) % 26) + 'A'));
            columnNumber = (columnNumber) / 26;
        }

        // Reverse it, as we appended characters in reverse order.
        return ans.reverse().toString();
    }
}
```

### 💡 Approach 2: Video Solution — [`Solution0168_ExcelSheetColumnTitle_Approach2.java`](./Solution0168_ExcelSheetColumnTitle_Approach2.java)

#### 📝 Explanation

**Intuition**

Convert to base 26 system.

**Solution Video**

---

**Approach**

This is based on Python. Other might be different a bit.

**Initialization:**
- Initialize an empty string `res` to store the resulting column title.

**Conversion Loop:**
- Enter a loop while `columnNumber` is greater than 0.
    - Decrement `columnNumber` by 1 to account for 1-based indexing in column titles.
    - Calculate the remainder of `columnNumber` divided by 26. This remainder will represent the position of the current letter in the alphabet (0 to 25).
    - Convert the calculated remainder to its corresponding uppercase letter using `chr((columnNumber % 26) + ord("A"))`.
    - Add the calculated letter to the beginning of the `res` string.
    - Update `columnNumber` by performing integer division (floor division) by 26. This shifts to the next position in the column title.

**Return:**
- Return the final `res` string, which represents the column title in Excel sheet notation.

This algorithm processes a given column number and converts it into its corresponding column title using a base-26 numbering system.

**Complexity**

- Time complexity:O(log26 n)
n is a given column number.

- Space complexity: O(log26 n)

---

Thank you for reading my post.

_Explanation source: [original post](https://leetcode.com/problems/excel-sheet-column-title/solutions/6756602/)_

```java
import java.util.*;

public class Solution0168_ExcelSheetColumnTitle_Approach2 {
    public String convertToTitle(int columnNumber) {
        StringBuilder res = new StringBuilder();

        while (columnNumber > 0) {
            columnNumber--;
            res.insert(0, (char) ((columnNumber % 26) + 'A'));
            columnNumber /= 26;
        }
        
        return res.toString();        
    }
}
```

### 💡 Approach 3: NeetCode Optimal Java — [`Solution0168_ExcelSheetColumnTitle_Approach3.java`](./Solution0168_ExcelSheetColumnTitle_Approach3.java)

```java
import java.util.*;

public class Solution0168_ExcelSheetColumnTitle_Approach3 {
    public String convertToTitle(int columnNumber) {
        Map<Integer, Character> map = new HashMap<>();
        char c = 'A';

        for (int i = 1; i <= 26; i++) {
            map.put(i, c);
            c++;
        }

        StringBuilder res = new StringBuilder();

        while (columnNumber > 0) {
            int r = (columnNumber - 1) % 26;
            res.insert(0, map.get(r + 1));
            columnNumber = (columnNumber - 1) / 26;
        }

        return res.toString();
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0168_ExcelSheetColumnTitle_Approach1Test.java`](../../../../../../test/java/leetcode/math_bits/lc_0168_excel_sheet_column_title/java/Solution0168_ExcelSheetColumnTitle_Approach1Test.java)
- [`Solution0168_ExcelSheetColumnTitle_Approach2Test.java`](../../../../../../test/java/leetcode/math_bits/lc_0168_excel_sheet_column_title/java/Solution0168_ExcelSheetColumnTitle_Approach2Test.java)
- [`Solution0168_ExcelSheetColumnTitle_Approach3Test.java`](../../../../../../test/java/leetcode/math_bits/lc_0168_excel_sheet_column_title/java/Solution0168_ExcelSheetColumnTitle_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
