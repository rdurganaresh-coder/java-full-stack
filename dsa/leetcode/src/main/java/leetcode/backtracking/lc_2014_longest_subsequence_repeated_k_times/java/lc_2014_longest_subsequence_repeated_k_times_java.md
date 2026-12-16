<a id="top"></a>

[← Back to Backtracking](../../README.md)

<div align="center">

# 🧩 #2014 — Longest Subsequence Repeated k Times

### *Backtracking · Hash Table, Two Pointers, String, Backtracking, Counting, Enumeration*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2014** | 🔴 Hard | Hash Table, Two Pointers, String, Backtracking, Counting, Enumeration | [`Solution2014_LongestSubsequenceRepeatedKTimes_Approach1.java`](./Solution2014_LongestSubsequenceRepeatedKTimes_Approach1.java) · [`Solution2014_LongestSubsequenceRepeatedKTimes_Approach2.java`](./Solution2014_LongestSubsequenceRepeatedKTimes_Approach2.java) · [`Solution2014_LongestSubsequenceRepeatedKTimes_Approach3.java`](./Solution2014_LongestSubsequenceRepeatedKTimes_Approach3.java) | [Open Problem](https://leetcode.com/problems/longest-subsequence-repeated-k-times/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a string `s` of length `n`, and an integer `k`. You are tasked to find the **longest subsequence repeated** `k` times in string `s`.

A **subsequence** is a string that can be derived from another string by deleting some or no characters without changing the order of the remaining characters.

A subsequence `seq` is **repeated** `k` times in the string `s` if `seq * k` is a subsequence of `s`, where `seq * k` represents a string constructed by concatenating `seq` `k` times.

  * For example, `"bba"` is repeated `2` times in the string `"bababcba"`, because the string `"bbabba"`, constructed by concatenating `"bba"` `2` times, is a subsequence of the string `"**_b_** a** _bab_** c** _ba_** "`.



Return _the**longest subsequence repeated** _`k` _times in string_`s` _. If multiple such subsequences are found, return the**lexicographically largest** one. If there is no such subsequence, return an **empty** string_.

**Example 1:**

![example 1](./images/lc_2014_longest_subsequence_repeated_k_times_img1.png)
    
    
    **Input:** s = "letsleetcode", k = 2
    **Output:** "let"
    **Explanation:** There are two longest subsequences repeated 2 times: "let" and "ete".
    "let" is the lexicographically largest one.
    

**Example 2:**
    
    
    **Input:** s = "bb", k = 2
    **Output:** "b"
    **Explanation:** The longest subsequence repeated 2 times is "b".
    

**Example 3:**
    
    
    **Input:** s = "ab", k = 2
    **Output:** ""
    **Explanation:** There is no subsequence repeated 2 times. Empty string is returned.
    

**Constraints:**

  * `n == s.length`
  * `2 <= k <= 2000`
  * `2 <= n < min(2001, k * 8)`
  * `s` consists of lowercase English letters.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution2014_LongestSubsequenceRepeatedKTimes_Approach1.java`](./Solution2014_LongestSubsequenceRepeatedKTimes_Approach1.java)

```java
import java.util.*;

public class Solution2014_LongestSubsequenceRepeatedKTimes_Approach1 {

    public String longestSubsequenceRepeatedK(String s, int k) {
        int[] freq = new int[26];
        for (char ch : s.toCharArray()) {
            freq[ch - 'a']++;
        }
        List<Character> candidate = new ArrayList<>();
        for (int i = 25; i >= 0; i--) {
            if (freq[i] >= k) {
                candidate.add((char) ('a' + i));
            }
        }

        Queue<String> q = new LinkedList<>();
        for (char ch : candidate) {
            q.add(String.valueOf(ch));
        }
        String ans = "";
        while (!q.isEmpty()) {
            String curr = q.poll();
            if (curr.length() > ans.length()) {
                ans = curr;
            }
            // generate the next candidate string
            for (char ch : candidate) {
                String next = curr + ch;
                if (isKRepeatedSubsequence(s, next, k)) {
                    q.add(next);
                }
            }
        }

        return ans;
    }

