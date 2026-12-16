<a id="top"></a>

[← Back to Stacks & Queues](../../README.md)

<div align="center">

# 🧩 #844 — Backspace String Compare

### *Stacks & Queues · Two Pointers, String, Stack, Simulation*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#844** | 🟢 Easy | Two Pointers, String, Stack, Simulation | [`Solution0844_BackspaceStringCompare_Approach1.java`](./Solution0844_BackspaceStringCompare_Approach1.java) · [`Solution0844_BackspaceStringCompare_Approach2.java`](./Solution0844_BackspaceStringCompare_Approach2.java) · [`Solution0844_BackspaceStringCompare_Approach3.java`](./Solution0844_BackspaceStringCompare_Approach3.java) | [Open Problem](https://leetcode.com/problems/backspace-string-compare/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given two strings `s` and `t`, return `true` _if they are equal when both are typed into empty text editors_. `'#'` means a backspace character.

Note that after backspacing an empty text, the text will continue empty.

**Example 1:**
    
    
    **Input:** s = "ab#c", t = "ad#c"
    **Output:** true
    **Explanation:** Both s and t become "ac".
    

**Example 2:**
    
    
    **Input:** s = "ab##", t = "c#d#"
    **Output:** true
    **Explanation:** Both s and t become "".
    

**Example 3:**
    
    
    **Input:** s = "a#c", t = "b"
    **Output:** false
    **Explanation:** s becomes "c" while t becomes "b".
    

**Constraints:**

  * `1 <= s.length, t.length <= 200`
  * `s` and `t` only contain lowercase letters and `'#'` characters.



**Follow up:** Can you solve it in `O(n)` time and `O(1)` space?

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution0844_BackspaceStringCompare_Approach1.java`](./Solution0844_BackspaceStringCompare_Approach1.java)

```java
import java.util.*;

public class Solution0844_BackspaceStringCompare_Approach1 {
    public boolean backspaceCompare(String S, String T) {
        return build(S).equals(build(T));
    }

