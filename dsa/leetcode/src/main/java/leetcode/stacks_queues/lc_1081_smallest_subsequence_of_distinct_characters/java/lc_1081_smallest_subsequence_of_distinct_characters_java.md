<a id="top"></a>

[← Back to Stacks & Queues](../../README.md)

<div align="center">

# 🧩 #1081 — Smallest Subsequence of Distinct Characters

### *Stacks & Queues · String, Stack, Greedy, Monotonic Stack*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1081** | 🟡 Medium | String, Stack, Greedy, Monotonic Stack | [`Solution1081_SmallestSubsequenceOfDistinctCharacters_Approach1.java`](./Solution1081_SmallestSubsequenceOfDistinctCharacters_Approach1.java) · [`Solution1081_SmallestSubsequenceOfDistinctCharacters_Approach2.java`](./Solution1081_SmallestSubsequenceOfDistinctCharacters_Approach2.java) · [`Solution1081_SmallestSubsequenceOfDistinctCharacters_Approach3.java`](./Solution1081_SmallestSubsequenceOfDistinctCharacters_Approach3.java) | [Open Problem](https://leetcode.com/problems/smallest-subsequence-of-distinct-characters/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given a string `s`, return _the_ _lexicographically smallest_ _subsequence_ _of_ `s` _that contains all the distinct characters of_ `s` _exactly once_.

**Example 1:**
    
    
    **Input:** s = "bcabc"
    **Output:** "abc"
    

**Example 2:**
    
    
    **Input:** s = "cbacdcbc"
    **Output:** "acdb"
    

**Constraints:**

  * `1 <= s.length <= 1000`
  * `s` consists of lowercase English letters.



**Note:** This question is the same as 316: <https://leetcode.com/problems/remove-duplicate-letters/>

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution1081_SmallestSubsequenceOfDistinctCharacters_Approach1.java`](./Solution1081_SmallestSubsequenceOfDistinctCharacters_Approach1.java)

```java
import java.util.*;

public class Solution1081_SmallestSubsequenceOfDistinctCharacters_Approach1 {

    public String smallestSubsequence(String s) {
        boolean[] vis = new boolean[26];
        int[] num = new int[26];
        for (int i = 0; i < s.length(); i++) {
            num[s.charAt(i) - 'a']++;
        }

        StringBuffer sb = new StringBuffer();
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            if (!vis[ch - 'a']) {
                while (sb.length() > 0 && sb.charAt(sb.length() - 1) > ch) {
                    if (num[sb.charAt(sb.length() - 1) - 'a'] > 0) {
                        vis[sb.charAt(sb.length() - 1) - 'a'] = false;
                        sb.deleteCharAt(sb.length() - 1);
                    } else {
                        break;
                    }
                }
                vis[ch - 'a'] = true;
                sb.append(ch);
            }
            num[ch - 'a'] -= 1;
        }
        return sb.toString();
    }
}
```

### 💡 Approach 2: Smallest Subsequence of Distinct Characters | Greedy | Monotonic Stack | Beats 100% — [`Solution1081_SmallestSubsequenceOfDistinctCharacters_Approach2.java`](./Solution1081_SmallestSubsequenceOfDistinctCharacters_Approach2.java)

#### 📝 Explanation

**Intuition**

To construct the $lexicographically~smallest~subsequence$, we prefer smaller characters to appear as early as possible.

A $monotonic~stack$ provides an efficient way to discard previously selected characters whenever a better choice becomes available.

---

Consider the string:

$$
\begin{aligned}
s=\texttt{“bcaacdcbc”}.
\end{aligned}
$$

We $test$ the every characters as we build the $stack$.

---
**For every character we encounter, there are only a few possible cases**

**Case 1**

The stack is $empty$:

<div align=center>

</div>

There is nothing to compare against, so we simply $push$ the $current~character$.

---

**Case 2**

The current character is $lexicographically~larger$ than the $top$  element of the stack.

<div align=center>

</div>

Keeping it keeps the lexicographical order $unchanged$, so we simply $push$ it onto the stack.

> We have to mark the character $presence$ in the stack using the $seen$ hashset every time we push.

---
**Case 3**

The current character is $lexicographically~smaller$ than the $top$ element of the stack.

<div align=center>

</div>

---
**Greedy Selection**

Since we want build the $smallest~subsequence$, we have to $greedily$  ensure that the smallest character appear as early as possible.

Thus, if the larger character $(top~element)$ will $appear$ later in the string:

- We can safely $pop$ this without losing this character from the $final~subsequence$.
<div align=center>

</div>

- Then, continue $comparing$ with the $new$ top element.

---
We must $repeat$ this until either:

- the stack becomes $empty$ $\textbf{(Case 1)},$
- the $top~element$ is lexicographically smaller,  $\textbf{(Case 2)}$
- or the $top~element$ does not appear again later.

Finally, we $push$ the current character.

<div align=center>

</div>

> Everytime we check a new character, we decrement its frequency.
If the character still has $freq > 0$, then there must be the same character that will appear later.

> If case $3$ is valid, we have to delete the character in the $seen$ hashset, and $pop()$ it from the main $stack$.

---
**Case 4**

The $current~character$ is already $seen$ in the stack.

<div align=center>

**...**

</div>

Since every distinct character must appear $exactly~once$:
- We conceptually $“ignore”$ this character.

> Simply check the $seen$ hashset to determine the existence of the current character.

---

The final state of the $stack$ becomes the resulting $final~subsequence$.

<div align=center>

</div>

---

**Time Complexity:** $O(n)$
**Space Complexity:** $O(1)$

**⇧⇧ UPVOTE**

_Explanation source: [original post](https://leetcode.com/problems/smallest-subsequence-of-distinct-characters/solutions/8406157/)_

```java
import java.util.*;

