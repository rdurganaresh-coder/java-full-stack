<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #1930 — Unique Length-3 Palindromic Subsequences

### *Bit Manipulation & Math · Hash Table, String, Bit Manipulation, Prefix Sum*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1930** | 🟡 Medium | Hash Table, String, Bit Manipulation, Prefix Sum | [`Solution1930_UniqueLength3PalindromicSubsequences_Approach1.java`](./Solution1930_UniqueLength3PalindromicSubsequences_Approach1.java) · [`Solution1930_UniqueLength3PalindromicSubsequences_Approach2.java`](./Solution1930_UniqueLength3PalindromicSubsequences_Approach2.java) · [`Solution1930_UniqueLength3PalindromicSubsequences_Approach3.java`](./Solution1930_UniqueLength3PalindromicSubsequences_Approach3.java) | [Open Problem](https://leetcode.com/problems/unique-length-3-palindromic-subsequences/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given a string `s`, return _the number of**unique palindromes of length three** that are a **subsequence** of _`s`.

Note that even if there are multiple ways to obtain the same subsequence, it is still only counted **once**.

A **palindrome** is a string that reads the same forwards and backwards.

A **subsequence** of a string is a new string generated from the original string with some characters (can be none) deleted without changing the relative order of the remaining characters.

  * For example, `"ace"` is a subsequence of `"_a_ b _c_ d _e_ "`.



**Example 1:**
    
    
    **Input:** s = "aabca"
    **Output:** 3
    **Explanation:** The 3 palindromic subsequences of length 3 are:
    - "aba" (subsequence of "_a_ a _b_ c _a_ ")
    - "aaa" (subsequence of "_aa_ bc _a_ ")
    - "aca" (subsequence of "_a_ ab _ca_ ")
    

**Example 2:**
    
    
    **Input:** s = "adc"
    **Output:** 0
    **Explanation:** There are no palindromic subsequences of length 3 in "adc".
    

**Example 3:**
    
    
    **Input:** s = "bbcbaba"
    **Output:** 4
    **Explanation:** The 4 palindromic subsequences of length 3 are:
    - "bbb" (subsequence of "_bb_ c _b_ aba")
    - "bcb" (subsequence of "_b_ b _cb_ aba")
    - "bab" (subsequence of "_b_ bcb _ab_ a")
    - "aba" (subsequence of "bbcb _aba_ ")
    

**Constraints:**

  * `3 <= s.length <= 10^5`
  * `s` consists of only lowercase English letters.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution1930_UniqueLength3PalindromicSubsequences_Approach1.java`](./Solution1930_UniqueLength3PalindromicSubsequences_Approach1.java)

```java
import java.util.*;

