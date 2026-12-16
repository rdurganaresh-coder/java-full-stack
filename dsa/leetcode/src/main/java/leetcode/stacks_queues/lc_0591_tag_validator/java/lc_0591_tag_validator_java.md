<a id="top"></a>

[← Back to Stacks & Queues](../../README.md)

<div align="center">

# 🧩 #591 — Tag Validator

### *Stacks & Queues · String, Stack*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#591** | 🔴 Hard | String, Stack | [`Solution0591_TagValidator_Approach1.java`](./Solution0591_TagValidator_Approach1.java) · [`Solution0591_TagValidator_Approach2.java`](./Solution0591_TagValidator_Approach2.java) · [`Solution0591_TagValidator_Approach3.java`](./Solution0591_TagValidator_Approach3.java) | [Open Problem](https://leetcode.com/problems/tag-validator/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given a string representing a code snippet, implement a tag validator to parse the code and return whether it is valid.

A code snippet is valid if all the following rules hold:

  1. The code must be wrapped in a **valid closed tag**. Otherwise, the code is invalid.
  2. A **closed tag** (not necessarily valid) has exactly the following format : `<TAG_NAME>TAG_CONTENT</TAG_NAME>`. Among them, `<TAG_NAME>` is the start tag, and `</TAG_NAME>` is the end tag. The TAG_NAME in start and end tags should be the same. A closed tag is **valid** if and only if the TAG_NAME and TAG_CONTENT are valid.
  3. A **valid** `TAG_NAME` only contain **upper-case letters** , and has length in range [1,9]. Otherwise, the `TAG_NAME` is **invalid**.
  4. A **valid** `TAG_CONTENT` may contain other **valid closed tags** , **cdata** and any characters (see note1) **EXCEPT** unmatched `<`, unmatched start and end tag, and unmatched or closed tags with invalid TAG_NAME. Otherwise, the `TAG_CONTENT` is **invalid**.
  5. A start tag is unmatched if no end tag exists with the same TAG_NAME, and vice versa. However, you also need to consider the issue of unbalanced when tags are nested.
  6. A `<` is unmatched if you cannot find a subsequent `>`. And when you find a `<` or `</`, all the subsequent characters until the next `>` should be parsed as TAG_NAME (not necessarily valid).
  7. The cdata has the following format : `<![CDATA[CDATA_CONTENT]]>`. The range of `CDATA_CONTENT` is defined as the characters between `<![CDATA[` and the **first subsequent** `]]>`.
  8. `CDATA_CONTENT` may contain **any characters**. The function of cdata is to forbid the validator to parse `CDATA_CONTENT`, so even if it has some characters that can be parsed as tag (no matter valid or invalid), you should treat it as **regular characters**.



**Example 1:**
    
    
    **Input:** code = "<DIV>This is the first line <![CDATA[<div>]]></DIV>"
    **Output:** true
    **Explanation:** 
    The code is wrapped in a closed tag : <DIV> and </DIV>. 
    The TAG_NAME is valid, the TAG_CONTENT consists of some characters and cdata. 
    Although CDATA_CONTENT has an unmatched start tag with invalid TAG_NAME, it should be considered as plain text, not parsed as a tag.
    So TAG_CONTENT is valid, and then the code is valid. Thus return true.
    

**Example 2:**
    
    
    **Input:** code = "<DIV>>>  ![cdata[]] <![CDATA[<div>]>]]>]]>>]</DIV>"
    **Output:** true
    **Explanation:**
    We first separate the code into : start_tag|tag_content|end_tag.
    start_tag -> **" <DIV>"**
    end_tag -> **" </DIV>"**
    tag_content could also be separated into : text1|cdata|text2.
    text1 -> **" >>  ![cdata[]] "**
    cdata -> **" <![CDATA[<div>]>]]>"**, where the CDATA_CONTENT is **" <div>]>"**
    text2 -> **"]] >>]"**
    The reason why start_tag is NOT **" <DIV>>>"** is because of the rule 6.
    The reason why cdata is NOT **" <![CDATA[<div>]>]]>]]>"** is because of the rule 7.
    

**Example 3:**
    
    
    **Input:** code = "<A>  <B> </A>   </B>"
    **Output:** false
    **Explanation:** Unbalanced. If "<A>" is closed, then "<B>" must be unmatched, and vice versa.
    

**Constraints:**

  * `1 <= code.length <= 500`
  * `code` consists of English letters, digits, `'<'`, `'>'`, `'/'`, `'!'`, `'['`, `']'`, `'.'`, and `' '`.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution0591_TagValidator_Approach1.java`](./Solution0591_TagValidator_Approach1.java)

```java
import java.util.*;