public class Solution1081_SmallestSubsequenceOfDistinctCharacters_Approach2 {
public:
    string smallestSubsequence(string s) {
        int freq[27] = {0};
        bitset<27> seen;
        string stack;

        for (auto& c : s)
            freq[c & 31]++;

        for (auto& c : s) {
            int x = c & 31;
            freq[x]--;

            if (seen.test(x))
                continue;

            while (stack.length() && stack.back() > c && freq[stack.back() & 31]) {
                seen.reset(stack.back() & 31);
                stack.pop_back();
            }

            stack.push_back(c);
            seen.set(x);
        }

        return stack;
    }
};
```

### 💡 Approach 3: greedy + monotonic stack | video solution available — [`Solution1081_SmallestSubsequenceOfDistinctCharacters_Approach3.java`](./Solution1081_SmallestSubsequenceOfDistinctCharacters_Approach3.java)

#### 📝 Explanation

**Intuition**

steps:
1.

2.

3. so basically whenever we get a new char, we check that can we remove the top char from the stack / answer
- so conditions for that are:
- top char > new char
- top char should exist later in string
- new char should not already exist in answer
4. if the new element is already in answer, we skip that char
5. else we remove the possible top char and then push the new char in stack
5. at the end whatever left to us in the stack is our answer. we have simulated stack using string.

_Explanation source: [original post](https://leetcode.com/problems/smallest-subsequence-of-distinct-characters/solutions/8406329/)_

```java
import java.util.*;

public class Solution1081_SmallestSubsequenceOfDistinctCharacters_Approach3 {
    public String smallestSubsequence(String s) {
        int[] last = new int[26];

        for (int i = 0; i < s.length(); i++)
            last[s.charAt(i) - 'a'] = i;

        boolean[] inStack = new boolean[26];
        StringBuilder st = new StringBuilder();

        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);

            if (inStack[ch - 'a'])
                continue;

            while (st.length() > 0 && st.charAt(st.length() - 1) > ch && last[st.charAt(st.length() - 1) - 'a'] > i) {
                inStack[st.charAt(st.length() - 1) - 'a'] = false;
                st.deleteCharAt(st.length() - 1);
            }

            st.append(ch);
            inStack[ch - 'a'] = true;
        }

        return st.toString();
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1081_SmallestSubsequenceOfDistinctCharacters_Approach1Test.java`](../../../../../../test/java/leetcode/stacks_queues/lc_1081_smallest_subsequence_of_distinct_characters/java/Solution1081_SmallestSubsequenceOfDistinctCharacters_Approach1Test.java)
- [`Solution1081_SmallestSubsequenceOfDistinctCharacters_Approach2Test.java`](../../../../../../test/java/leetcode/stacks_queues/lc_1081_smallest_subsequence_of_distinct_characters/java/Solution1081_SmallestSubsequenceOfDistinctCharacters_Approach2Test.java)
- [`Solution1081_SmallestSubsequenceOfDistinctCharacters_Approach3Test.java`](../../../../../../test/java/leetcode/stacks_queues/lc_1081_smallest_subsequence_of_distinct_characters/java/Solution1081_SmallestSubsequenceOfDistinctCharacters_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