public class Solution1930_UniqueLength3PalindromicSubsequences_Approach1 {
    public int countPalindromicSubsequence(String s) {
        Set<Character> letters = new HashSet();
        for (Character c: s.toCharArray()) {
            letters.add(c);
        }
        
        int ans = 0;
        for (Character letter : letters) {
            int i = -1;
            int j = 0;
            
            for (int k = 0; k < s.length(); k++) {
                if (s.charAt(k) == letter) {
                    if (i == -1) {
                        i = k;
                    }
                    
                    j = k;
                }
            }
            
            Set<Character> between = new HashSet();
            for (int k = i + 1; k < j; k++) {
                between.add(s.charAt(k));
            }
            
            ans += between.size();
        }
        
        return ans;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution1930_UniqueLength3PalindromicSubsequences_Approach2.java`](./Solution1930_UniqueLength3PalindromicSubsequences_Approach2.java)

```java
import java.util.*;

public class Solution1930_UniqueLength3PalindromicSubsequences_Approach2 {
    public int countPalindromicSubsequence(String s) {
        int[] first = new int[26];
        int[] last = new int[26];
        Arrays.fill(first, -1);
        Arrays.fill(last, -1);
        
        for (int i = 0; i < s.length(); i++) {
            int curr = s.charAt(i) - 'a';
            if (first[curr] == - 1) {
                first[curr] = i;
            }
            
            last[curr] = i;
        }
        
        int ans = 0;
        for (int i = 0; i < 26; i++) {
            if (first[i] == -1) {
                continue;
            }
            
            Set<Character> between = new HashSet();
            for (int j = first[i] + 1; j < last[i]; j++) {
                between.add(s.charAt(j));
            }
            
            ans += between.size();
        }
        
        return ans;
    }
}
```

### 💡 Approach 3: 【Video】Give me 8 minutes - How we think about a solution — [`Solution1930_UniqueLength3PalindromicSubsequences_Approach3.java`](./Solution1930_UniqueLength3PalindromicSubsequences_Approach3.java)

#### 📝 Explanation

**Intuition**

Find the same characters at the both sides.

---

**Solution Video**

\u203B Since I recorded that video last year, there might be parts that could be unclear. If you have any questions, feel free to leave a comment.

\u25A0 Timeline of the video

`0:00` Read the question of Unique Length-3 Palindromic Subsequences
`1:03` Explain a basic idea to solve Unique Length-3 Palindromic Subsequences
`4:48` Coding
`8:01` Summarize the algorithm of Unique Length-3 Palindromic Subsequences

**\u2B50\uFE0F\u2B50\uFE0F Don\'t forget to subscribe to my channel! \u2B50\uFE0F\u2B50\uFE0F**

My first goal is 10,000 (It\'s far from done \uD83D\uDE05)
Thank you for your support!

---

**Approach**

**How we think about a solution**

We know that we create strings which are length of `3`. So simply if we find the same characters at the both sides, we can create Unique Length-3 Palindromic Subsequences, because Length-3 palindrome has only one pattern.

For example

---

\u2B50\uFE0F Points

We will create and count this pattern.

Both sides of characters are the same.

---

**How can you create the strings?**

Let\'s say

Let\'s find the frist `a` from beginning and from the last.

Next, look at the characters between `a`.

Now we find `a` at the both sides. So if we can make each character unique between `a`, that means we can create Unique Length-3 Palindromic Subsequences.

In this case,

---

\u2B50\uFE0F Points

Iterate through input string from the beginning and from the last. Try to find the same characters at the both sides. Then we make each character unique between the same characters.

---

**How many times do you have to find the same characters at the both sides.**

The answer is number of unique characters in input string.

In this case, we should find `a`,`b`,`c`,`d` 4 times, because there is posibility that we can create Unique Length-3 Palindromic Subsequences with each unique character.

Let\'s see the rest of characters `b`,`c`,`d`

In the end, we found

Output should be total number of unique characters between specific characters at the both sides.

Easy! \uD83D\uDE04
Let\'s see a real algorithm.

---

**Algorithm Overview**

1. Initialization

2. Loop through unique characters

3. Find the first and last occurrence of the character

4. Check if there is a valid range

5. Count unique characters within the valid range

6. Return the result

**Detailed Explanation**

1. **Initialization**:

   - Initialize `res` to 0, which will store the final result.
   - Create a set `uniq` containing unique characters from the string `s`.

2. **Loop through unique characters**:

   - Iterate through each unique character in the set `uniq`.

3. **Find the first and last occurrence of the character**:

   - Use `find` to locate the first occurrence of the character `c`.
   - Use `rfind` to locate the last occurrence of the character `c`.

4. **Check if there is a valid range**:

   - Verify that the first occurrence index is less than the last occurrence index.

5. **Count unique characters within the valid range**:

   - If there is a valid range, calculate the length of the set of characters within the substring between `start+1` and `end` (excluding the character at `start`).
   - Add this length to the result.

6. **Return the result**:

   - After iterating through all unique characters, return the final result.

**Complexity**

- Time complexity: $$O(26 * (n+n+n))$$ \u2192 $$O(n)$$
3n is start, end, set in the for loop.

- Space complexity: $$O(26)$$ \u2192 $$O(1)$$
`uniq` variable has potentially 26 unique characters.

---

Thank you for reading my post.

\u25A0 Twitter
https://twitter.com/CodingNinjaAZ

**My next daily coding challenge post and video.**

post
https://leetcode.com/problems/maximum-element-after-decreasing-and-rearranging/solutions/4290299/video-give-me-5-minutes-how-we-think-about-a-solution/

video

\u25A0 Timeline of the video

`0:04` Explain a key point of the question
`0:19` Important condition
`0:56` Demonstrate how it works
`3:08` What if we have a lot of the same numbers in input array?
`4:10` Coding
`4:55` Time Complexity and Space Complexity

**My previous daily coding challenge post and video.**

post
https://leetcode.com/problems/sort-vowels-in-a-string/solutions/4285226/give-me-10-minutes-how-we-think-about-a-solution/

video

\u25A0 Timeline of the video

`0:04` Explain a key point of the question
`1:19` Demonstrate how it works
`3:09` Coding
`5:02` Time Complexity and Space Complexity

_Explanation source: [original post](https://leetcode.com/problems/unique-length-3-palindromic-subsequences/solutions/4285239/)_

```java
import java.util.*;

public class Solution1930_UniqueLength3PalindromicSubsequences_Approach3 {
    public int countPalindromicSubsequence(String s) {
        int res = 0;
        Set<Character> uniq = new HashSet<>();

        for (char c : s.toCharArray()) {
            uniq.add(c);
        }

        for (char c : uniq) {
            int start = s.indexOf(c);
            int end = s.lastIndexOf(c);

            if (start < end) {
                Set<Character> charSet = new HashSet<>();
                for (int i = start + 1; i < end; i++) {
                    charSet.add(s.charAt(i));
                }
                res += charSet.size();
            }
        }

        return res;        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1930_UniqueLength3PalindromicSubsequences_Approach1Test.java`](../../../../../../test/java/leetcode/math_bits/lc_1930_unique_length_3_palindromic_subsequences/java/Solution1930_UniqueLength3PalindromicSubsequences_Approach1Test.java)
- [`Solution1930_UniqueLength3PalindromicSubsequences_Approach2Test.java`](../../../../../../test/java/leetcode/math_bits/lc_1930_unique_length_3_palindromic_subsequences/java/Solution1930_UniqueLength3PalindromicSubsequences_Approach2Test.java)
- [`Solution1930_UniqueLength3PalindromicSubsequences_Approach3Test.java`](../../../../../../test/java/leetcode/math_bits/lc_1930_unique_length_3_palindromic_subsequences/java/Solution1930_UniqueLength3PalindromicSubsequences_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
