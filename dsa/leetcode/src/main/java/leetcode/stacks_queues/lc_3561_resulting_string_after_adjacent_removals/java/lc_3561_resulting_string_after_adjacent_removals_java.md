<a id="top"></a>

[← Back to Stacks & Queues](../../README.md)

<div align="center">

# 🧩 #3561 — Resulting String After Adjacent Removals

### *Stacks & Queues · String, Stack, Simulation*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3561** | 🟡 Medium | String, Stack, Simulation | [`Solution3561_ResultingStringAfterAdjacentRemovals_Approach1.java`](./Solution3561_ResultingStringAfterAdjacentRemovals_Approach1.java) · [`Solution3561_ResultingStringAfterAdjacentRemovals_Approach2.java`](./Solution3561_ResultingStringAfterAdjacentRemovals_Approach2.java) · [`Solution3561_ResultingStringAfterAdjacentRemovals_Approach3.java`](./Solution3561_ResultingStringAfterAdjacentRemovals_Approach3.java) | [Open Problem](https://leetcode.com/problems/resulting-string-after-adjacent-removals/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a string `s` consisting of lowercase English letters.

You **must** repeatedly perform the following operation while the string `s` has **at least** two **consecutive** characters:

  * Remove the **leftmost** pair of **adjacent** characters in the string that are **consecutive** in the alphabet, in either order (e.g., `'a'` and `'b'`, or `'b'` and `'a'`).
  * Shift the remaining characters to the left to fill the gap.



Return the resulting string after no more operations can be performed.

**Note:** Consider the alphabet as circular, thus `'a'` and `'z'` are consecutive.

**Example 1:**

**Input:** s = "abc"

**Output:** "c"

**Explanation:**

  * Remove `"ab"` from the string, leaving `"c"` as the remaining string.
  * No further operations are possible. Thus, the resulting string after all possible removals is `"c"`.



**Example 2:**

**Input:** s = "adcb"

**Output:** ""

**Explanation:**

  * Remove `"dc"` from the string, leaving `"ab"` as the remaining string.
  * Remove `"ab"` from the string, leaving `""` as the remaining string.
  * No further operations are possible. Thus, the resulting string after all possible removals is `""`.



**Example 3:**

**Input:** s = "zadb"

**Output:** "db"

**Explanation:**

  * Remove `"za"` from the string, leaving `"db"` as the remaining string.
  * No further operations are possible. Thus, the resulting string after all possible removals is `"db"`.



**Constraints:**

  * `1 <= s.length <= 10^5`
  * `s` consists only of lowercase English letters.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution3561_ResultingStringAfterAdjacentRemovals_Approach1.java`](./Solution3561_ResultingStringAfterAdjacentRemovals_Approach1.java)

```java
import java.util.*;

public class Solution3561_ResultingStringAfterAdjacentRemovals_Approach1 {

    public String resultingString(String s) {
        StringBuilder st = new StringBuilder();
        for (char c : s.toCharArray()) {
            if (st.length() > 0) {
                int d = Math.abs(st.charAt(st.length() - 1) - c);
                if (d == 1 || d == 25) {
                    st.deleteCharAt(st.length() - 1);
                    continue;
                }
            }
            st.append(c);
        }
        return st.toString();
    }
}
```

### 💡 Approach 2: ✅ Don't Start Over, Step Back | No Arithmetic — [`Solution3561_ResultingStringAfterAdjacentRemovals_Approach2.java`](./Solution3561_ResultingStringAfterAdjacentRemovals_Approach2.java)

#### 📝 Explanation

Scan from the left, find the first pair, remove it, and scan again from the start. That is correct, but every removal costs a new scan.

**What does one removal change?**

The pair was the leftmost one, so the letters before it contain no pair. After the removal exactly one new couple of letters becomes adjacent: the letter before the pair and the letter after it.

So there is no reason to go back to the start. Step back one letter and continue.

**The left part changes only at its end.**
Everything to the left of the place we read is a line of survivors with no pair in it. The next letter can do only two things to this line: join its end, or remove its last letter together with itself.

Add at the end, remove from the end: that line is a stack.

**Approach**

The stack holds the survivors. For every letter: if the top of the stack is its neighbour, the two make the leftmost pair, so both go and we pop. Otherwise we push the letter.

**Neighbours without arithmetic.**
The table  holds the two neighbours of every letter on the circle. The indices  and  wrap around the alphabet, so "a" gets "z" and "z" gets "a" with no special case.

**No check for an empty stack.**
The stack starts with an empty string. It is nobody's neighbour, so it is never popped, the top always exists, and it adds nothing to the answer.

**Complexity**

**Time** $$O(n)$$ every letter is pushed once and popped at most once.
**Space** $$O(n)$$

-----------
**Bytes Instead of Letters**

The same stack, with the letters as numbers.

_Explanation source: [original post](https://leetcode.com/problems/resulting-string-after-adjacent-removals/solutions/8634603/)_

```java
import java.util.*;

