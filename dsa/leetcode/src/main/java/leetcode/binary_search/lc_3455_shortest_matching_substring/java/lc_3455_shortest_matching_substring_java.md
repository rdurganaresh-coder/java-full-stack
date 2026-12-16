<a id="top"></a>

[← Back to Binary Search](../../README.md)

<div align="center">

# 🧩 #3455 — Shortest Matching Substring

### *Binary Search · Two Pointers, String, Binary Search, String Matching*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3455** | 🔴 Hard | Two Pointers, String, Binary Search, String Matching | [`Solution3455_ShortestMatchingSubstring_Approach1.java`](./Solution3455_ShortestMatchingSubstring_Approach1.java) · [`Solution3455_ShortestMatchingSubstring_Approach2.java`](./Solution3455_ShortestMatchingSubstring_Approach2.java) · [`Solution3455_ShortestMatchingSubstring_Approach3.java`](./Solution3455_ShortestMatchingSubstring_Approach3.java) | [Open Problem](https://leetcode.com/problems/shortest-matching-substring/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a string `s` and a pattern string `p`, where `p` contains **exactly two** `'*'` characters.

The `'*'` in `p` matches any sequence of zero or more characters.

Return the length of the **shortest** substring in `s` that matches `p`. If there is no such substring, return -1.

**Note:** The empty substring is considered valid. 

**Example 1:**

**Input:** s = "abaacbaecebce", p = "ba*c*ce"

**Output:** 8

**Explanation:**

The shortest matching substring of `p` in `s` is `"_**ba**_ e _**c**_ eb _**ce**_ "`.

**Example 2:**

**Input:** s = "baccbaadbc", p = "cc*baa*adb"

**Output:** -1

**Explanation:**

There is no matching substring in `s`.

**Example 3:**

**Input:** s = "a", p = "**"

**Output:** 0

**Explanation:**

The empty substring is the shortest matching substring.

**Example 4:**

**Input:** s = "madlogic", p = "*adlogi*"

**Output:** 6

**Explanation:**

The shortest matching substring of `p` in `s` is `"**_adlogi_** "`.

**Constraints:**

  * `1 <= s.length <= 10^5`
  * `2 <= p.length <= 10^5`
  * `s` contains only lowercase English letters.
  * `p` contains only lowercase English letters and exactly two `'*'`.

---

## ☕ Java Solutions

### 💡 Approach 1: JAVA SOLUTION USING KMP AND 3 POINTER — [`Solution3455_ShortestMatchingSubstring_Approach1.java`](./Solution3455_ShortestMatchingSubstring_Approach1.java)

#### 📝 Explanation

If we know that the pattern always contains exactly two * characters, we can break it into three parts:

Prefix → The substring before the first *.
Middle → The substring between the first * and the second *.
Suffix → The substring after the second *.
After splitting the pattern into these three parts, we compute the LPS (Longest Prefix Suffix) array for each:

prefixLPS for the prefix,
middleLPS for the middle,
suffixLPS for the suffix.
Now, using these LPS arrays, we can efficiently search for the pattern in the text.
A simple way to do this is by maintaining a sequence, or we can use three pointers to track positions in the text for prefix, middle, and suffix.

Handling Edge Cases:
If at any point, a pointer exceeds the string length, it means the pattern cannot be found, so we return -1.
Otherwise, we continue checking for a valid sequence where prefix → middle → suffix appears in order.

