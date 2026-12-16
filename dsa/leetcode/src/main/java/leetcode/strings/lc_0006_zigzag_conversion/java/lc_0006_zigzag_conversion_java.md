<a id="top"></a>

[← Back to Strings](../../README.md)

<div align="center">

# 🧩 #6 — Zigzag Conversion

### *Strings · String*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#6** | 🟡 Medium | String | [`Solution0006_ZigzagConversion_Approach1.java`](./Solution0006_ZigzagConversion_Approach1.java) · [`Solution0006_ZigzagConversion_Approach2.java`](./Solution0006_ZigzagConversion_Approach2.java) · [`Solution0006_ZigzagConversion_Approach3.java`](./Solution0006_ZigzagConversion_Approach3.java) | [Open Problem](https://leetcode.com/problems/zigzag-conversion/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

The string `"PAYPALISHIRING"` is written in a zigzag pattern on a given number of rows like this: (you may want to display this pattern in a fixed font for better legibility)
    
    
    P   A   H   N
    A P L S I I G
    Y   I   R
    

And then read line by line: `"PAHNAPLSIIGYIR"`

Write the code that will take a string and make this conversion given a number of rows:
    
    
    string convert(string s, int numRows);
    

**Example 1:**
    
    
    **Input:** s = "PAYPALISHIRING", numRows = 3
    **Output:** "PAHNAPLSIIGYIR"
    

**Example 2:**
    
    
    **Input:** s = "PAYPALISHIRING", numRows = 4
    **Output:** "PINALSIGYAHRPI"
    **Explanation:**
    P     I    N
    A   L S  I G
    Y A   H R
    P     I
    

**Example 3:**
    
    
    **Input:** s = "A", numRows = 1
    **Output:** "A"
    

**Constraints:**

  * `1 <= s.length <= 1000`
  * `s` consists of English letters (lower-case and upper-case), `','` and `'.'`.
  * `1 <= numRows <= 1000`

---

## ☕ Java Solutions

### 💡 Approach 1: 【Video】Two points to solve the question — [`Solution0006_ZigzagConversion_Approach1.java`](./Solution0006_ZigzagConversion_Approach1.java)

#### 📝 Explanation

**Intuition**

We can move up and down with `1` and `-1`

---

**Solution Video Link**