public class Solution3561_ResultingStringAfterAdjacentRemovals_Approach2 {
    // the two neighbours of every letter
    private static final String[] NEAR = new String[128];
    static {
        for (int i = 0; i < 26; i++)
            NEAR['a' + i] = "" + (char) ('a' + (i + 25) % 26) + (char) ('a' + (i + 1) % 26);
    }

    public String resultingString(String s) {
        StringBuilder stack = new StringBuilder(" ");
        for (char ch : s.toCharArray())
            if (NEAR[ch].indexOf(stack.charAt(stack.length() - 1)) >= 0)
                stack.setLength(stack.length() - 1);
            else
                stack.append(ch);
        return stack.substring(1);
    }
}
```

### 💡 Approach 3: ✅Simple Stack Simulation| Explanation | Java | C++ | Python |✨ — [`Solution3561_ResultingStringAfterAdjacentRemovals_Approach3.java`](./Solution3561_ResultingStringAfterAdjacentRemovals_Approach3.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

We are given a string `s` and need to repeatedly remove adjacent **consecutive** characters in the alphabet (e.g., `a` and `b`, `c` and `d`, etc.), in either order.

Importantly, the alphabet is **circular**, so `'a'` and `'z'` are also considered consecutive.

The challenge is to **efficiently simulate** the removal process and update the string after each valid removal.

A natural idea is to simulate this using a **stack-like behavior**:
- As we scan the string, we try to pair each new character with the one most recently added (like the top of a stack).
- If the current and previous characters form a valid adjacent alphabetical pair (either forward or backward, including `'a'` and `'z'`), we remove the previous character (pop from stack).
- Otherwise, we push the current character.

---

**Approach**

<!-- Describe your approach to solving the problem. -->

We simulate the behavior of a stack using a `StringBuilder`. This allows us to:
- **Append** characters efficiently.
- **Remove the last character** efficiently (mimicking popping from a stack).

At each step, we decide whether to remove the last character based on the current one.

---

**Step 1: Initialize a `StringBuilder` to simulate the stack.**

---

**Step 2: Iterate through each character in the input string.**

---

**Step 3: If the stack is not empty, check if the current character forms a consecutive alphabetical pair with the last character.**

---

**Step 4: If the characters are adjacent alphabetically (including 'a' and 'z'), remove the top character.**

- Two characters are considered adjacent if their absolute difference is `1` (e.g., `'a'` and `'b'`) or `25` (e.g., `'a'` and `'z'`).

---

**Step 5: If not adjacent, or stack is empty, push the current character onto the stack.**

---

**Step 6: Return the final string after all operations.**

---

**Time and Space Complexity**

- **Time Complexity**: `O(n)` — Each character is processed at most once (pushed or popped from the stack).
- **Space Complexity**: `O(n)` — In the worst case, the stack holds all characters.
**Upvote to help others tooo...**

_Explanation source: [original post](https://leetcode.com/problems/resulting-string-after-adjacent-removals/solutions/6778459/)_

```java
import java.util.*;

public class Solution3561_ResultingStringAfterAdjacentRemovals_Approach3 {
    public String resultingString(String s) {
        StringBuilder sb = new StringBuilder();
        
        for (char ch:s.toCharArray()) {
            if (sb.length()>0) {
                char top = sb.charAt(sb.length()-1);
                int diff = Math.abs(top-ch);
                
                if (diff == 1 || diff == 25) {
                    sb.deleteCharAt(sb.length()-1);
                    continue;
                }
            }
            sb.append(ch); 
        }

        return sb.toString();
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3561_ResultingStringAfterAdjacentRemovals_Approach1Test.java`](../../../../../../test/java/leetcode/stacks_queues/lc_3561_resulting_string_after_adjacent_removals/java/Solution3561_ResultingStringAfterAdjacentRemovals_Approach1Test.java)
- [`Solution3561_ResultingStringAfterAdjacentRemovals_Approach2Test.java`](../../../../../../test/java/leetcode/stacks_queues/lc_3561_resulting_string_after_adjacent_removals/java/Solution3561_ResultingStringAfterAdjacentRemovals_Approach2Test.java)
- [`Solution3561_ResultingStringAfterAdjacentRemovals_Approach3Test.java`](../../../../../../test/java/leetcode/stacks_queues/lc_3561_resulting_string_after_adjacent_removals/java/Solution3561_ResultingStringAfterAdjacentRemovals_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
