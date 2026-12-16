<a id="top"></a>

[← Back to Sliding Window & Two Pointers](../../README.md)

<div align="center">

# 🧩 #3090 — Maximum Length Substring With Two Occurrences

### *Sliding Window & Two Pointers · Hash Table, String, Sliding Window*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3090** | 🟢 Easy | Hash Table, String, Sliding Window | [`Solution3090_MaximumLengthSubstringWithTwoOccurrences_Approach1.java`](./Solution3090_MaximumLengthSubstringWithTwoOccurrences_Approach1.java) · [`Solution3090_MaximumLengthSubstringWithTwoOccurrences_Approach2.java`](./Solution3090_MaximumLengthSubstringWithTwoOccurrences_Approach2.java) · [`Solution3090_MaximumLengthSubstringWithTwoOccurrences_Approach3.java`](./Solution3090_MaximumLengthSubstringWithTwoOccurrences_Approach3.java) | [Open Problem](https://leetcode.com/problems/maximum-length-substring-with-two-occurrences/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given a string `s`, return the **maximum** length of a substring such that it contains _at most two occurrences_ of each character. 

**Example 1:**

**Input:** s = "bcbbbcba"

**Output:** 4

**Explanation:**

The following substring has a length of 4 and contains at most two occurrences of each character: `"bcbb _bcba_ "`.

**Example 2:**

**Input:** s = "aaaa"

**Output:** 2

**Explanation:**

The following substring has a length of 2 and contains at most two occurrences of each character: `"_aa_ aa"`.

**Constraints:**

  * `2 <= s.length <= 100`
  * `s` consists only of lowercase English letters.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution3090_MaximumLengthSubstringWithTwoOccurrences_Approach1.java`](./Solution3090_MaximumLengthSubstringWithTwoOccurrences_Approach1.java)

```java
import java.util.*;

public class Solution3090_MaximumLengthSubstringWithTwoOccurrences_Approach1 {

    public int maximumLengthSubstring(String s) {
        int n = s.length();
        int res = 0;
        for (int left = 0; left < n; left++) {
            int[] count = new int[26];
            for (int right = left; right < n; right++) {
                int ch = s.charAt(right) - 'a';
                count[ch]++;
                if (count[ch] > 2) {
                    break;
                }
                res = Math.max(res, right - left + 1);
            }
        }
        return res;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution3090_MaximumLengthSubstringWithTwoOccurrences_Approach2.java`](./Solution3090_MaximumLengthSubstringWithTwoOccurrences_Approach2.java)

```java
import java.util.*;

public class Solution3090_MaximumLengthSubstringWithTwoOccurrences_Approach2 {

    public int maximumLengthSubstring(String s) {
        int[] count = new int[26];
        int left = 0;
        int res = 0;
        for (int right = 0; right < s.length(); right++) {
            int ch = s.charAt(right) - 'a';
            count[ch]++;
            while (count[ch] > 2) {
                int ch2 = s.charAt(left) - 'a';
                count[ch2]--;
                left++;
            }
            res = Math.max(res, right - left + 1);
        }
        return res;
    }
}
```

### 💡 Approach 3: Sliding Window | Freq. Array | Bit Manipulation | Beats 100% T&S — [`Solution3090_MaximumLengthSubstringWithTwoOccurrences_Approach3.java`](./Solution3090_MaximumLengthSubstringWithTwoOccurrences_Approach3.java)

#### 📝 Explanation

**Intuition**

>This problem is similar to <a href="https://leetcode.com/problems/length-of-longest-subarray-with-at-most-k-frequency/description/?envType=daily-question&envId=2026-08-12">2958. Length of Longest Subarray With at Most K Frequency</a>. In this case, $K=2$.

The goal is to find the $longest~substring$ where every character appears at most $twice$.

Let's consider a substring from index $l$ to $r$:

- To determine whether this substring is valid, we only need to count how many times each character appears.

{:align=center}

---

- As we extend $r$, the substring may become $invalid$ when some character appears more than $2\times$.

{:align=center}

---

- Instead of $restarting$ the loop, we can move $l$ forward and remove characters until the substring becomes $valid$ again.

{:align=center}

Essentially, we implement a standard $sliding~window$ approach.

---

**Algorithm**

Let the current window be

$$
\begin{aligned}
s[l\dots r].
\end{aligned}
$$

- We monitor the $frequency$ of every character inside the window.
>Ideally using a hashmap, but we can simply use $26-length$ array to keep track of each $letter$.
- After adding $s[r]$, suppose the frequency becomes $freq[s[r]]>2$:
  - Then, the window is no longer valid.
- We then move $l$ forward, decreasing the frequency of each removed character, until $$freq[s[r]]\le2.$$
- In this case, every character in the window appears at most $twice$:
  - Hence, the window $length=r-l+1$ is a valid candidate.

Finally, we take the $maximum$ of all valid window length.

---

**Standard Implementation**

---

**Space Optimization**

Since each character appears at most $twice$, only $2$ bits are needed to store the frequency of one character.

- For all $26$ lowercase letters, then $26\times2=52$ bits are enough.

---
Therefore, the entire $frequency~table$ can be stored inside a single $64$-bit integer.

- Each character is assigned $2$-bits:

{:align=center}

---
When the designated  $2-bit$ slot for a character become $11_2$ or $3_{10}$, the character appears $more~than~2\times$, so the sliding window becomes $invalid$.

- The left boundary is then moved forward while decreasing the corresponding frequency until the window becomes valid again.

- The sliding-window logic remains unchanged, meanwhile the space is is compressed from a $26$-element array into a single $64$-bit integer.

---

_Explanation source: [original post](https://leetcode.com/problems/maximum-length-substring-with-two-occurrences/solutions/8459632/)_

```java
import java.util.*;

public class Solution3090_MaximumLengthSubstringWithTwoOccurrences_Approach3 {
public:
    int maximumLengthSubstring(string s) {
        int res = 0;
        int fq[26] = {0};

        for (int l = 0, r = 0; r < s.length(); r++) {
            fq[(s[r] & 31) - 1]++;

            while (fq[(s[r] & 31) - 1] > 2)
                fq[(s[l++] & 31) - 1]--;

            res = max(res, r - l + 1);
        }

        return res;
    }
};
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3090_MaximumLengthSubstringWithTwoOccurrences_Approach1Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_3090_maximum_length_substring_with_two_occurrences/java/Solution3090_MaximumLengthSubstringWithTwoOccurrences_Approach1Test.java)
- [`Solution3090_MaximumLengthSubstringWithTwoOccurrences_Approach2Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_3090_maximum_length_substring_with_two_occurrences/java/Solution3090_MaximumLengthSubstringWithTwoOccurrences_Approach2Test.java)
- [`Solution3090_MaximumLengthSubstringWithTwoOccurrences_Approach3Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_3090_maximum_length_substring_with_two_occurrences/java/Solution3090_MaximumLengthSubstringWithTwoOccurrences_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
