<a id="top"></a>

[← Back to Sliding Window & Two Pointers](../../README.md)

<div align="center">

# 🧩 #395 — Longest Substring with At Least K Repeating Characters

### *Sliding Window & Two Pointers · Hash Table, String, Divide and Conquer, Sliding Window*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#395** | 🟡 Medium | Hash Table, String, Divide and Conquer, Sliding Window | [`Solution0395_LongestSubstringWithAtLeastKRepeatingCharacters_Approach1.java`](./Solution0395_LongestSubstringWithAtLeastKRepeatingCharacters_Approach1.java) · [`Solution0395_LongestSubstringWithAtLeastKRepeatingCharacters_Approach2.java`](./Solution0395_LongestSubstringWithAtLeastKRepeatingCharacters_Approach2.java) · [`Solution0395_LongestSubstringWithAtLeastKRepeatingCharacters_Approach3.java`](./Solution0395_LongestSubstringWithAtLeastKRepeatingCharacters_Approach3.java) | [Open Problem](https://leetcode.com/problems/longest-substring-with-at-least-k-repeating-characters/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given a string `s` and an integer `k`, return _the length of the longest substring of_ `s` _such that the frequency of each character in this substring is greater than or equal to_ `k`.

if no such substring exists, return 0.

**Example 1:**
    
    
    **Input:** s = "aaabb", k = 3
    **Output:** 3
    **Explanation:** The longest substring is "aaa", as 'a' is repeated 3 times.
    

**Example 2:**
    
    
    **Input:** s = "ababbc", k = 2
    **Output:** 5
    **Explanation:** The longest substring is "ababb", as 'a' is repeated 2 times and 'b' is repeated 3 times.
    

**Constraints:**

  * `1 <= s.length <= 10^4`
  * `s` consists of only lowercase English letters.
  * `1 <= k <= 10^5`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution0395_LongestSubstringWithAtLeastKRepeatingCharacters_Approach1.java`](./Solution0395_LongestSubstringWithAtLeastKRepeatingCharacters_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

In each step, just find the infrequent elements (show less than k times) as splits since any of these infrequent elements couldn't be any part of the substring we want.

_Explanation source: [original post](https://leetcode.com/problems/longest-substring-with-at-least-k-repeating-characters/solutions/87738/)_

```java
import java.util.*;

public class Solution0395_LongestSubstringWithAtLeastKRepeatingCharacters_Approach1 {
    public int longestSubstring(String s, int k) {
        if (s == null || s.isEmpty() || k > s.length()) {
            return 0;
        }
        int[] countMap = new int[26];
        int n = s.length();
        int result = 0;
        for (int start = 0; start < n; start++) {
            // reset the count map
            Arrays.fill(countMap, 0);
            for (int end = start; end < n; end++) {
                countMap[s.charAt(end) - 'a']++;
                if (isValid(s, start, end, k, countMap)) {
                    result = Math.max(result, end - start + 1);
                }
            }
        }
        return result;
    }

    private boolean isValid(String s, int start, int end, int k, int[] countMap) {
        int countLetters = 0, countAtLeastK = 0;
        for (int freq : countMap) {
            if (freq > 0) countLetters++;
            if (freq >= k) countAtLeastK++;
        }
        return countAtLeastK == countLetters;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution0395_LongestSubstringWithAtLeastKRepeatingCharacters_Approach2.java`](./Solution0395_LongestSubstringWithAtLeastKRepeatingCharacters_Approach2.java)

```java
import java.util.*;

public class Solution0395_LongestSubstringWithAtLeastKRepeatingCharacters_Approach2 {
    public int longestSubstring(String s, int k) {
        return longestSubstringUtil(s, 0, s.length(), k);
    }

    int longestSubstringUtil(String s, int start, int end, int k) {
        if (end < k) return 0;
        int[] countMap = new int[26];
        // update the countMap with the count of each character
        for (int i = start; i < end; i++)
            countMap[s.charAt(i) - 'a']++;
        for (int mid = start; mid < end; mid++) {
            if (countMap[s.charAt(mid) - 'a'] >= k) continue;
            int midNext = mid + 1;
            while (midNext < end && countMap[s.charAt(midNext) - 'a'] < k) midNext++;
            return Math.max(longestSubstringUtil(s, start, mid, k),
                    longestSubstringUtil(s, midNext, end, k));
        }
        return (end - start);
    }
}
```

### 💡 Approach 3: Official Editorial #3 — [`Solution0395_LongestSubstringWithAtLeastKRepeatingCharacters_Approach3.java`](./Solution0395_LongestSubstringWithAtLeastKRepeatingCharacters_Approach3.java)

```java
import java.util.*;

public class Solution0395_LongestSubstringWithAtLeastKRepeatingCharacters_Approach3 {
    public int longestSubstring(String s, int k) {
        char[] str = s.toCharArray();
        int[] countMap = new int[26];
        int maxUnique = getMaxUniqueLetters(s);
        int result = 0;
        for (int currUnique = 1; currUnique <= maxUnique; currUnique++) {
            // reset countMap
            Arrays.fill(countMap, 0);
            int windowStart = 0, windowEnd = 0, idx = 0, unique = 0, countAtLeastK = 0;
            while (windowEnd < str.length) {
                // expand the sliding window
                if (unique <= currUnique) {
                    idx = str[windowEnd] - 'a';
                    if (countMap[idx] == 0) unique++;
                    countMap[idx]++;
                    if (countMap[idx] == k) countAtLeastK++;
                    windowEnd++;
                }
                // shrink the sliding window
                else {
                    idx = str[windowStart] - 'a';
                    if (countMap[idx] == k) countAtLeastK--;
                    countMap[idx]--;
                    if (countMap[idx] == 0) unique--;
                    windowStart++;
                }
                if (unique == currUnique && unique == countAtLeastK)
                    result = Math.max(windowEnd - windowStart, result);
            }
        }

        return result;
    }

    // get the maximum number of unique letters in the string s
    int getMaxUniqueLetters(String s) {
        boolean map[] = new boolean[26];
        int maxUnique = 0;
        for (int i = 0; i < s.length(); i++) {
            if (!map[s.charAt(i) - 'a']) {
                maxUnique++;
                map[s.charAt(i) - 'a'] = true;
            }
        }
        return maxUnique;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0395_LongestSubstringWithAtLeastKRepeatingCharacters_Approach1Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_0395_longest_substring_with_at_least_k_repeating_characters/java/Solution0395_LongestSubstringWithAtLeastKRepeatingCharacters_Approach1Test.java)
- [`Solution0395_LongestSubstringWithAtLeastKRepeatingCharacters_Approach2Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_0395_longest_substring_with_at_least_k_repeating_characters/java/Solution0395_LongestSubstringWithAtLeastKRepeatingCharacters_Approach2Test.java)
- [`Solution0395_LongestSubstringWithAtLeastKRepeatingCharacters_Approach3Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_0395_longest_substring_with_at_least_k_repeating_characters/java/Solution0395_LongestSubstringWithAtLeastKRepeatingCharacters_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
