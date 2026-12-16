<a id="top"></a>

[← Back to Sliding Window & Two Pointers](../../README.md)

<div align="center">

# 🧩 #917 — Reverse Only Letters

### *Sliding Window & Two Pointers · Two Pointers, String*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#917** | 🟢 Easy | Two Pointers, String | [`Solution0917_ReverseOnlyLetters_Approach1.java`](./Solution0917_ReverseOnlyLetters_Approach1.java) · [`Solution0917_ReverseOnlyLetters_Approach2.java`](./Solution0917_ReverseOnlyLetters_Approach2.java) · [`Solution0917_ReverseOnlyLetters_Approach3.java`](./Solution0917_ReverseOnlyLetters_Approach3.java) | [Open Problem](https://leetcode.com/problems/reverse-only-letters/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given a string `s`, reverse the string according to the following rules:

  * All the characters that are not English letters remain in the same position.
  * All the English letters (lowercase or uppercase) should be reversed.



Return `s` _after reversing it_.

**Example 1:**
    
    
    **Input:** s = "ab-cd"
    **Output:** "dc-ba"
    

**Example 2:**
    
    
    **Input:** s = "a-bC-dEf-ghIj"
    **Output:** "j-Ih-gfE-dCba"
    

**Example 3:**
    
    
    **Input:** s = "Test1ng-Leet=code-Q!"
    **Output:** "Qedo1ct-eeLg=ntse-T!"
    

**Constraints:**

  * `1 <= s.length <= 100`
  * `s` consists of characters with ASCII values in the range `[33, 122]`.
  * `s` does not contain `'\"'` or `'\\'`.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution0917_ReverseOnlyLetters_Approach1.java`](./Solution0917_ReverseOnlyLetters_Approach1.java)

```java
import java.util.*;

public class Solution0917_ReverseOnlyLetters_Approach1 {
    public String reverseOnlyLetters(String S) {
        Stack<Character> letters = new Stack();
        for (char c: S.toCharArray())
            if (Character.isLetter(c))
                letters.push(c);

        StringBuilder ans = new StringBuilder();
        for (char c: S.toCharArray()) {
            if (Character.isLetter(c))
                ans.append(letters.pop());
            else
                ans.append(c);
        }

        return ans.toString();
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution0917_ReverseOnlyLetters_Approach2.java`](./Solution0917_ReverseOnlyLetters_Approach2.java)

```java
import java.util.*;

public class Solution0917_ReverseOnlyLetters_Approach2 {
    public String reverseOnlyLetters(String S) {
        StringBuilder ans = new StringBuilder();
        int j = S.length() - 1;
        for (int i = 0; i < S.length(); ++i) {
            if (Character.isLetter(S.charAt(i))) {
                while (!Character.isLetter(S.charAt(j)))
                    j--;
                ans.append(S.charAt(j--));
            } else {
                ans.append(S.charAt(i));
            }
        }

        return ans.toString();
    }
}
```

### 💡 Approach 3: Two Pointers | Reverse Only Letters | O(n) Time — [`Solution0917_ReverseOnlyLetters_Approach3.java`](./Solution0917_ReverseOnlyLetters_Approach3.java)

#### 📝 Explanation

**Approach**

I used two pointers, one starting from the left(i) and the other from the right(j).

The idea is simple:

- If the character at i is not a letter, I just move i forward.
- If the character at j is not a letter, I move j backward.
- When both pointers are pointing to letters, I swap them.
- Then I move both pointers towards the center.
- Finally, I convert the character array back to a String.

For example:

a-bC-dEf-ghIj

The pointers ignore - and only swap the letters:

j-Ih-gfE-dCba

This way, the non-letter characters stay exactly where they were.
**Complexity**

- Time: O(n) — each pointer moves through the string at most once.
- Space: O(n) — I use a character array to modify the string.

_Explanation source: [original post](https://leetcode.com/problems/reverse-only-letters/solutions/8473658/)_

```java
import java.util.*;

public class Solution0917_ReverseOnlyLetters_Approach3 {
    public String reverseOnlyLetters(String s) {
        int i=0;
        int j=s.length()-1;
        char[] c=s.toCharArray();
        while(i<j){
            if(!Character.isLetter(c[i])){
                i++;
                continue;
            }
            if(!Character.isLetter(c[j])){
                j--;
                continue;
            }
            char t=c[i];
            c[i]=c[j];
            c[j]=t;
            i++;
            j--;
        }
        return new String(c);
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0917_ReverseOnlyLetters_Approach1Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_0917_reverse_only_letters/java/Solution0917_ReverseOnlyLetters_Approach1Test.java)
- [`Solution0917_ReverseOnlyLetters_Approach2Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_0917_reverse_only_letters/java/Solution0917_ReverseOnlyLetters_Approach2Test.java)
- [`Solution0917_ReverseOnlyLetters_Approach3Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_0917_reverse_only_letters/java/Solution0917_ReverseOnlyLetters_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
