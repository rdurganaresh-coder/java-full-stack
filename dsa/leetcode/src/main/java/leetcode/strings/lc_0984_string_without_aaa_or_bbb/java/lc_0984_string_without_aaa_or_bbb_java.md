<a id="top"></a>

[← Back to Strings](../../README.md)

<div align="center">

# 🧩 #984 — String Without AAA or BBB

### *Strings · String, Greedy*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#984** | 🟡 Medium | String, Greedy | [`Solution0984_StringWithoutAaaOrBbb_Approach1.java`](./Solution0984_StringWithoutAaaOrBbb_Approach1.java) · [`Solution0984_StringWithoutAaaOrBbb_Approach2.java`](./Solution0984_StringWithoutAaaOrBbb_Approach2.java) · [`Solution0984_StringWithoutAaaOrBbb_Approach3.java`](./Solution0984_StringWithoutAaaOrBbb_Approach3.java) | [Open Problem](https://leetcode.com/problems/string-without-aaa-or-bbb/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given two integers `a` and `b`, return **any** string `s` such that:

  * `s` has length `a + b` and contains exactly `a` `'a'` letters, and exactly `b` `'b'` letters,
  * The substring `'aaa'` does not occur in `s`, and
  * The substring `'bbb'` does not occur in `s`.



**Example 1:**
    
    
    **Input:** a = 1, b = 2
    **Output:** "abb"
    **Explanation:** "abb", "bab" and "bba" are all correct answers.
    

**Example 2:**
    
    
    **Input:** a = 4, b = 1
    **Output:** "aabaa"
    

**Constraints:**

  * `0 <= a, b <= 100`
  * It is guaranteed such an `s` exists for the given `a` and `b`.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution0984_StringWithoutAaaOrBbb_Approach1.java`](./Solution0984_StringWithoutAaaOrBbb_Approach1.java)

```java
import java.util.*;

public class Solution0984_StringWithoutAaaOrBbb_Approach1 {
    public String strWithout3a3b(int A, int B) {
        StringBuilder ans = new StringBuilder();

        while (A > 0 || B > 0) {
            boolean writeA = false;
            int L = ans.length();
            if (L >= 2 && ans.charAt(L-1) == ans.charAt(L-2)) {
                if (ans.charAt(L-1) == 'b')
                    writeA = true;
            } else {
                if (A >= B)
                    writeA = true;
            }

            if (writeA) {
                A--;
                ans.append('a');
            } else {
                B--;
                ans.append('b');
            }
        }

        return ans.toString();
    }
}
```

### 💡 Approach 2: Java using simple if-else conditions || Beats 100% ✅ — [`Solution0984_StringWithoutAaaOrBbb_Approach2.java`](./Solution0984_StringWithoutAaaOrBbb_Approach2.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
We need to construct a string with exactly a letters 'a' and b letters 'b', without having "aaa" or "bbb" as substrings. So, we should always prefer adding the character that is in majority, but carefully avoid adding it three times in a row.
**Approach**

<!-- Describe your approach to solving the problem. -->
We use a greedy strategy:

- If one character is more frequent, we add two of it (if possible), followed by one of the other.

- If both are equal, we alternate between them.

We repeat this process until both a and b are zero. A StringBuilder helps efficiently build the result string.
**Complexity**

- Time complexity: O(a+b)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O(a+b)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/string-without-aaa-or-bbb/solutions/6886276/)_

```java
import java.util.*;

public class Solution0984_StringWithoutAaaOrBbb_Approach2 {
    public String strWithout3a3b(int a, int b) {
        StringBuilder sb = new StringBuilder();
        while(a>0 || b>0){
            if(a>b){
                if(a>1){
                    sb.append("aa");
                    a-=2;
                }
                else{
                    sb.append("a");
                    a--;
                }
                if(b>0){
                    sb.append("b");
                    b--;
                }
            }
            else if(b>a){
                if(b>1){
                    sb.append("bb");
                    b-=2;
                }
                else{
                    sb.append("b");
                    b--;
                }
                if(a>0){
                    sb.append("a");
                    a--;
                }
            }
            else{
                sb.append("ab");
                a--;
                b--;
            }
        }
        return sb.toString();
    }
}
```

### 💡 Approach 3: Java Solution — [`Solution0984_StringWithoutAaaOrBbb_Approach3.java`](./Solution0984_StringWithoutAaaOrBbb_Approach3.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/string-without-aaa-or-bbb/solutions/8532000/)_

```java
import java.util.*;

public class Solution0984_StringWithoutAaaOrBbb_Approach3 {
    public String strWithout3a3b(int a, int b) {
        StringBuilder sb = new StringBuilder();
        
        while (a > 0 || b > 0) {
            if ((sb.length() >= 2 && sb.charAt(sb.length() - 1) == 'a' && sb.charAt(sb.length() - 2) == 'a')) {
                // Cannot add more 'a', must add 'b'
                sb.append('b');
                b--;
            } else if ((sb.length() >= 2 && sb.charAt(sb.length() - 1) == 'b' && sb.charAt(sb.length() - 2) == 'b')) {
                // Cannot add more 'b', must add 'a'
                sb.append('a');
                a--;
            } else if (a > b) {
                // Prefer to add the character with more remaining count
                sb.append('a');
                a--;
            } else {
                sb.append('b');
                b--;
            }
        }
        
        return sb.toString();
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0984_StringWithoutAaaOrBbb_Approach1Test.java`](../../../../../../test/java/leetcode/strings/lc_0984_string_without_aaa_or_bbb/java/Solution0984_StringWithoutAaaOrBbb_Approach1Test.java)
- [`Solution0984_StringWithoutAaaOrBbb_Approach2Test.java`](../../../../../../test/java/leetcode/strings/lc_0984_string_without_aaa_or_bbb/java/Solution0984_StringWithoutAaaOrBbb_Approach2Test.java)
- [`Solution0984_StringWithoutAaaOrBbb_Approach3Test.java`](../../../../../../test/java/leetcode/strings/lc_0984_string_without_aaa_or_bbb/java/Solution0984_StringWithoutAaaOrBbb_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
