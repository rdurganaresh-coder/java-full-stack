<a id="top"></a>

[← Back to Strings](../../README.md)

<div align="center">

# 🧩 #3019 — Number of Changing Keys

### *Strings · String*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3019** | 🟢 Easy | String | [`Solution3019_NumberOfChangingKeys_Approach1.java`](./Solution3019_NumberOfChangingKeys_Approach1.java) · [`Solution3019_NumberOfChangingKeys_Approach2.java`](./Solution3019_NumberOfChangingKeys_Approach2.java) | [Open Problem](https://leetcode.com/problems/number-of-changing-keys/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a **0-indexed** string `s` typed by a user. Changing a key is defined as using a key different from the last used key. For example, `s = "ab"` has a change of a key while `s = "bBBb"` does not have any.

Return _the number of times the user had to change the key._

**Note:** Modifiers like `shift` or `caps lock` won't be counted in changing the key that is if a user typed the letter `'a'` and then the letter `'A'` then it will not be considered as a changing of key.

**Example 1:**
    
    
    **Input:** s = "aAbBcC"
    **Output:** 2
    **Explanation:** 
    From s[0] = 'a' to s[1] = 'A', there is no change of key as caps lock or shift is not counted.
    From s[1] = 'A' to s[2] = 'b', there is a change of key.
    From s[2] = 'b' to s[3] = 'B', there is no change of key as caps lock or shift is not counted.
    From s[3] = 'B' to s[4] = 'c', there is a change of key.
    From s[4] = 'c' to s[5] = 'C', there is no change of key as caps lock or shift is not counted.
    
    

**Example 2:**
    
    
    **Input:** s = "AaAaAaaA"
    **Output:** 0
    **Explanation:** There is no change of key since only the letters 'a' and 'A' are pressed which does not require change of key.
    

**Constraints:**

  * `1 <= s.length <= 100`
  * `s` consists of only upper case and lower case English letters.

---

## ☕ Java Solutions

### 💡 Approach 1: ✨ Clean & Simple | 📘 Easy Explanations | ⚡ 100% Efficiency | 🧠 Beginner-Friendly — [`Solution3019_NumberOfChangingKeys_Approach1.java`](./Solution3019_NumberOfChangingKeys_Approach1.java)

#### 📝 Explanation

**Intuition**

This problem asks us to count how many times we need to change keys while typing a string. The key insight is that we only need to change keys when moving from one character to a different character, regardless of case. We can normalize the string to lowercase and then count transitions between different characters.

**Approach**

We'll use a sequential comparison approach with case normalization:
1. **Case normalization**: Convert the entire string to lowercase to ignore case differences
2. **Sequential scanning**: Iterate through adjacent character pairs in the string
3. **Transition detection**: Count each position where current character differs from the next
4. **Key change counting**: Increment counter for each character transition found
5. **Boundary handling**: Only check up to len(s)-1 to avoid index out of bounds

This approach treats uppercase and lowercase versions of the same letter as the same key, focusing only on actual key changes.

**Complexity**

- Time complexity: $$O(n)$$
  Where n is the length of the string, for the lowercase conversion and single pass through the string.

- Space complexity: $$O(n)$$
  We create a new lowercase string, though this could be optimized to O(1) by comparing characters directly.

_Explanation source: [original post](https://leetcode.com/problems/number-of-changing-keys/solutions/7159980/)_

```java
import java.util.*;

public class Solution3019_NumberOfChangingKeys_Approach1 {
    public int countKeyChanges(String s) {
        int count = 0;
        s = s.toLowerCase();
        for (int i = 0; i < s.length() - 1; i++) {
            if (s.charAt(i) != s.charAt(i + 1)) {
                count++;
            }
        }
        return count;
    }
}
```

### 💡 Approach 2: Simple Concepts || Beats 100% || Beginner Friendly Code — [`Solution3019_NumberOfChangingKeys_Approach2.java`](./Solution3019_NumberOfChangingKeys_Approach2.java)

#### 📝 Explanation

**Complexity**

**- Time complexity: $$O(n)$$**

**- Space complexity: $$O(n)$$**

_Explanation source: [original post](https://leetcode.com/problems/number-of-changing-keys/solutions/7109575/)_

```java
import java.util.*;

public class Solution3019_NumberOfChangingKeys_Approach2 {
    public int countKeyChanges(String s) {
        s=s.toLowerCase();
        int change=0;
        for(int i=0;i<s.length()-1;i++){
            if(s.charAt(i)!=s.charAt(i+1)){
                change++;
            }
        }
        return change;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3019_NumberOfChangingKeys_Approach1Test.java`](../../../../../../test/java/leetcode/strings/lc_3019_number_of_changing_keys/java/Solution3019_NumberOfChangingKeys_Approach1Test.java)
- [`Solution3019_NumberOfChangingKeys_Approach2Test.java`](../../../../../../test/java/leetcode/strings/lc_3019_number_of_changing_keys/java/Solution3019_NumberOfChangingKeys_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