    private boolean isKRepeatedSubsequence(String s, String t, int k) {
        int pos = 0, matched = 0;
        int m = t.length();
        for (char ch : s.toCharArray()) {
            if (ch == t.charAt(pos)) {
                pos++;
                if (pos == m) {
                    pos = 0;
                    matched++;
                    if (matched == k) {
                        return true;
                    }
                }
            }
        }
        return false;
    }
}
```

### 💡 Approach 2: Two Approach With Example walkthrough || Easy ||Optimal Approach || beats 100%||c++||python || java  — [`Solution2014_LongestSubsequenceRepeatedKTimes_Approach2.java`](./Solution2014_LongestSubsequenceRepeatedKTimes_Approach2.java)

#### 📝 Explanation

**📘 Longest Subsequence Repeated k Times**

**🔗 Problem Link**

[LeetCode – Longest Subsequence Repeated k Times](https://leetcode.com/problems/longest-subsequence-repeated-k-times/)

---

**🧩 Problem Statement**

You are given a string `s` of length `n`, and an integer `k`.
Your task is to find the **longest subsequence** repeated `k` times in string `s`.

A **subsequence** is a string that can be derived by deleting some (or no) characters without changing the relative order of the remaining characters.

A subsequence `seq` is considered repeated `k` times in `s` if the string formed by concatenating `seq` `k` times (i.e., `seq * k`) is a subsequence of `s`.

**🧠 Constraints**

- Return the **lexicographically largest** subsequence in case of a tie.
- If no such subsequence exists, return an empty string.

---

**🧪 Example**

**Input:**

**Output:**

**Explanation:**
Two subsequences `"let"` and `"ete"` can each be repeated twice in `s`.
`"let"` > `"ete"` lexicographically, so `"let"` is returned.

---

**💡 Approach 1: BFS (Breadth-First Search)**

**🔍 Explanation**

- We perform level-wise generation of possible subsequences using a queue.
- Start with an empty string and add characters 'a' to 'z' at each step.
- For each new string `next`, check if `next * k` is a valid subsequence of `s`.
- If yes, push it into the queue for further extension and update the current best answer.
- This guarantees the longest and lexicographically largest answer due to the BFS nature.

**✅  Code**

---
**🙌 Found this helpful?**

**Give it an upvote!**

 ---

**💡 Intuition**

- Perform **Breadth-First Search (BFS)** to explore all possible subsequences.
- Start with an empty string and try appending each character `'a'` to `'z'`.
- Check if `next * k` is a subsequence of `s`. If it is, push it into the queue for further exploration.
- Update the answer whenever a valid longer/lexicographically larger subsequence is found.

---
**💡 Approach 2: Optimized DFS + Frequency Pruning**

**🔍 Explanation**

- First, keep only characters that appear at least `k` times.
- Generate all combinations of length 1 to 7 using these characters.
- Sort in reverse lexicographical order so we get the largest valid string early.
- Check each one if `seq * k` is a valid subsequence of `s`.
- Return the first valid candidate.

**✅ Code**

**🔍 Explanation**

- We **filter** out characters that appear fewer than `k` times (since they can't form a valid repeated subsequence).
- We **generate all subsequences** of max length 7 (safe computationally).
- We sort all candidates in reverse lexicographic order and return the first one that is repeated `k` times.

---

**✅ Time Complexity**

- **BFS Approach:** Up to `O(26^L * N)` where `L` is the length of subsequence and `N` is the string length.
- **Optimized DFS:** Depends on valid characters (at most 7 levels deep) and is faster due to pruning.

---

**🏃 Final Notes**

- The **BFS solution** is simple and builds subsequences level by level.
- The **Optimized solution** leverages character frequency and lexicographic ordering for speed.
- For most test cases, Approach 2 is significantly faster while producing the same result.

**🙌 Found this helpful?**

**Give it an upvote!**

 ---

_Explanation source: [original post](https://leetcode.com/problems/longest-subsequence-repeated-k-times/solutions/6890642/)_

```java
import java.util.*;

public class Solution2014_LongestSubsequenceRepeatedKTimes_Approach2 {
    public boolean solve(String sub, String s, int k) {
        int i = 0, count = 0;
        for (char ch : s.toCharArray()) {
            if (ch == sub.charAt(i)) {
                i++;
                if (i == sub.length()) {
                    i = 0;
                    count++;
                    if (count == k) return true;
                }
            }
        }
        return false;
    }

