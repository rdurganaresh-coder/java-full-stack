<a id="top"></a>

[← Back to Strings](../../README.md)

<div align="center">

# 🧩 #2663 — Lexicographically Smallest Beautiful String

### *Strings · String, Greedy*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2663** | 🔴 Hard | String, Greedy | [`Solution2663_LexicographicallySmallestBeautifulString_Approach1.java`](./Solution2663_LexicographicallySmallestBeautifulString_Approach1.java) · [`Solution2663_LexicographicallySmallestBeautifulString_Approach2.java`](./Solution2663_LexicographicallySmallestBeautifulString_Approach2.java) | [Open Problem](https://leetcode.com/problems/lexicographically-smallest-beautiful-string/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

A string is **beautiful** if:

  * It consists of the first `k` letters of the English lowercase alphabet.
  * It does not contain any substring of length `2` or more which is a palindrome.



You are given a beautiful string `s` of length `n` and a positive integer `k`.

Return _the lexicographically smallest string of length_`n` _, which is larger than_`s` _and is**beautiful**_. If there is no such string, return an empty string.

A string `a` is lexicographically larger than a string `b` (of the same length) if in the first position where `a` and `b` differ, `a` has a character strictly larger than the corresponding character in `b`.

  * For example, `"abcd"` is lexicographically larger than `"abcc"` because the first position they differ is at the fourth character, and `d` is greater than `c`.



**Example 1:**
    
    
    **Input:** s = "abcz", k = 26
    **Output:** "abda"
    **Explanation:** The string "abda" is beautiful and lexicographically larger than the string "abcz".
    It can be proven that there is no string that is lexicographically larger than the string "abcz", beautiful, and lexicographically smaller than the string "abda".
    

**Example 2:**
    
    
    **Input:** s = "dc", k = 4
    **Output:** ""
    **Explanation:** It can be proven that there is no string that is lexicographically larger than the string "dc" and is beautiful.
    

**Constraints:**

  * `1 <= n == s.length <= 10^5`
  * `4 <= k <= 26`
  * `s` is a beautiful string.

---

## ☕ Java Solutions

### 💡 Approach 1:  Simple | Greedy | Right to Left Scan | Lexicographic Smallest Valid Suffix | Readable | Beats 96 — [`Solution2663_LexicographicallySmallestBeautifulString_Approach1.java`](./Solution2663_LexicographicallySmallestBeautifulString_Approach1.java)

#### 📝 Explanation

**Right to Left Scan | Greedy**

**Complexity**

- Time complexity: O(n)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O(n)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/lexicographically-smallest-beautiful-string/solutions/8632224/)_

```java
import java.util.*;

public class Solution2663_LexicographicallySmallestBeautifulString_Approach1 {
    public String smallestBeautifulString(String s, int k) {
        int n = s.length();
        char[] chars = s.toCharArray();

        for(int i =n-1; i >=0; i--) {
            for(char ch = (char)(chars[i] + 1); ch < ('a' + k); ch++) {
                if(i >=1 && ch == chars[i - 1]) continue;
                if(i >=2 && ch == chars[i - 2]) continue;

                chars[i] = ch;
                for(int j = i + 1; j <n; j++) { // greedily fill remaining pos.
                    for(char nxt = 'a'; nxt <('a' + k); nxt++) {
                        if(nxt != chars[j - 1] && (j < 2 || nxt != chars[j - 2])) {
                            chars[j] = nxt;
                            break;
                        }
                    }
                }

                return new String(chars); // done! bingo..
            }
        }
        return ""; // else ""
    }
}
```

### 💡 Approach 2: JAVA SOLUTION — [`Solution2663_LexicographicallySmallestBeautifulString_Approach2.java`](./Solution2663_LexicographicallySmallestBeautifulString_Approach2.java)

```java
import java.util.*;

public class Solution2663_LexicographicallySmallestBeautifulString_Approach2 {
    private char getNextValidChar(char start, char end, Set<Character> invalids){
        char ch = start;
        while(ch <= end){
            if(!invalids.contains(ch)) return ch;
            ch++;
        }
        return '$';
    }

    public String smallestBeautifulString(String s, int k) {
        int n = s.length();
        int i = n-1;
        char arr[] = s.toCharArray();
        while(i>=0){
            Set<Character> invalids = new HashSet<>();
            if(i-2>=0) invalids.add(s.charAt(i-2));
            if(i-1>=0) invalids.add(s.charAt(i-1));
            char start = (char)(s.charAt(i)+1);
            char end = (char)('a'+k-1);
            char nextValidChar = getNextValidChar(start,end,invalids) ;
            if(nextValidChar != '$'){
                arr[i] = nextValidChar;
                for(int j = i+1;j<s.length();j++){
                    SortedSet<Character> set = new TreeSet<>(Arrays.asList('a','b','c'));
                    if(j-2>=0) set.remove(arr[j-2]);
                    if(j-1>=0) set.remove(arr[j-1]);
                    arr[j] = set.first();
                }
                return new String(arr);
            }
            i--;
        }  
        return "";
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2663_LexicographicallySmallestBeautifulString_Approach1Test.java`](../../../../../../test/java/leetcode/strings/lc_2663_lexicographically_smallest_beautiful_string/java/Solution2663_LexicographicallySmallestBeautifulString_Approach1Test.java)
- [`Solution2663_LexicographicallySmallestBeautifulString_Approach2Test.java`](../../../../../../test/java/leetcode/strings/lc_2663_lexicographically_smallest_beautiful_string/java/Solution2663_LexicographicallySmallestBeautifulString_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
