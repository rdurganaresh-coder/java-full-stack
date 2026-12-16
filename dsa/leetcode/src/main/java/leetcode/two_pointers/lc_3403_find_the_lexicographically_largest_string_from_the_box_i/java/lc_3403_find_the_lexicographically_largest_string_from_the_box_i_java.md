<a id="top"></a>

[← Back to Sliding Window & Two Pointers](../../README.md)

<div align="center">

# 🧩 #3403 — Find the Lexicographically Largest String From the Box I

### *Sliding Window & Two Pointers · Two Pointers, String, Enumeration*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3403** | 🟡 Medium | Two Pointers, String, Enumeration | [`Solution3403_FindTheLexicographicallyLargestStringFromTheBoxI_Approach1.java`](./Solution3403_FindTheLexicographicallyLargestStringFromTheBoxI_Approach1.java) · [`Solution3403_FindTheLexicographicallyLargestStringFromTheBoxI_Approach2.java`](./Solution3403_FindTheLexicographicallyLargestStringFromTheBoxI_Approach2.java) · [`Solution3403_FindTheLexicographicallyLargestStringFromTheBoxI_Approach3.java`](./Solution3403_FindTheLexicographicallyLargestStringFromTheBoxI_Approach3.java) | [Open Problem](https://leetcode.com/problems/find-the-lexicographically-largest-string-from-the-box-i/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a string `word`, and an integer `numFriends`.

Alice is organizing a game for her `numFriends` friends. There are multiple rounds in the game, where in each round:

  * `word` is split into `numFriends` **non-empty** strings, such that no previous round has had the **exact** same split.
  * All the split words are put into a box.



Find the lexicographically largest string from the box after all the rounds are finished.

**Example 1:**

**Input:** word = "dbca", numFriends = 2

**Output:** "dbc"

**Explanation:**

All possible splits are:

  * `"d"` and `"bca"`.
  * `"db"` and `"ca"`.
  * `"dbc"` and `"a"`.



**Example 2:**

**Input:** word = "gggg", numFriends = 4

**Output:** "g"

**Explanation:**

The only possible split is: `"g"`, `"g"`, `"g"`, and `"g"`.

**Constraints:**

  * `1 <= word.length <= 5 * 10^3`
  * `word` consists only of lowercase English letters.
  * `1 <= numFriends <= word.length`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution3403_FindTheLexicographicallyLargestStringFromTheBoxI_Approach1.java`](./Solution3403_FindTheLexicographicallyLargestStringFromTheBoxI_Approach1.java)

```java
import java.util.*;

public class Solution3403_FindTheLexicographicallyLargestStringFromTheBoxI_Approach1 {

    public String answerString(String word, int numFriends) {
        if (numFriends == 1) {
            return word;
        }
        int n = word.length();
        String res = "";
        for (int i = 0; i < n; i++) {
            String s = word.substring(i, Math.min(i + n - numFriends + 1, n));
            if (res.compareTo(s) <= 0) {
                res = s;
            }
        }
        return res;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution3403_FindTheLexicographicallyLargestStringFromTheBoxI_Approach2.java`](./Solution3403_FindTheLexicographicallyLargestStringFromTheBoxI_Approach2.java)

```java
import java.util.*;

public class Solution3403_FindTheLexicographicallyLargestStringFromTheBoxI_Approach2 {

    public String lastSubstring(String s) {
        int i = 0, j = 1, n = s.length();
        while (j < n) {
            int k = 0;
            while (j + k < n && s.charAt(i + k) == s.charAt(j + k)) {
                k++;
            }
            if (j + k < n && s.charAt(i + k) < s.charAt(j + k)) {
                int t = i;
                i = j;
                j = Math.max(j + 1, t + k + 1);
            } else {
                j = j + k + 1;
            }
        }
        return s.substring(i);
    }

    public String answerString(String word, int numFriends) {
        if (numFriends == 1) {
            return word;
        }
        String last = lastSubstring(word);
        int n = word.length(), m = last.length();
        return last.substring(0, Math.min(m, n - numFriends + 1));
    }
}
```

### 💡 Approach 3: The Bigger the Better |🚶‍♂️Example Walkthrough [C++/Python/Java] — [`Solution3403_FindTheLexicographicallyLargestStringFromTheBoxI_Approach3.java`](./Solution3403_FindTheLexicographicallyLargestStringFromTheBoxI_Approach3.java)

#### 📝 Explanation

**🚀 Approach**

- We need to find the **lexographically largest string** from `word` after splitting it into `numFriends` parts.
- Lexographically basically means **dictionary order**, so interpret words / strings and think of how they would be ordered in a dictionary.
- So for lexographically large strings let's look at some cases :
    - A string `bc` > `ab` as the left-most letter **"b"** occurs before **"a"** in dictionary.
    - A string `abc` < `abcd`, as the word **"abcd"** would appear after **"abc"** in the dictionary as it has an extra letter **"d"** at the end.
- What does this tell us? This tells us that we need to look for the maximum **length of words** allowed after the splits and compute accordingly.
- Now what should the length of the final string be?
- The string is basically being split into `numFriends` parts so the maximum possible length a substring can have after splitting the string into `numFriends` parts is `word.length() - numFriends + 1`.
- As we're looking for the **lexographically largest substring** so we can simply traverse through **all possible substrings** of the size `[1, word.length() - numFriends + 1]` and return the lexographically largest string out of these.
---
**🚶‍♂️Example Walkthrough**

- For `word = "abdef"` & `numFriends = 3`
- We here need to look for a substring of length in range from 1 to the maximum length allowed which is :

- Now the possible substrings from **"abdef"** of length 3 and ending suffixes are :
- **"abd"**, **"bde"** , **"def"**, **"ef"** & **"f"**
- The lexographically largest substring here is **"f"** so we simply return that as the result.
---
**💻 Implementation**

---

_Explanation source: [original post](https://leetcode.com/problems/find-the-lexicographically-largest-string-from-the-box-i/solutions/6808700/)_

```java
import java.util.*;

public class Solution3403_FindTheLexicographicallyLargestStringFromTheBoxI_Approach3 {
    public String answerString(String word, int numFriends) {
        if (numFriends == 1) return word;
        String res = "";
        int length = word.length() - numFriends + 1;
        for (int i = 0; i < word.length(); i++) {
            String temp;
            if (i + length <= word.length())
                temp = word.substring(i, i + length);
            else
                temp = word.substring(i);
            if (temp.compareTo(res) > 0)
                res = temp;
        }
        return res;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3403_FindTheLexicographicallyLargestStringFromTheBoxI_Approach1Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_3403_find_the_lexicographically_largest_string_from_the_box_i/java/Solution3403_FindTheLexicographicallyLargestStringFromTheBoxI_Approach1Test.java)
- [`Solution3403_FindTheLexicographicallyLargestStringFromTheBoxI_Approach2Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_3403_find_the_lexicographically_largest_string_from_the_box_i/java/Solution3403_FindTheLexicographicallyLargestStringFromTheBoxI_Approach2Test.java)
- [`Solution3403_FindTheLexicographicallyLargestStringFromTheBoxI_Approach3Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_3403_find_the_lexicographically_largest_string_from_the_box_i/java/Solution3403_FindTheLexicographicallyLargestStringFromTheBoxI_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