    public String build(String S) {
        Stack<Character> ans = new Stack();
        for (char c: S.toCharArray()) {
            if (c != '#')
                ans.push(c);
            else if (!ans.empty())
                ans.pop();
        }
        return String.valueOf(ans);
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution0844_BackspaceStringCompare_Approach2.java`](./Solution0844_BackspaceStringCompare_Approach2.java)

```java
import java.util.*;

public class Solution0844_BackspaceStringCompare_Approach2 {
    public boolean backspaceCompare(String S, String T) {
        int i = S.length() - 1, j = T.length() - 1;
        int skipS = 0, skipT = 0;

        while (i >= 0 || j >= 0) { // While there may be chars in build(S) or build (T)
            while (i >= 0) { // Find position of next possible char in build(S)
                if (S.charAt(i) == '#') {skipS++; i--;}
                else if (skipS > 0) {skipS--; i--;}
                else break;
            }
            while (j >= 0) { // Find position of next possible char in build(T)
                if (T.charAt(j) == '#') {skipT++; j--;}
                else if (skipT > 0) {skipT--; j--;}
                else break;
            }
            // If two actual characters are different
            if (i >= 0 && j >= 0 && S.charAt(i) != T.charAt(j))
                return false;
            // If expecting to compare char vs nothing
            if ((i >= 0) != (j >= 0))
                return false;
            i--; j--;
        }
        return true;
    }
}
```

### 💡 Approach 3: 【Video】Give me 10 minutes - How we think about a solution - Python, JavaScript, Java, C++ — [`Solution0844_BackspaceStringCompare_Approach3.java`](./Solution0844_BackspaceStringCompare_Approach3.java)

#### 📝 Explanation

**Intuition**

Using stack or pointers

---

**Solution Video**

※ I put my son on my lap and recorded a video, so I'm feeling a little rushed. lol Please leave a comment if you have any questions.

■ Timeline of the video
`0:04` Stack solution code
`0:23` Explain key point with O(1) space
`1:12` Consider 4 cases
`3:14` Coding
`7:20` Time Complexity and Space Complexity

**⭐️⭐️ Don't forget to subscribe to my channel! ⭐️⭐️**

My initial goal is 10,000
Thank you for your support!

---

**Approach**

**How we think about a solution**

Simply, we can solve this question with `stack` like this.

But we can improve space complexity to `O(1)`.

We use `pointers` for s and t but problem is

---

We don't know whether we should keep these characters or not.

---

To solve the problem, my idea is to iterate through both input strings from the end.

---

⭐️ Points

Iterate through the both strings from end. In that case, basically

If we meet alphabets, then we should keep them.
If we meet "#", then next character will be removed.

---

- Consider basic 4 cases

I think there are 4 basic cases we should consider.

---

⭐️ Points

1. The case where the same characters remain in the end
  Example case: `s = "ab#c"` `t = "ad#c"`
  Results: `true`
2. The case where we remove all characters at the same time
  Example case: `s = "ab##"` `t = "c#d#"`
  Results: `true`
3. The case where we remove all characters in one input string first, opposite of case 2
  Example case: `s = "ab#"` `t = "c#d#"`
  Results: `false`
4. The case where different characters remain in the end, opposite of case 1
  Example case: `s = "a#c"` `t = "b"`
  Results: `false`
---

**Algorithm Overview**

- The code is designed to determine whether two strings are equal after applying backspace operations. It compares the two strings character by character after processing the backspace operations.

**Detailed Explanation**

1. Define a function `get_next_valid_char_index` that takes two arguments: `s` (a string) and `end` (an integer representing the index to start from).
   - Initialize `backspace_count` to 0.
   - Start a while loop that runs while `end` is greater than or equal to 0.
   - Within the loop:
     - Check if the character at index `end` in string `s` is a '#' (backspace).
     - If it is a '#', increment `backspace_count`.
     - If `backspace_count` is greater than 0, decrement it to simulate the removal of a character.
     - If neither of the above conditions is met, break out of the loop. This indicates that you've found the next valid character's index.
     - Decrement `end` by 1 in each iteration.

2. Initialize two pointers, `ps` and `pt`, to the last index of strings `s` and `t`, respectively.

3. Enter a while loop that continues as long as `ps` is greater than or equal to 0 or `pt` is greater than or equal to 0. This loop handles the comparison of the processed strings.

4. In each iteration of the loop:
   - Update `ps` using the `get_next_valid_char_index` function for string `s`.
   - Update `pt` using the `get_next_valid_char_index` function for string `t`.

5. After both `ps` and `pt` are updated:
   - If `ps` is less than 0 and `pt` is less than 0, it means both processed strings are empty. In this case, print "aaaaaa" as a debug message (you can remove it) and return `True` as the strings are equivalent after applying backspace operations.

6. If either `ps` or `pt` is less than 0 but not both, it means one of the strings is empty while the other is not. In this case, return `False` as the strings are not equivalent.

7. If neither of the above conditions is met, check if the characters at indices `ps` in string `s` and `pt` in string `t` are not equal. If they are not equal, return `False`.

8. Decrement `ps` and `pt` by 1 to move on to the next character in both strings.

9. Repeat the loop until both strings are fully processed.

10. If none of the conditions for returning `False` are met throughout the loop, it means the strings are equivalent after applying backspace operations, and the function returns `True`.

**Complexity**

- Time complexity: $$O(max(len(s), len(t))$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: $$O(1)$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

---

Thank you for reading my post.

**My next daily coding challenge post and video.**

post
https://leetcode.com/problems/backspace-string-compare/solutions/4184137/video-give-me-10-minutes-how-we-think-about-a-solution-python-javascript-java-c/

video

■ Timeline of the video
`0:04` 2 Keys to solve this question
`0:18` Explain the first key point
`0:45` Explain the first key point
`1:27` Explain the second key point
`5:44` Coding
`9:39` Time Complexity and Space Complexity

**My previous daily coding challenge post and video.**

post
https://leetcode.com/problems/parallel-courses-iii/solutions/4180474/video-give-me-10-minutes-how-we-think-about-a-solution/

video

■ Timeline of the video
`0:04` Key point to solve this question
`0:23` Explain the first key point
`1:12` Explain the second key point
`1:39` Demonstrate real algorithms
`6:36` Coding
`10:33` Time Complexity and Space Complexity

_Explanation source: [original post](https://leetcode.com/problems/backspace-string-compare/solutions/6280021/)_

```java
import java.util.*;

public class Solution0844_BackspaceStringCompare_Approach3 {
    public boolean backspaceCompare(String s, String t) {
        int ps = s.length() - 1;
        int pt = t.length() - 1;

        while (ps >= 0 || pt >= 0) {
            ps = get_next_valid_char_index(s, ps);
            pt = get_next_valid_char_index(t, pt);

            if (ps < 0 && pt < 0) {
                return true;
            }
            if (ps < 0 || pt < 0) {
                return false;
            } else if (s.charAt(ps) != t.charAt(pt)) {
                return false;
            }

            ps--;
            pt--;
        }

        return true;        
    }

    private int get_next_valid_char_index(String str, int end) {
        int backspace_count = 0;
        while (end >= 0) {
            if (str.charAt(end) == '#') {
                backspace_count++;
            } else if (backspace_count > 0) {
                backspace_count--;
            } else {
                break;
            }
            end--;
        }
        return end;
    }    
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0844_BackspaceStringCompare_Approach1Test.java`](../../../../../../test/java/leetcode/stacks_queues/lc_0844_backspace_string_compare/java/Solution0844_BackspaceStringCompare_Approach1Test.java)
- [`Solution0844_BackspaceStringCompare_Approach2Test.java`](../../../../../../test/java/leetcode/stacks_queues/lc_0844_backspace_string_compare/java/Solution0844_BackspaceStringCompare_Approach2Test.java)
- [`Solution0844_BackspaceStringCompare_Approach3Test.java`](../../../../../../test/java/leetcode/stacks_queues/lc_0844_backspace_string_compare/java/Solution0844_BackspaceStringCompare_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