_Explanation source: [original post](https://leetcode.com/problems/shortest-matching-substring/solutions/6428676/)_

```java
import java.util.*;

public class Solution3455_ShortestMatchingSubstring_Approach1 {

    public int shortestMatchingSubstring(String text, String pattern) {
        int textLength = text.length();
        int patternLength = pattern.length();
        if (patternLength == 2) {
            return 0;
        }

        List<Integer> starPositions = new ArrayList<>();
        for (int i = 0; i < patternLength; i++) {
            if (pattern.charAt(i) == '*') {
                starPositions.add(i);
            }
        }

        String prefix = pattern.substring(0, starPositions.get(0));
        String middle = pattern.substring(starPositions.get(0) + 1, starPositions.get(1));
        String suffix = pattern.substring(starPositions.get(1) + 1);

        int prefixLen = prefix.length();
        int middleLen = middle.length();
        int suffixLen = suffix.length();

        int[] prefixLPS = computeLPS(prefix + "#" + text);
        int[] middleLPS = computeLPS(middle + "#" + text);
        int[] suffixLPS = computeLPS(suffix + "#" + text);

        prefixLPS = Arrays.copyOfRange(prefixLPS, prefixLen + 1, prefixLPS.length);
        middleLPS = Arrays.copyOfRange(middleLPS, middleLen + 1, middleLPS.length);
        suffixLPS = Arrays.copyOfRange(suffixLPS, suffixLen + 1, suffixLPS.length);

        int minLength = Integer.MAX_VALUE;
        int i = 0, j = 0, k = 0;

        while (i + middleLen + suffixLen < textLength) {
            while (i < textLength && prefixLPS[i] != prefixLen)
                i++;
            if (i >= textLength)
                break;

            while (j < textLength && (j < i + middleLen || middleLPS[j] != middleLen))
                j++;
            if (j >= textLength)
                break;

            while (k < textLength && (k < j + suffixLen || suffixLPS[k] != suffixLen))
                k++;
            if (k >= textLength)
                break;

            minLength = Math.min(minLength, k - i + prefixLen);
            i++;
        }

        return minLength == Integer.MAX_VALUE ? -1 : minLength;
    }

    public int[] computeLPS(String pattern) {
        int m = pattern.length();
        int[] lps = new int[m];
        int maxlen = 0;
        int i = 1;
        while (i < m) {
            if (pattern.charAt(i) == pattern.charAt(maxlen)) {
                maxlen++;
                lps[i] = maxlen;
                i++;
            } else {
                if (maxlen > 0) {
                    maxlen = lps[maxlen - 1];
                } else {
                    lps[i] = 0;
                    i++;
                }
            }
        }
        return lps;
    }

}
```

### 💡 Approach 2: Shortest Matching Substring — [`Solution3455_ShortestMatchingSubstring_Approach2.java`](./Solution3455_ShortestMatchingSubstring_Approach2.java)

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

_Explanation source: [original post](https://leetcode.com/problems/shortest-matching-substring/solutions/8546925/)_

```java
import java.util.*;

public class Solution3455_ShortestMatchingSubstring_Approach2 {
    public int shortestMatchingSubstring(String s, String p) {
        int i1 = p.indexOf('*');
        int i2 = p.indexOf('*', i1 + 1);
        String a = p.substring(0, i1);
        String b = p.substring(i1 + 1, i2);
        String c = p.substring(i2 + 1);
        
        List<Integer> v1 = f(s, a);
        List<Integer> v2 = f(s, b);
        List<Integer> v3 = f(s, c);
        
        if (v1.isEmpty() || v2.isEmpty() || v3.isEmpty()) return -1;
        
        int r = Integer.MAX_VALUE;
        int p2 = 0, p3 = 0;
        
        for (int x : v1) {
            int e1 = x + a.length();
            while (p2 < v2.size() && v2.get(p2) < e1) p2++;
            if (p2 == v2.size()) break;
            
            int e2 = v2.get(p2) + b.length();
            while (p3 < v3.size() && v3.get(p3) < e2) p3++;
            if (p3 == v3.size()) break;
            
            int e3 = v3.get(p3) + c.length();
            if (e3 - x < r) {
                r = e3 - x;
            }
        }
        
        return r == Integer.MAX_VALUE ? -1 : r;
    }

    private List<Integer> f(String s, String p) {
        List<Integer> r = new ArrayList<>();
        if (p.isEmpty()) {
            for (int i = 0; i <= s.length(); i++) r.add(i);
            return r;
        }
        int m = p.length();
        int[] l = new int[m];
        int j = 0;
        for (int i = 1; i < m; i++) {
            while (j > 0 && p.charAt(i) != p.charAt(j)) j = l[j - 1];
            if (p.charAt(i) == p.charAt(j)) j++;
            l[i] = j;
        }
        j = 0;
        for (int i = 0; i < s.length(); i++) {
            while (j > 0 && s.charAt(i) != p.charAt(j)) j = l[j - 1];
            if (s.charAt(i) == p.charAt(j)) j++;
            if (j == m) {
                r.add(i - m + 1);
                j = l[j - 1];
            }
        }
        return r;
    }
}
```

### 💡 Approach 3: Beats 90%... Can work Dynamically with N number of * — [`Solution3455_ShortestMatchingSubstring_Approach3.java`](./Solution3455_ShortestMatchingSubstring_Approach3.java)

```java
import java.util.*;

public class Solution3455_ShortestMatchingSubstring_Approach3 {
    public int shortestMatchingSubstring(String str, String p) {
        char[] s = str.toCharArray();
        if (p.length() == 2) return 0;
        String[] temp = p.split("\\*");
        char[][] sub = new char[temp.length][];
        int size = 0;
        for (int i=0; i< temp.length; i++) {
            if (!temp[i].isEmpty()) {
                sub[size++] = temp[i].toCharArray();
            }
        }
        int[][] dp = new int[size][];
        for (int i=0; i<size; i++) {
            char[] curr = sub[i];
            dp[i] = new int[curr.length];
            for (int j=1; j<curr.length; j++) {
                int t = dp[i][j-1];
                while (t > 0 && curr[t] != curr[j]) {
                    t = dp[i][t - 1];
                }
                if (curr[t] == curr[j]) t++;
                dp[i][j] = t;
            }
        }
        int[][] pos = new int[size][s.length];
        int[] index = new int[size];
        int[] strIndex = new int[size];
        for(int i=0; i < s.length; i++) {
            for (int j=size-1; j>=0; j--) {
                if (j==0 || index[j-1] > 0) {
                    int t = strIndex[j];
                    while (t >0 && s[i] != sub[j][t]) {
                        t = dp[j][t-1];
                    }
                    if (s[i] == sub[j][t]) {
                        t++;
                    }
                    strIndex[j] = t;
                    if (strIndex[j] == sub[j].length) {
                        pos[j][index[j]++] = i-sub[j].length+1;
                        strIndex[j] = dp[j][strIndex[j]-1];
                    }
                }
            }
        }
        if (size == 1) return index[0]==0 ? -1 : sub[0].length;
        int result = Integer.MAX_VALUE;
        int[] curr = new int[size];
        for (int i=0; i<index[0]; i++) {
            result = Math.min(result, findResult(pos, index, size, curr, 1, sub, pos[0][i], pos[0][i]+sub[0].length));
            curr[0]++;
        }
        return result < Integer.MAX_VALUE ? result : -1;
    }
    
    private int findResult(int[][] pos, int[] index, int size, int[] curr, int currSize, char[][] sub, int start, int end) {
        if (size == currSize) {
            return end-start;
        }
        while (curr[currSize] < index[currSize] && pos[currSize][curr[currSize]] < pos[currSize-1][curr[currSize-1]] + sub[currSize-1].length) {
            curr[currSize]++;
        }
        if (curr[currSize] < index[currSize] && pos[currSize][curr[currSize]] >= pos[currSize-1][curr[currSize-1]] + sub[currSize-1].length) {
            return findResult(pos, index, size, curr, currSize+1, sub, start, pos[currSize][curr[currSize]] + sub[currSize].length);
        }
        return Integer.MAX_VALUE;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3455_ShortestMatchingSubstring_Approach1Test.java`](../../../../../../test/java/leetcode/binary_search/lc_3455_shortest_matching_substring/java/Solution3455_ShortestMatchingSubstring_Approach1Test.java)
- [`Solution3455_ShortestMatchingSubstring_Approach2Test.java`](../../../../../../test/java/leetcode/binary_search/lc_3455_shortest_matching_substring/java/Solution3455_ShortestMatchingSubstring_Approach2Test.java)
- [`Solution3455_ShortestMatchingSubstring_Approach3Test.java`](../../../../../../test/java/leetcode/binary_search/lc_3455_shortest_matching_substring/java/Solution3455_ShortestMatchingSubstring_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
