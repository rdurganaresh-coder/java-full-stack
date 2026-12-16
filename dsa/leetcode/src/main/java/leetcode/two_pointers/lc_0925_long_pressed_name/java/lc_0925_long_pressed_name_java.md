<a id="top"></a>

[← Back to Sliding Window & Two Pointers](../../README.md)

<div align="center">

# 🧩 #925 — Long Pressed Name

### *Sliding Window & Two Pointers · Two Pointers, String*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#925** | 🟢 Easy | Two Pointers, String | [`Solution0925_LongPressedName_Approach1.java`](./Solution0925_LongPressedName_Approach1.java) · [`Solution0925_LongPressedName_Approach2.java`](./Solution0925_LongPressedName_Approach2.java) | [Open Problem](https://leetcode.com/problems/long-pressed-name/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Your friend is typing his `name` into a keyboard. Sometimes, when typing a character `c`, the key might get _long pressed_ , and the character will be typed 1 or more times.

You examine the `typed` characters of the keyboard. Return `True` if it is possible that it was your friends name, with some characters (possibly none) being long pressed.

**Example 1:**
    
    
    **Input:** name = "alex", typed = "aaleex"
    **Output:** true
    **Explanation:** 'a' and 'e' in 'alex' were long pressed.
    

**Example 2:**
    
    
    **Input:** name = "saeed", typed = "ssaaedd"
    **Output:** false
    **Explanation:** 'e' must have been pressed twice, but it was not in the typed output.
    

**Constraints:**

  * `1 <= name.length, typed.length <= 1000`
  * `name` and `typed` consist of only lowercase English letters.

---

## ☕ Java Solutions

### 💡 Approach 1: 925. Long Pressed Name — [`Solution0925_LongPressedName_Approach1.java`](./Solution0925_LongPressedName_Approach1.java)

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

_Explanation source: [original post](https://leetcode.com/problems/long-pressed-name/solutions/7378890/)_

```java
import java.util.*;

public class Solution0925_LongPressedName_Approach1 {
    public boolean isLongPressedName(String name, String typed) { 
        int i = 0, n = name.length(), m = typed.length();

        for (int j = 0; j < m; ++j) {
            if (i < n && name.charAt(i) == typed.charAt(j)) {
                ++i;
            } else if (j == 0 || typed.charAt(j) != typed.charAt(j - 1)) {
                return false;
            }
        }

        return i == n;
    }
}
```

### 💡 Approach 2: ✅ 100% BEATS | Fast and Clear with Iterations in Tables and Step-by-Step Explanations — [`Solution0925_LongPressedName_Approach2.java`](./Solution0925_LongPressedName_Approach2.java)

#### 📝 Explanation

> Important: When solving logical problems, especially on LeetCode, it is extremely important to understand every detail of the condition and keep all the necessary information in memory throughout the solution. This is the key to finding the right approach.
**Approach**

**Problem Statement:**
We need to check if `typed` is a long-pressed version of `name`.
- **Long-pressed** means some letters in `name` might be repeated in `typed` (but in order).
- Example:
  - `name = "alex"`, `typed = "aaleex"` → `true` (extra `a` and `e` are allowed).
  - `name = "saeed"`, `typed = "ssaaedd"` → `false` (letters are out of order).

---

**Code Explanation (Line by Line)**

**Key Logic**

1. **Two Pointers Approach** (`i` for `name`, `j` for `typed`).
2. **If characters match (`name[i] == typed[j]`):**
   - Move both pointers (`i++`, `j++`).
3. **If they don’t match:**
   - Check if `typed[j]` is a repeat of `typed[j-1]` (long-pressed).
   - If not → **invalid**, return `false`.
4. **Final Check:**
   - If `i` reaches the end of `name` → `true`, else `false`.

---

**Iteration Example (Step-by-Step)**

Let’s take `name = "alex"`, `typed = "aaleex"`:

| **Step** | **i (name)** | **j (typed)** | **name[i]** | **typed[j]** | **Action**                     | **Explanation**                     |
|----------|--------------|---------------|-------------|--------------|---------------------------------|-------------------------------------|
| 1        | 0            | 0             | 'a'         | 'a'          | `i++`, `j++`                   | Match! Move both.                   |
| 2        | 1            | 1             | 'l'         | 'a'          | Check `typed[j] == typed[j-1]` | 'a' is repeated → `j++` (skip)      |
| 3        | 1            | 2             | 'l'         | 'l'          | `i++`, `j++`                   | Match! Move both.                   |
| 4        | 2            | 3             | 'e'         | 'e'          | `i++`, `j++`                   | Match! Move both.                   |
| 5        | 3            | 4             | 'x'         | 'e'          | Check `typed[j] == typed[j-1]` | 'e' is repeated → `j++` (skip)      |
| 6        | 3            | 5             | 'x'         | 'x'          | `i++`, `j++`                   | Match! Move both.                   |
| **Final**| 4 (`i == n`) | 6             | -           | -            | Return `true` ✅                | All characters matched correctly!   |

---

**Time & Space Complexity**

- **Time Complexity:** **O(n + m)**
  - We traverse `typed` once (`m` chars) and `name` once (`n` chars).
- **Space Complexity:** **O(1)**
  - No extra space used (just two pointers).

---

**Solution Architecture (Step-by-Step Approach)**

1. **Initialize Pointers:**
   - `i = 0` (for `name`), `j = 0` (for `typed`).
2. **Loop Through `typed`:**
   - If `name[i] == typed[j]` → **move both pointers**.
   - Else if `typed[j]` is **not a repeat** of previous → **return false**.
3. **Final Check:**
   - If `i` reached the end (`i == n`) → **valid long-pressed name**.
   - Else → **invalid**.

_Explanation source: [original post](https://leetcode.com/problems/long-pressed-name/solutions/6756371/)_

```java
import java.util.*;

public class Solution0925_LongPressedName_Approach2 {
    public boolean isLongPressedName(String name, String typed) {
        // Initialize pointers for name (i) and typed (j)
        int i = 0, n = name.length(), m = typed.length();

        // Loop through each character in 'typed'
        for (int j = 0; j < m; ++j) {
            // If current chars match, move both pointers
            if (i < n && name.charAt(i) == typed.charAt(j)) {
                ++i;
            } 
            // If no match, check if it's a long-pressed repeat
            else if (j == 0 || typed.charAt(j) != typed.charAt(j - 1)) {
                return false; // Not a valid long-pressed name
            }
        }

        // Check if we've traversed the entire 'name'
        return i == n;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0925_LongPressedName_Approach1Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_0925_long_pressed_name/java/Solution0925_LongPressedName_Approach1Test.java)
- [`Solution0925_LongPressedName_Approach2Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_0925_long_pressed_name/java/Solution0925_LongPressedName_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
