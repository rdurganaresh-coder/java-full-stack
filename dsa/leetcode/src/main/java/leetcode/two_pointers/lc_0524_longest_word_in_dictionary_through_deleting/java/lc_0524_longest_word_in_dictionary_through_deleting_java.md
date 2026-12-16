<a id="top"></a>

[← Back to Sliding Window & Two Pointers](../../README.md)

<div align="center">

# 🧩 #524 — Longest Word in Dictionary through Deleting

### *Sliding Window & Two Pointers · Array, Two Pointers, String, Sorting*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#524** | 🟡 Medium | Array, Two Pointers, String, Sorting | [`Solution0524_LongestWordInDictionaryThroughDeleting_Approach1.java`](./Solution0524_LongestWordInDictionaryThroughDeleting_Approach1.java) · [`Solution0524_LongestWordInDictionaryThroughDeleting_Approach2.java`](./Solution0524_LongestWordInDictionaryThroughDeleting_Approach2.java) · [`Solution0524_LongestWordInDictionaryThroughDeleting_Approach3.java`](./Solution0524_LongestWordInDictionaryThroughDeleting_Approach3.java) | [Open Problem](https://leetcode.com/problems/longest-word-in-dictionary-through-deleting/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given a string `s` and a string array `dictionary`, return _the longest string in the dictionary that can be formed by deleting some of the given string characters_. If there is more than one possible result, return the longest word with the smallest lexicographical order. If there is no possible result, return the empty string.

**Example 1:**
    
    
    **Input:** s = "abpcplea", dictionary = ["ale","apple","monkey","plea"]
    **Output:** "apple"
    

**Example 2:**
    
    
    **Input:** s = "abpcplea", dictionary = ["a","b","c"]
    **Output:** "a"
    

**Constraints:**

  * `1 <= s.length <= 1000`
  * `1 <= dictionary.length <= 1000`
  * `1 <= dictionary[i].length <= 1000`
  * `s` and `dictionary[i]` consist of lowercase English letters.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution0524_LongestWordInDictionaryThroughDeleting_Approach1.java`](./Solution0524_LongestWordInDictionaryThroughDeleting_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

---

**Idea**

To avoid having to sort the dictionary (**D**), we can just keep track of our best answer (**ans**), and skip any words that would be a worse answer than the current one.

Then, we can simply check each **word** to see if we can find the **char**\'s in **S** in order to make the **word**. We can use a string indexing function to good effect here, making sure to start each new **char** search from just after the position (**pos**) of the last **char** found.

If we fail to find a **char**, **break** to the next **word**. If we successfully reach the end of a **word**, we can **return** it. If we never find a valid **word** match, **return** an empty string.

---

**Implementation**

The code for all four languages is almost identical.

Java won\'t let you directly compare two strings with a greater/less than, so we can use **.compareTo()**.

Python can take advantage of the **for... else** syntax to streamline this process a bit (thanks, @[joseville](https://leetcode.com/joseville)).

---

**Javascript Code**

The best result for the code below is **80ms / 43.3MB** (beats 100% / 95%).

---

**Python Code**

The best result for the code below is **52ms / 16.6MB** (beats 100% / 96%).

---

**Java Code**

The best result for the code below is **6ms / 39.6MB** (beats 99% / 93%).

---

**C++ Code**

The best result for the code below is **44ms / 17.5MB** (beats 100% / 54%).
```c++
class Solution {
public:
    string findLongestWord(string S, vector<string>& D) {
        string ans = "";
        for (string word : D) {
            int a = word.length(), b = ans.length();
            if (a < b || (a == b && word > ans)) continue;
            int pos = -1;
            for (int i = 0; i < a; i++) {
                pos = S.find(word[i], pos + 1);
                if (pos == -1) break;
            }
            if (pos != -1) ans = word;
        }
        return ans;
    }
};

_Explanation source: [original post](https://leetcode.com/problems/longest-word-in-dictionary-through-deleting/solutions/1077841/)_

```java
import java.util.*;

public class Solution0524_LongestWordInDictionaryThroughDeleting_Approach1 {
    public String findLongestWord(String s, List < String > d) {
        HashSet < String > set = new HashSet < > (d);
        List < String > l = new ArrayList < > ();
        generate(s, "", 0, l);
        String max_str = "";
        for (String str: l) {
            if (set.contains(str))
                if (str.length() > max_str.length() || (str.length() == max_str.length() && str.compareTo(max_str) < 0))
                    max_str = str;
        }
        return max_str;
    }
    public void generate(String s, String str, int i, List < String > l) {
        if (i == s.length())
            l.add(str);
        else {
            generate(s, str + s.charAt(i), i + 1, l);
            generate(s, str, i + 1, l);
        }
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution0524_LongestWordInDictionaryThroughDeleting_Approach2.java`](./Solution0524_LongestWordInDictionaryThroughDeleting_Approach2.java)

```java
import java.util.*;

public class Solution0524_LongestWordInDictionaryThroughDeleting_Approach2 {
    public String findLongestWord(String s, List < String > d) {
        HashSet < String > set = new HashSet < > (d);
        List < String > l = new ArrayList < > ();
        for (int i = 0; i < (1 << s.length()); i++) {
            String t = "";
            for (int j = 0; j < s.length(); j++) {
                if (((i >> j) & 1) != 0)
                    t += s.charAt(j);
            }
            l.add(t);
        }
        String max_str = "";
        for (String str: l) {
            if (set.contains(str))
                if (str.length() > max_str.length() || (str.length() == max_str.length() && str.compareTo(max_str) < 0))
                    max_str = str;
        }
        return max_str;
    }
}
```

### 💡 Approach 3: Official Editorial #3 — [`Solution0524_LongestWordInDictionaryThroughDeleting_Approach3.java`](./Solution0524_LongestWordInDictionaryThroughDeleting_Approach3.java)

```java
import java.util.*;

public class Solution0524_LongestWordInDictionaryThroughDeleting_Approach3 {
    public boolean isSubsequence(String x, String y) {
        int j = 0;
        for (int i = 0; i < y.length() && j < x.length(); i++)
            if (x.charAt(j) == y.charAt(i))
                j++;
        return j == x.length();
    }
    public String findLongestWord(String s, List < String > d) {
        Collections.sort(d, new Comparator < String > () {
            public int compare(String s1, String s2) {
                return s2.length() != s1.length() ? s2.length() - s1.length() : s1.compareTo(s2);
            }
        });
        for (String str: d) {
            if (isSubsequence(str, s))
                return str;
        }
        return "";
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0524_LongestWordInDictionaryThroughDeleting_Approach1Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_0524_longest_word_in_dictionary_through_deleting/java/Solution0524_LongestWordInDictionaryThroughDeleting_Approach1Test.java)
- [`Solution0524_LongestWordInDictionaryThroughDeleting_Approach2Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_0524_longest_word_in_dictionary_through_deleting/java/Solution0524_LongestWordInDictionaryThroughDeleting_Approach2Test.java)
- [`Solution0524_LongestWordInDictionaryThroughDeleting_Approach3Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_0524_longest_word_in_dictionary_through_deleting/java/Solution0524_LongestWordInDictionaryThroughDeleting_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
