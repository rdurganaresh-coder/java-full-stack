<a id="top"></a>

[← Back to Strings](../../README.md)

<div align="center">

# 🧩 #722 — Remove Comments

### *Strings · Array, String*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#722** | 🟡 Medium | Array, String | [`Solution0722_RemoveComments_Approach1.java`](./Solution0722_RemoveComments_Approach1.java) · [`Solution0722_RemoveComments_Approach2.java`](./Solution0722_RemoveComments_Approach2.java) | [Open Problem](https://leetcode.com/problems/remove-comments/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given a C++ program, remove comments from it. The program source is an array of strings `source` where `source[i]` is the `i^th` line of the source code. This represents the result of splitting the original source code string by the newline character `'\n'`.

In C++, there are two types of comments, line comments, and block comments.

  * The string `"//"` denotes a line comment, which represents that it and the rest of the characters to the right of it in the same line should be ignored.
  * The string `"/*"` denotes a block comment, which represents that all characters until the next (non-overlapping) occurrence of `"*/"` should be ignored. (Here, occurrences happen in reading order: line by line from left to right.) To be clear, the string `"/*/"` does not yet end the block comment, as the ending would be overlapping the beginning.



The first effective comment takes precedence over others.

  * For example, if the string `"//"` occurs in a block comment, it is ignored.
  * Similarly, if the string `"/*"` occurs in a line or block comment, it is also ignored.



If a certain line of code is empty after removing comments, you must not output that line: each string in the answer list will be non-empty.

There will be no control characters, single quote, or double quote characters.

  * For example, `source = "string s = "/* Not a comment. */";"` will not be a test case.



Also, nothing else such as defines or macros will interfere with the comments.

It is guaranteed that every open block comment will eventually be closed, so `"/*"` outside of a line or block comment always starts a new comment.

Finally, implicit newline characters can be deleted by block comments. Please see the examples below for details.

After removing the comments from the source code, return _the source code in the same format_.

**Example 1:**
    
    
    **Input:** source = ["/*Test program */", "int main()", "{ ", "  // variable declaration ", "int a, b, c;", "/* This is a test", "   multiline  ", "   comment for ", "   testing */", "a = b + c;", "}"]
    **Output:** ["int main()","{ ","  ","int a, b, c;","a = b + c;","}"]
    **Explanation:** The line by line code is visualized as below:
    /*Test program */
    int main()
    { 
      // variable declaration 
    int a, b, c;
    /* This is a test
       multiline  
       comment for 
       testing */
    a = b + c;
    }
    The string /* denotes a block comment, including line 1 and lines 6-9. The string // denotes line 4 as comments.
    The line by line output code is visualized as below:
    int main()
    { 
      
    int a, b, c;
    a = b + c;
    }
    

**Example 2:**
    
    
    **Input:** source = ["a/*comment", "line", "more_comment*/b"]
    **Output:** ["ab"]
    **Explanation:** The original source string is "a/*comment\nline\nmore_comment*/b", where we have bolded the newline characters.  After deletion, the implicit newline characters are deleted, leaving the string "ab", which when delimited by newline characters becomes ["ab"].
    

**Constraints:**

  * `1 <= source.length <= 100`
  * `0 <= source[i].length <= 80`
  * `source[i]` consists of printable **ASCII** characters.
  * Every open block comment is eventually closed.
  * There are no single-quote or double-quote in the input.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution0722_RemoveComments_Approach1.java`](./Solution0722_RemoveComments_Approach1.java)

```java
import java.util.*;

public class Solution0722_RemoveComments_Approach1 {
    public List<String> removeComments(String[] source) {
        boolean inBlock = false;
        StringBuilder newline = new StringBuilder();
        List<String> ans = new ArrayList();
        for (String line: source) {
            int i = 0;
            char[] chars = line.toCharArray();
            if (!inBlock) {
                newline = new StringBuilder();
            }
            while (i < line.length()) {
                if (!inBlock && i+1 < line.length() && chars[i] == '/' && chars[i+1] == '*') {
                    inBlock = true;
                    i++;
                } else if (inBlock && i+1 < line.length() && chars[i] == '*' && chars[i+1] == '/') {
                    inBlock = false;
                    i++;
                } else if (!inBlock && i+1 < line.length() && chars[i] == '/' && chars[i+1] == '/') {
                    break;
                } else if (!inBlock) {
                    newline.append(chars[i]);
                }
                i++;
            }
            if (!inBlock && newline.length() > 0) {
                ans.add(new String(newline));
            }
        }
        return ans;
    }
}
```

### 💡 Approach 2: Remove Comments Solution Explanation — [`Solution0722_RemoveComments_Approach2.java`](./Solution0722_RemoveComments_Approach2.java)

#### 📝 Explanation

**Intuition**

The problem involves parsing code while handling two types of comments: line comments (//) and block comments (/* */). The key idea is to simulate how a compiler would scan the code from left to right, keeping track of whether we are currently inside a block comment or not.

Instead of processing each line independently, we first combine all lines into a single string. This simplifies handling block comments that span multiple lines and allows us to treat the input as one continuous stream.

**Approach**

1. Concatenate all lines into a single string with newline characters.
2. Traverse the string character by character while maintaining a boolean flag `blockk`:

   * If not in a block comment:

     * "//" → skip characters until a newline.
     * "/*" → enter block comment mode.
     * Otherwise → append character to result.
   * If in a block comment:

     * "*/" → exit block comment mode.
     * Otherwise → skip characters.
3. Build the cleaned string while ignoring commented parts.
4. Split the final string using newline characters.
5. Remove empty lines and return the result.

**Complexity**

* Time complexity: O(N), where N is the total number of characters across all lines. Each character is processed at most once.
* Space complexity: O(N), for storing the concatenated string and the cleaned result.

_Explanation source: [original post](https://leetcode.com/problems/remove-comments/solutions/7865223/)_

```java
import java.util.*;

public class Solution0722_RemoveComments_Approach2 {
    public List<String> removeComments(String[] source) {
        StringBuilder code = new StringBuilder();
        for (int i = 0; i < source.length; i++) {
            code.append(source[i]);
            if (i < source.length - 1)
                code.append("\n");
        }

        StringBuilder clean = new StringBuilder();
        boolean blockk = false;

        for (int i = 0; i < code.length();) {
            if (!blockk && i + 1 < code.length() && code.charAt(i) == '/' && code.charAt(i + 1) == '/') {
                while (i < code.length() && code.charAt(i) != '\n')
                    i++;
            } else if (!blockk && i + 1 < code.length() && code.charAt(i) == '/' && code.charAt(i + 1) == '*') {
                blockk = true;
                i += 2;
            } else if (blockk && i + 1 < code.length() && code.charAt(i) == '*' && code.charAt(i + 1) == '/') {
                blockk = false;
                i += 2;
            } else {
                if (!blockk)
                    clean.append(code.charAt(i));
                i++;
            }
        }

        List<String> res = new ArrayList<>();
        for (String line : clean.toString().split("\n")) {
            if (!line.isEmpty())
                res.add(line);
        }
        return res;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0722_RemoveComments_Approach1Test.java`](../../../../../../test/java/leetcode/strings/lc_0722_remove_comments/java/Solution0722_RemoveComments_Approach1Test.java)
- [`Solution0722_RemoveComments_Approach2Test.java`](../../../../../../test/java/leetcode/strings/lc_0722_remove_comments/java/Solution0722_RemoveComments_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
