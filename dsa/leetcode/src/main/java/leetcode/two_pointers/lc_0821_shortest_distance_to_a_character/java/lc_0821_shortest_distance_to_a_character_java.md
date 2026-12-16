<a id="top"></a>

[← Back to Sliding Window & Two Pointers](../../README.md)

<div align="center">

# 🧩 #821 — Shortest Distance to a Character

### *Sliding Window & Two Pointers · Array, Two Pointers, String*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#821** | 🟢 Easy | Array, Two Pointers, String | [`Solution0821_ShortestDistanceToACharacter.java`](./Solution0821_ShortestDistanceToACharacter.java) | [Open Problem](https://leetcode.com/problems/shortest-distance-to-a-character/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given a string `s` and a character `c` that occurs in `s`, return _an array of integers_`answer` _where_`answer.length == s.length` _and_`answer[i]`_is the**distance** from index _`i` _to the**closest** occurrence of character _`c` _in_`s`.

The **distance** between two indices `i` and `j` is `abs(i - j)`, where `abs` is the absolute value function.

**Example 1:**
    
    
    **Input:** s = "loveleetcode", c = "e"
    **Output:** [3,2,1,0,1,0,0,1,2,2,1,0]
    **Explanation:** The character 'e' appears at indices 3, 5, 6, and 11 (0-indexed).
    The closest occurrence of 'e' for index 0 is at index 3, so the distance is abs(0 - 3) = 3.
    The closest occurrence of 'e' for index 1 is at index 3, so the distance is abs(1 - 3) = 2.
    For index 4, there is a tie between the 'e' at index 3 and the 'e' at index 5, but the distance is still the same: abs(4 - 3) == abs(4 - 5) = 1.
    The closest occurrence of 'e' for index 8 is at index 6, so the distance is abs(8 - 6) = 2.
    

**Example 2:**
    
    
    **Input:** s = "aaab", c = "b"
    **Output:** [3,2,1,0]
    

**Constraints:**

  * `1 <= s.length <= 10^4`
  * `s[i]` and `c` are lowercase English letters.
  * It is guaranteed that `c` occurs at least once in `s`.

---

## ☕ Java Solutions

### 💡 Approach 1: 😼 Monotonic Stack & Optimized Non-Stack (1 Pass vs 2 Pass) — [`Solution0821_ShortestDistanceToACharacter.java`](./Solution0821_ShortestDistanceToACharacter.java)

#### 📝 Explanation

**Monotonic Stack: Intuition & Approach**

This is **not** the most efficient solution. However it can help understand a data structure.

We stack each non-`c` character in a stack until we encounter the searched for char. Then we pop each entry and take the minimum option. Either `idx-lastC`, meaning distance to any c beforehand or `i-idx`, meaning the distance forwards to the currently encountered char.

**Monotonic Stack: Code**

**Non-Stack: Intuition & Approach**

We can use the same logic without storing each index on the stack, as we will always know, that the elements on it will be the indexes between `lastC` and `i`. We can therefore just use a for-loop to calculate each index.

**Non-Stack: Code**

**Two pass: Code**

_Explanation source: [original post](https://leetcode.com/problems/shortest-distance-to-a-character/solutions/8634184/)_

```java
import java.util.*;

public class Solution0821_ShortestDistanceToACharacter {
    public int[] shortestToChar(String s, char c) {
        int lastC = -s.length()-1;
        Stack<Integer> st = new Stack<>();
        int[] ans = new int[s.length()];
        for(int i = 0; i < s.length(); i++) {
            if(s.charAt(i) != c) {
                st.push(i);
                continue;
            }
            while(!st.isEmpty()) {
                int idx = st.pop();
                ans[idx] = Math.min(idx-lastC, i-idx);
            }
            lastC = i;
        }
        while(!st.isEmpty()) {
            int idx = st.pop();
            ans[idx] = idx-lastC;
        }
        return ans;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0821_ShortestDistanceToACharacterTest.java`](../../../../../../test/java/leetcode/two_pointers/lc_0821_shortest_distance_to_a_character/java/Solution0821_ShortestDistanceToACharacterTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
