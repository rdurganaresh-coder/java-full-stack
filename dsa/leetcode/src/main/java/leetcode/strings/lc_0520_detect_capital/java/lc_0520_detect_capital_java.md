<a id="top"></a>

[← Back to Strings](../../README.md)

<div align="center">

# 🧩 #520 — Detect Capital

### *Strings · String*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#520** | 🟢 Easy | String | [`Solution0520_DetectCapital.java`](./Solution0520_DetectCapital.java) | [Open Problem](https://leetcode.com/problems/detect-capital/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

We define the usage of capitals in a word to be right when one of the following cases holds:

  * All letters in this word are capitals, like `"USA"`.
  * All letters in this word are not capitals, like `"leetcode"`.
  * Only the first letter in this word is capital, like `"Google"`.



Given a string `word`, return `true` if the usage of capitals in it is right.

**Example 1:**
    
    
    **Input:** word = "USA"
    **Output:** true
    

**Example 2:**
    
    
    **Input:** word = "FlaG"
    **Output:** false
    

**Constraints:**

  * `1 <= word.length <= 100`
  * `word` consists of lowercase and uppercase English letters.

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution0520_DetectCapital.java`](./Solution0520_DetectCapital.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

>There are 3 rules to determine wether it\'s a valid condition or not :-
1. Everything can be **upper-case "LEETCODE"**
2. **1st character is capital** then everything is **lowercase "Leetcode"**
3. Everyting is **lowercase "leetcode"**

Anything other then this is invalid like :-
* **LeetcodE**
* **leetCode**

*So, you got the idea anything that\'s not following 3 rules is invalid.*

**Let\'s talk about how can we solve it:**

>Let\'s look at the first 2 character, if we have first 2 character there are 4 ways of writing it :- UU, UL, LU, LL
* So, if we have UU like :- AB____ then remaing one has to be **uppercase**
* If we have UL like :- Ab_____ then remaining one has to be **lowercase**
* If we have LU like :- aB then straight away we know that it\'s **invalid**
* If we have LL like :- ab_____ then remaining one has to be **lowercase**

In last **3 cases Ab & aB & ab** we can check from **2nd letter onwards everything should be lower**. So, **aB is invalid** because the 2nd letter is capital
But if **1st and 2nd both are capital** we will check from **3rd letter everyting should be upper** in **AB**. So this is valid

So, in our solution we create **2 cases** in **1st case everything has to be UpperCase from 3rd letter** and in **2nd case** everything has to be **LowerCase from 2nd letter**. If any of these condition **invalidate** we **return false** otherwise we **return true**

*I hope you get the idea,* **Now let\'s code it up :**

*code each line explained :* `Similar for C++, Java, Python` **{Only Syntax Difference}** approach same

**Java**

**C++**

**Python**

ANALYSIS :-
* **Time Complexity :-** BigO(N) where N is no. of characters in word

* **Space Complexity :-** BigO(1) as we are not using any extra space

_Explanation source: [original post](https://leetcode.com/problems/detect-capital/solutions/1714640/)_

```java
import java.util.*;

public class Solution0520_DetectCapital {
    public boolean detectCapitalUse(String word) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0520_DetectCapitalTest.java`](../../../../../../test/java/leetcode/strings/lc_0520_detect_capital/java/Solution0520_DetectCapitalTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