public class Solution0591_TagValidator_Approach1 {
    Stack < String > stack = new Stack < > ();
    boolean contains_tag = false;
    public boolean isValidTagName(String s, boolean ending) {
        if (s.length() < 1 || s.length() > 9)
            return false;
        for (int i = 0; i < s.length(); i++) {
            if (!Character.isUpperCase(s.charAt(i)))
                return false;
        }
        if (ending) {
            if (!stack.isEmpty() && stack.peek().equals(s))
                stack.pop();
            else
                return false;
        } else {
            contains_tag = true;
            stack.push(s);
        }
        return true;
    }
    public boolean isValidCdata(String s) {
        return s.indexOf("[CDATA[") == 0;
    }
    public boolean isValid(String code) {
        if (code.charAt(0) != '<' || code.charAt(code.length() - 1) != '>')
            return false;
        for (int i = 0; i < code.length(); i++) {
            boolean ending = false;
            int closeindex;
            if(stack.isEmpty() && contains_tag)
                return false;
            if (code.charAt(i) == '<') {
                if (!stack.isEmpty() && code.charAt(i + 1) == '!') {
                    closeindex = code.indexOf("]]>", i + 1);
                    if (closeindex < 0 || !isValidCdata(code.substring(i + 2, closeindex)))
                        return false;
                } else {
                    if (code.charAt(i + 1) == '/') {
                        i++;
                        ending = true;
                    }
                    closeindex = code.indexOf('>', i + 1);
                    if (closeindex < 0 || !isValidTagName(code.substring(i + 1, closeindex), ending))
                        return false;
                }
                i = closeindex;
            }
        }
        return stack.isEmpty() && contains_tag;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution0591_TagValidator_Approach2.java`](./Solution0591_TagValidator_Approach2.java)

```java
import java.util.*;

import java.util.regex.*;
public class Solution0591_TagValidator_Approach2 {
    Stack < String > stack = new Stack < > ();
    boolean contains_tag = false;
    public boolean isValidTagName(String s, boolean ending) {
        if (ending) {
            if (!stack.isEmpty() && stack.peek().equals(s))
                stack.pop();
            else
                return false;
        } else {
            contains_tag = true;
            stack.push(s);
        }
        return true;
    }
    public boolean isValid(String code) {
        String regex = "<[A-Z]{0,9}>([^<]*(<((\\/?[A-Z]{1,9}>)|(!\\[CDATA\\[(.*?)]]>)))?)*";
        if (!Pattern.matches(regex, code))
            return false;
        for (int i = 0; i < code.length(); i++) {
            boolean ending = false;
            if (stack.isEmpty() && contains_tag)
                return false;
            if (code.charAt(i) == '<') {
                if (code.charAt(i + 1) == '!') {
                    i = code.indexOf("]]>", i + 1);
                    continue;
                }
                if (code.charAt(i + 1) == '/') {
                    i++;
                    ending = true;
                }
                int closeindex = code.indexOf('>', i + 1);
                if (closeindex < 0 || !isValidTagName(code.substring(i + 1, closeindex), ending))
                    return false;
                i = closeindex;
            }
        }
        return stack.isEmpty();
    }
}
```

### 💡 Approach 3: Java solution beats 86% with stack o(n) — [`Solution0591_TagValidator_Approach3.java`](./Solution0591_TagValidator_Approach3.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
Stack

**Approach**

<!-- Describe your approach to solving the problem. -->
Use stack to store start' tag name, and stack.pop() to compare with end' tag name.
Check substring with priority
(1) check if CData is valid, and then pass through if yes
(2) check if </ valid, and compare the tag name with stack.pop(), then pass through
(3) check tag name after "<", tag name length and characters should be valid, and push into stack; continue check.
(4) otherwise, continue; treat this char as content

**Complexity**

- Time complexity: o(n)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: o(n)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/tag-validator/solutions/7614920/)_

```java
import java.util.*;

public class Solution0591_TagValidator_Approach3 {
    public boolean isValid(String code) {
        Stack<String> stack = new Stack<>();
        int n = code.length();
        int i = 0;
        
        while(i < n)
        {
            // i == 0, stack is empty; but after that, stack should be non-empty
            if(i > 0 && stack.isEmpty()) return false;
            // P0: process CData content
            if(code.startsWith("<![CDATA[", i))
            {
                int j = code.indexOf("]]>", i);
                if(j < 0) return false;
                i = j + 3;
            }
            else if(code.startsWith("</", i))
            {
                int j = code.indexOf(">", i);
                if(j < 0) return false;
                String tag = code.substring(i+2, j); // tag name between "</" and ">"
                if(stack.isEmpty() || !stack.pop().equals(tag))
                {
                    return false;
                }
                i = j + 1;
            }
            else if(code.startsWith("<", i))
            {
                int j = code.indexOf(">", i);
                if(j < 0) return false;
                String tag = code.substring(i+1, j); // tag name between "<" and ">"
                if(tag.length() < 1 || tag.length() > 9) return false;
                for(char c: tag.toCharArray())
                {
                    if(c < 'A' || c > 'Z') return false;
                }
                stack.push(tag);
                i = j + 1;
            }
            else
            {
                i++;
            }
        }

        return stack.isEmpty();
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0591_TagValidator_Approach1Test.java`](../../../../../../test/java/leetcode/stacks_queues/lc_0591_tag_validator/java/Solution0591_TagValidator_Approach1Test.java)
- [`Solution0591_TagValidator_Approach2Test.java`](../../../../../../test/java/leetcode/stacks_queues/lc_0591_tag_validator/java/Solution0591_TagValidator_Approach2Test.java)
- [`Solution0591_TagValidator_Approach3Test.java`](../../../../../../test/java/leetcode/stacks_queues/lc_0591_tag_validator/java/Solution0591_TagValidator_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