**[⭐️ Zigzag Conversion video is avaliable from here](https://youtu.be/fxhPxvBAvD0)**

**You can understand my solution with visualization and I have more +450 videos for technical interviews.**

Thank you for your support!

---

**Approach**

Let's think about this example.

In this case, we put the characters of `s` like this.

**What we should do?**

---

⭐️ Points
- Put characters on zigzag path
- Create strings horizontally
---

**Put characters on zigzag path**

Seems like tough because we move diagonally but it's very simple.

In this case

All we have to do is that we just move up and down. **More precisely, if we reach `numsRows - 1`, we move up next time and if we reach the first row, we move down next time.**

We will creat direction variable to handle moving direction. When we move down, the variable has `1`. On the other hand, when we move up, the variable has `-1`.

**Create strings horizontally**

Now we have an array like this.

All we have to do is just to concatenate all characters in the same row. But there is a point here.

---

⭐️ Points

Use 2d array instead of 1d array

---

Why?

That's because if we use 1d array(of course we can solve the question), we have to concatenate all characters in the same row when we add a new character which is $$O(n)$$. We will repeat the process length of `s` times, so that is $$O(n^2)$$. `n` is the length of the string s.

To avoid $$O(n^2)$$, we use 2d array so that we just append a new character to the last position of a target row which is $$O(1)$$.

**This enables us to keep $$O(n)$$ time instead of $$O(^2)$$.**

I put Python code of $$O(n^2)$$ below.

Easy!😄
Let's see solution codes and step by step algorithm!

---

**Complexity**

- Time complexity: $$O(n)$$
 `n` is the length of the string s

- Space complexity: $$O(n)$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

**Step by Step Algorithm**

1. **Check Special Cases**:
    - If numRows is 1 or greater than or equal to the length of the input string `s`, it means that the ZigZag pattern will be the same as the input string. In such cases, just return the input string `s` as it is.

2. **Initialization**:
    - Initialize `idx` to keep track of the current row index, starting from 0, and `d` as the direction of traversal (1 for downward, -1 for upward).
    - Create a list of numRows empty lists to represent the rows of the ZigZag pattern.

3. **Traverse through the String**:
    - Iterate through each character `char` in the input string `s`.
    - Append the current character to the row indicated by the `idx`.
    - Update the direction `d` based on the current position (`idx`).
    - Update the current row index `idx` according to the direction `d`.

4. **Join Rows**:
    - Iterate through each row in `rows`.
    - Join the characters in each row to form strings.
    - Update each row in `rows` with the joined string.

5. **Join Rows into Result String**:
    - Join all the rows together to form the final ZigZag pattern.

---

**Bonus**

This is $$O(n^2)$$.

---

**Next Question**

**[⭐️ Reverse Integer video is avaliable from here](https://youtu.be/Y_NCKgC3BiM)**

_Explanation source: [original post](https://leetcode.com/problems/zigzag-conversion/solutions/6146922/)_

```java
import java.util.*;

public class Solution0006_ZigzagConversion_Approach1 {
    public String convert(String s, int numRows) {
       if (numRows == 1 || numRows >= s.length()) {
            return s;
        }

        int idx = 0, d = 1;
        List<Character>[] rows = new ArrayList[numRows];
        for (int i = 0; i < numRows; i++) {
            rows[i] = new ArrayList<>();
        }

        for (char c : s.toCharArray()) {
            rows[idx].add(c);
            if (idx == 0) {
                d = 1;
            } else if (idx == numRows - 1) {
                d = -1;
            }
            idx += d;
        }

        StringBuilder result = new StringBuilder();
        for (List<Character> row : rows) {
            for (char c : row) {
                result.append(c);
            }
        }

        return result.toString();        
    }
}
```

### 💡 Approach 2: ✅Beats 100% ✅ EASIER THAN YOU THINK😎 — [`Solution0006_ZigzagConversion_Approach2.java`](./Solution0006_ZigzagConversion_Approach2.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
*Imagine writing characters row by row in a zigzag pattern:*
1. *Start at the top row, move down until the last row.*
2. *Then, move diagonally back up until the top row again.*
3. *Repeat until all characters are placed.*

*Finally, read the rows one by one to form the final result.*

**Approach**

<!-- Describe your approach to solving the problem. -->
1. *If there's only 1 row, return the string as-is (no zigzag).*
2. *Use an array (or list) of rows to simulate the zigzag pattern.*
3. *Loop through the string:*
    - *Append each character to the current row.*
    - *Change direction (down or up) when hitting the top or bottom row.*
4. *Combine all rows to get the final string*

---

**Complexity**

- *Time complexity*:
$$O(n)$$

- *Space complexity*:
$$O(n)$$

---

**example**

*Input: `"PAYPALISHIRING"`, `numRows = 3`
Pattern:*

---

---

_Explanation source: [original post](https://leetcode.com/problems/zigzag-conversion/solutions/6324425/)_

```java
import java.util.*;

public class Solution0006_ZigzagConversion_Approach2 {
    public String convert(String s, int numRows) {
        if (numRows == 1) return s;
        StringBuilder a = new StringBuilder();
        for (int i = 0; i < numRows; i++) {
            for (int j = i; j < s.length(); j += (2 * (numRows - 1))) {
                a.append(s.charAt(j));
                if (i > 0 && i < numRows - 1 && j + (2 * (numRows - 1)) - (2 * i) < s.length()) {
                    a.append(s.charAt(j + (2 * (numRows - 1)) - (2 * i)));
                }
            }
        }
        return a.toString();
    }
}
```

### 💡 Approach 3: NeetCode Optimal Java — [`Solution0006_ZigzagConversion_Approach3.java`](./Solution0006_ZigzagConversion_Approach3.java)

```java
import java.util.*;

public class Solution0006_ZigzagConversion_Approach3 {
    public String convert(String s, int numRows) {
        if (numRows == 1)
            return s;

        StringBuilder res = new StringBuilder();
        int increment = 2 * (numRows - 1);

        for (int r = 0; r < numRows; r++) {
            for (int i = r; i < s.length(); i += increment) {
                res.append(s.charAt(i));
                if (r > 0 && r < numRows - 1 && i + increment - 2 * r < s.length()) {
                    res.append(s.charAt(i + increment - 2 * r));
                }
            }
        }
        return res.toString();
    }
}
--------------------------------------------------------------------------------------------------------------------------
//We check whether we are at the diagonal or not using a boolean and increment the pointer accordingly.

class Solution {

    public String convert(String s, int row) {
        if (row == 1) return s;
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < row; i++) {
            int j = i;
            if (i == 0 || i == row - 1) {
                while (j < s.length()) {
                    sb.append(s.charAt(j));
                    j += 2 * (row - 1);
                }
            } else {
                boolean diagonal = false;
                while (j < s.length()) {
                    if (!diagonal) {
                        sb.append(s.charAt(j));
                        j += 2 * (row - i - 1);
                        diagonal = true;
                    } else {
                        sb.append(s.charAt(j));
                        j += 2 * i;
                        diagonal = false;
                    }
                }
            }
        }
        return sb.toString();
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0006_ZigzagConversion_Approach1Test.java`](../../../../../../test/java/leetcode/strings/lc_0006_zigzag_conversion/java/Solution0006_ZigzagConversion_Approach1Test.java)
- [`Solution0006_ZigzagConversion_Approach2Test.java`](../../../../../../test/java/leetcode/strings/lc_0006_zigzag_conversion/java/Solution0006_ZigzagConversion_Approach2Test.java)
- [`Solution0006_ZigzagConversion_Approach3Test.java`](../../../../../../test/java/leetcode/strings/lc_0006_zigzag_conversion/java/Solution0006_ZigzagConversion_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