    public String longestSubsequenceRepeatedK(String s, int k) {
        String ans = "";
        Queue<String> queue = new LinkedList<>();
        queue.add("");

        while (!queue.isEmpty()) {
            String curr = queue.poll();
            for (char ch = 'a'; ch <= 'z'; ch++) {
                String next = curr + ch;
                if (solve(next, s, k)) {
                    ans = next;
                    queue.add(next);
                }
            }
        }
        return ans;
    }
}
```

### 💡 Approach 3: Longest Subsequence Repeated k Times || Optimal Solution || Beats 100%  — [`Solution2014_LongestSubsequenceRepeatedKTimes_Approach3.java`](./Solution2014_LongestSubsequenceRepeatedKTimes_Approach3.java)

#### 📝 Explanation

$$\large{\large\textbf{Step by step approach:}}$$

the goak to find the **longest string `seq`** such that `seq * k` is a **subsequence** of `s`.

The idea is to **generate all valid subsequences** and check whether their $k$-times repetition still remains a subsequence of the input string `s`.

$$\textbf{1: Character Frequency Filtering}$$

- Count how many times each character appears in `s`.
- A character can only be part of a valid candidate if it appears at least `k` times.
- This is because to form `seq * k`, every character in `seq` needs to be matched `k` times in total.

$$\textbf{2: Initialize Candidates of Length 1:}$$

- From the filtered characters, build a list of single-character candidates.
- Each such character is already a valid subsequence of length 1 if it appears `≥ k` times.

$$\textbf{3: Incrementally Build Longer Subsequences:}$$

- Starting from length 2 up to 7:
    - For each candidate of length `L-1`, concatenate it with each character from the valid length-1 candidates.
    - This generates a set of new candidates of length `L`.
    - For each new candidate:
        - Validate whether repeating it `k` times still gives a subsequence of `s`.

$$\textbf{4: Validate Each Candidate Using Two-Pointer Scan}$$

- Implement a helper function `isRepeatedKTimes(source, pattern, k)`:
    - For each repetition, perform a **two-pointer scan** to see if the pattern can be matched inside `s`.
    - If this can be done `k` times, the candidate is valid.

$$\textbf{Step 5: Maintain Lexicographically Largest Valid Answer}$$

- Among all valid candidates, always keep track of the longest one.
- In case of tie in length, prefer the lexicographically larger one, as required.

---
**Length of 7?**

- The number of valid characters is limited $≤26$, and valid subsequences grow combinatorially.
- Since `k ≥ 2` and the total input length `n ≤ 2000`, the maximum length of a repeatable subsequence is bounded.
- Empirically and mathematically, subsequences longer than $7$ cannot pass the `k-times` check under constraints.

---

- Time complexity: $O(26^7⋅n)$
- Space complexity: $O(26^7)$

_Explanation source: [original post](https://leetcode.com/problems/longest-subsequence-repeated-k-times/solutions/6890015/)_

```java
import java.util.*;

public class Solution2014_LongestSubsequenceRepeatedKTimes_Approach3 {
    private boolean isRepeatedKTimes(char[] source, String pattern, int k) {
        char[] pat = pattern.toCharArray();
        int sourceLen = source.length;
        int patLen = pat.length;
        int idx = 0;

        while (k-- > 0) {
            int match = 0;
            while (idx < sourceLen && match < patLen) {
                if (source[idx] == pat[match]) match++;
                idx++;
            }
            if (match != patLen) return false;
        }
        return true;
    }
    
    public String longestSubsequenceRepeatedK(String s, int k) {
        char[] chars = s.toCharArray();
        int len = chars.length;

        int[] freq = new int[26];
        for (int i = 0; i < len; i++) {
            freq[chars[i] - 'a']++;
        }

        ArrayList<String>[] candidates = new ArrayList[8];
        candidates[1] = new ArrayList<>();
        String result = "";

        for (int i = 0; i < 26; i++) {
            if (freq[i] >= k) {
                String ch = "" + (char) ('a' + i);
                result = ch;
                candidates[1].add(ch);
            }
        }

        for (int length = 2; length < 8; length++) {
            candidates[length] = new ArrayList<>();
            for (String prefix : candidates[length - 1]) {
                for (String suffix : candidates[1]) {
                    String combo = prefix + suffix;
                    if (isRepeatedKTimes(chars, combo, k)) {
                        result = combo;
                        candidates[length].add(combo);
                    }
                }
            }
        }
        return result;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2014_LongestSubsequenceRepeatedKTimes_Approach1Test.java`](../../../../../../test/java/leetcode/backtracking/lc_2014_longest_subsequence_repeated_k_times/java/Solution2014_LongestSubsequenceRepeatedKTimes_Approach1Test.java)
- [`Solution2014_LongestSubsequenceRepeatedKTimes_Approach2Test.java`](../../../../../../test/java/leetcode/backtracking/lc_2014_longest_subsequence_repeated_k_times/java/Solution2014_LongestSubsequenceRepeatedKTimes_Approach2Test.java)
- [`Solution2014_LongestSubsequenceRepeatedKTimes_Approach3Test.java`](../../../../../../test/java/leetcode/backtracking/lc_2014_longest_subsequence_repeated_k_times/java/Solution2014_LongestSubsequenceRepeatedKTimes_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
