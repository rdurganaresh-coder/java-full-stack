<a id="top"></a>

[← Back to Stacks & Queues](../../README.md)

<div align="center">

# 🧩 #1003 — Check If Word Is Valid After Substitutions

### *Stacks & Queues · String, Stack*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1003** | 🟡 Medium | String, Stack | [`Solution1003_CheckIfWordIsValidAfterSubstitutions_Approach1.java`](./Solution1003_CheckIfWordIsValidAfterSubstitutions_Approach1.java) · [`Solution1003_CheckIfWordIsValidAfterSubstitutions_Approach2.java`](./Solution1003_CheckIfWordIsValidAfterSubstitutions_Approach2.java) · [`Solution1003_CheckIfWordIsValidAfterSubstitutions_Approach3.java`](./Solution1003_CheckIfWordIsValidAfterSubstitutions_Approach3.java) | [Open Problem](https://leetcode.com/problems/check-if-word-is-valid-after-substitutions/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given a string `s`, determine if it is **valid**.

A string `s` is **valid** if, starting with an empty string `t = ""`, you can **transform**`t`**into**`s` after performing the following operation **any number of times** :

  * Insert string `"abc"` into any position in `t`. More formally, `t` becomes `t_left + "abc" + t_right`, where `t == t_left + t_right`. Note that `t_left` and `t_right` may be **empty**.



Return `true` _if_`s` _is a**valid** string, otherwise, return_ `false`.

**Example 1:**
    
    
    **Input:** s = "aabcbc"
    **Output:** true
    **Explanation:**
    "" -> "_abc_ " -> "a _abc_ bc"
    Thus, "aabcbc" is valid.

**Example 2:**
    
    
    **Input:** s = "abcabcababcc"
    **Output:** true
    **Explanation:**
    "" -> "_abc_ " -> "abc _abc_ " -> "abcabc _abc_ " -> "abcabcab _abc_ c"
    Thus, "abcabcababcc" is valid.
    

**Example 3:**
    
    
    **Input:** s = "abccba"
    **Output:** false
    **Explanation:** It is impossible to get "abccba" using the operation.
    

**Constraints:**

  * `1 <= s.length <= 2 * 10^4`
  * `s` consists of letters `'a'`, `'b'`, and `'c'`

---

## ☕ Java Solutions

### 💡 Approach 1: Easy & Simple JAVA Solution — [`Solution1003_CheckIfWordIsValidAfterSubstitutions_Approach1.java`](./Solution1003_CheckIfWordIsValidAfterSubstitutions_Approach1.java)

#### 📝 Explanation

**Complexity**

- Time complexity:$$O(n)$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:$$O(n)$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/check-if-word-is-valid-after-substitutions/solutions/7509424/)_

```java
import java.util.*;

public class Solution1003_CheckIfWordIsValidAfterSubstitutions_Approach1 {
    public boolean isValid(String s) {
        Stack<Character>st = new Stack<>();

        for(char ch : s.toCharArray()){
            st.push(ch);
            if(st.size()>=3){
                if(st.peek()=='c' && st.get(st.size()-2)=='b' && st.get(st.size()-3)=='a'){
                    st.pop();
                    st.pop();
                    st.pop();
                }
            }
        }
        return st.isEmpty();
    }
}
```

### 💡 Approach 2: Stack Solution — [`Solution1003_CheckIfWordIsValidAfterSubstitutions_Approach2.java`](./Solution1003_CheckIfWordIsValidAfterSubstitutions_Approach2.java)

#### 📝 Explanation

**Approach**

1. Use a **stack** to process characters one by one.
2. For each character in the string:

   * Push it onto the stack.
   * If the stack has at least 3 characters, check the last three:

     * If they form `"abc"`, remove them from the stack.
     * Otherwise, leave them as they are.
3. After processing all characters:

   * If the stack is empty → the string is valid.
   * If not → the string is invalid.

**📌 Example**

Input:

Step-by-step:

* Start: stack = \[]
* Read `'a'` → \[a]
* Read `'b'` → \[a, b]
* Read `'c'` → \[a, b, c] → last three = `"abc"` → remove → \[]
* Read `'a'` → \[a]
* Read `'b'` → \[a, b]
* Read `'c'` → \[a, b, c] → last three = `"abc"` → remove → \[]

Final stack = \[ ] → ✅ string is valid → return `true`.

_Explanation source: [original post](https://leetcode.com/problems/check-if-word-is-valid-after-substitutions/solutions/7182448/)_

```java
import java.util.*;

public class Solution1003_CheckIfWordIsValidAfterSubstitutions_Approach2 {
    public boolean isValid(String s) {
        Stack<Character> stack=new Stack<>();
        
        for (char c:s.toCharArray()){
            stack.push(c);
            if(stack.size()>=3) {
                char c3=stack.pop();
                char c2=stack.pop();
                char c1=stack.pop();  
                if(c1=='a'&&c2=='b'&&c3=='c'){
                    continue;
                }
                else{
                    stack.push(c1);
                    stack.push(c2);
                    stack.push(c3);
                }
            }
        }
        
        return stack.isEmpty();
    }
}
```

### 💡 Approach 3: Just 3 line code | Easy to understand — [`Solution1003_CheckIfWordIsValidAfterSubstitutions_Approach3.java`](./Solution1003_CheckIfWordIsValidAfterSubstitutions_Approach3.java)

```java
import java.util.*;

public class Solution1003_CheckIfWordIsValidAfterSubstitutions_Approach3 {
    public boolean isValid(String s) {
        while (s.contains("abc"))
            s = s.replaceAll("abc", "");
        return s.equals("") ? true : false;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1003_CheckIfWordIsValidAfterSubstitutions_Approach1Test.java`](../../../../../../test/java/leetcode/stacks_queues/lc_1003_check_if_word_is_valid_after_substitutions/java/Solution1003_CheckIfWordIsValidAfterSubstitutions_Approach1Test.java)
- [`Solution1003_CheckIfWordIsValidAfterSubstitutions_Approach2Test.java`](../../../../../../test/java/leetcode/stacks_queues/lc_1003_check_if_word_is_valid_after_substitutions/java/Solution1003_CheckIfWordIsValidAfterSubstitutions_Approach2Test.java)
- [`Solution1003_CheckIfWordIsValidAfterSubstitutions_Approach3Test.java`](../../../../../../test/java/leetcode/stacks_queues/lc_1003_check_if_word_is_valid_after_substitutions/java/Solution1003_CheckIfWordIsValidAfterSubstitutions_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
