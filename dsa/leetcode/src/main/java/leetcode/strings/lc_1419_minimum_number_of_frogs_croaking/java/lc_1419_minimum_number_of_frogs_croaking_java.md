<a id="top"></a>

[← Back to Strings](../../README.md)

<div align="center">

# 🧩 #1419 — Minimum Number of Frogs Croaking

### *Strings · String, Counting*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1419** | 🟡 Medium | String, Counting | [`Solution1419_MinimumNumberOfFrogsCroaking.java`](./Solution1419_MinimumNumberOfFrogsCroaking.java) | [Open Problem](https://leetcode.com/problems/minimum-number-of-frogs-croaking/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given the string `croakOfFrogs`, which represents a combination of the string `"croak"` from different frogs, that is, multiple frogs can croak at the same time, so multiple `"croak"` are mixed.

_Return the minimum number of_ different _frogs to finish all the croaks in the given string._

A valid `"croak"` means a frog is printing five letters `'c'`, `'r'`, `'o'`, `'a'`, and `'k'` **sequentially**. The frogs have to print all five letters to finish a croak. If the given string is not a combination of a valid `"croak"` return `-1`.

**Example 1:**
    
    
    **Input:** croakOfFrogs = "croakcroak"
    **Output:** 1 
    **Explanation:** One frog yelling "croak**"** twice.
    

**Example 2:**
    
    
    **Input:** croakOfFrogs = "crcoakroak"
    **Output:** 2 
    **Explanation:** The minimum number of frogs is two. 
    The first frog could yell "**cr** c**oak** roak".
    The second frog could yell later "cr**c** oak**roak** ".
    

**Example 3:**
    
    
    **Input:** croakOfFrogs = "croakcrook"
    **Output:** -1
    **Explanation:** The given string is an invalid combination of "croak**"** from different frogs.
    

**Constraints:**

  * `1 <= croakOfFrogs.length <= 10^5`
  * `croakOfFrogs` is either `'c'`, `'r'`, `'o'`, `'a'`, or `'k'`.

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution1419_MinimumNumberOfFrogsCroaking.java`](./Solution1419_MinimumNumberOfFrogsCroaking.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

```
class Solution {
    public int minNumberOfFrogs(String croakOfFrogs) {
        int c=0,r=0,o=0,a=0,k=0;
        int activeFrogs = 0;
        int ans = -1;
        for(char ch: croakOfFrogs.toCharArray()){
            switch(ch){
                case \'c\':
                    c++;
                    activeFrogs++;
                    break;
                case \'r\':
                    r++;
                    break;
                case \'o\':
                    o++;
                    break;
                case \'a\':
                    a++;
                    break;
                case \'k\':
                    k++;
                    activeFrogs--;
                    break;
            }
            ans = Math.max(ans,activeFrogs);
            if(c<r || r<o || o < a || a < k)
                return -1;

        }
        return activeFrogs == 0 ? ans : -1;
    }
}

_Explanation source: [original post](https://leetcode.com/problems/minimum-number-of-frogs-croaking/solutions/1256082/)_

```java
import java.util.*;

public class Solution1419_MinimumNumberOfFrogsCroaking {
    public int minNumberOfFrogs(String croakOfFrogs) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1419_MinimumNumberOfFrogsCroakingTest.java`](../../../../../../test/java/leetcode/strings/lc_1419_minimum_number_of_frogs_croaking/java/Solution1419_MinimumNumberOfFrogsCroakingTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
