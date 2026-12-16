<a id="top"></a>

[← Back to Strings](../../README.md)

<div align="center">

# 🧩 #2027 — Minimum Moves to Convert String

### *Strings · String, Greedy*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2027** | 🟢 Easy | String, Greedy | [`Solution2027_MinimumMovesToConvertString_Approach1.java`](./Solution2027_MinimumMovesToConvertString_Approach1.java) · [`Solution2027_MinimumMovesToConvertString_Approach2.java`](./Solution2027_MinimumMovesToConvertString_Approach2.java) · [`Solution2027_MinimumMovesToConvertString_Approach3.java`](./Solution2027_MinimumMovesToConvertString_Approach3.java) | [Open Problem](https://leetcode.com/problems/minimum-moves-to-convert-string/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a string `s` consisting of `n` characters which are either `'X'` or `'O'`.

A **move** is defined as selecting **three** **consecutive characters** of `s` and converting them to `'O'`. Note that if a move is applied to the character `'O'`, it will stay the **same**.

Return _the**minimum** number of moves required so that all the characters of _`s` _are converted to_`'O'`.

**Example 1:**
    
    
    **Input:** s = "XXX"
    **Output:** 1
    **Explanation:** _XXX_ -> OOO
    We select all the 3 characters and convert them in one move.
    

**Example 2:**
    
    
    **Input:** s = "XXOX"
    **Output:** 2
    **Explanation:** _XXO_ X -> O _OOX_ -> OOOO
    We select the first 3 characters in the first move, and convert them to 'O'.
    Then we select the last 3 characters and convert them so that the final string contains all 'O's.

**Example 3:**
    
    
    **Input:** s = "OOOO"
    **Output:** 0
    **Explanation:** There are no 'X's in s to convert.
    

**Constraints:**

  * `3 <= s.length <= 1000`
  * `s[i]` is either `'X'` or `'O'`.

---

## ☕ Java Solutions

### 💡 Approach 1: Easiest Solution Ever — [`Solution2027_MinimumMovesToConvertString_Approach1.java`](./Solution2027_MinimumMovesToConvertString_Approach1.java)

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

_Explanation source: [original post](https://leetcode.com/problems/minimum-moves-to-convert-string/solutions/6572315/)_

```java
import java.util.*;

public class Solution2027_MinimumMovesToConvertString_Approach1 {
    public int minimumMoves(String s) {
        int i = 0; 
        int step = 0;
        while(i<s.length()){
            if(s.charAt(i)=='X'){
                i = i+3;
                step++;
            }
            else{
                i++;
            }
        }
        return step;
       
        
    }
}
```

### 💡 Approach 2: EASY JAVA SOLUTION O(n) time complexity!!!! — [`Solution2027_MinimumMovesToConvertString_Approach2.java`](./Solution2027_MinimumMovesToConvertString_Approach2.java)

#### 📝 Explanation

**Approach**

take two variables **'i'** for iterating through the string elements
and **'step'** for keeping track of the no of steps. run a while loop through all the elements of the string. if found an 'X' increment the pointer i an include three consecutive elemnts thereby considering it as a step. Increment **'step'** by 1. or else incremnt **'i'** by 1. break the loop and return the value storedin the variable **'step'** AND VOILAA!!

**Complexity**

- Time complexity: **O(n)**

- Space complexity: **O(1)**

_Explanation source: [original post](https://leetcode.com/problems/minimum-moves-to-convert-string/solutions/6175232/)_

```java
import java.util.*;

public class Solution2027_MinimumMovesToConvertString_Approach2 {
    public int minimumMoves(String s) {
        int i=0, step=0;
        while(i<s.length()){
            if(s.charAt(i)=='X'){
                i+=3;
                step++;
            }else
                i++;
            }
        
        return step;
        }
    }
```

### 💡 Approach 3: minimumMoves — [`Solution2027_MinimumMovesToConvertString_Approach3.java`](./Solution2027_MinimumMovesToConvertString_Approach3.java)

```java
import java.util.*;

public class Solution2027_MinimumMovesToConvertString_Approach3 {
    public int minimumMoves(String s) {
        int m = 0;
        int i = 0;
        while(i < s.length()){
            if(s.charAt(i) == 'X'){
                m++;
                i += 3;
            } else {
                i++;
            }
        }
        return m;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2027_MinimumMovesToConvertString_Approach1Test.java`](../../../../../../test/java/leetcode/strings/lc_2027_minimum_moves_to_convert_string/java/Solution2027_MinimumMovesToConvertString_Approach1Test.java)
- [`Solution2027_MinimumMovesToConvertString_Approach2Test.java`](../../../../../../test/java/leetcode/strings/lc_2027_minimum_moves_to_convert_string/java/Solution2027_MinimumMovesToConvertString_Approach2Test.java)
- [`Solution2027_MinimumMovesToConvertString_Approach3Test.java`](../../../../../../test/java/leetcode/strings/lc_2027_minimum_moves_to_convert_string/java/Solution2027_MinimumMovesToConvertString_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
