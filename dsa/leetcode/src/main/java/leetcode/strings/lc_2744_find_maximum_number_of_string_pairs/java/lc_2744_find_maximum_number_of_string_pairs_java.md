<a id="top"></a>

[← Back to Strings](../../README.md)

<div align="center">

# 🧩 #2744 — Find Maximum Number of String Pairs

### *Strings · Array, Hash Table, String, Simulation*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2744** | 🟢 Easy | Array, Hash Table, String, Simulation | [`Solution2744_FindMaximumNumberOfStringPairs.java`](./Solution2744_FindMaximumNumberOfStringPairs.java) | [Open Problem](https://leetcode.com/problems/find-maximum-number-of-string-pairs/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a **0-indexed** array `words` consisting of **distinct** strings.

The string `words[i]` can be paired with the string `words[j]` if:

  * The string `words[i]` is equal to the reversed string of `words[j]`.
  * `0 <= i < j < words.length`.



Return _the**maximum** number of pairs that can be formed from the array _`words` _._

Note that each string can belong in **at most one** pair.

**Example 1:**
    
    
    **Input:** words = ["cd","ac","dc","ca","zz"]
    **Output:** 2
    **Explanation:** In this example, we can form 2 pair of strings in the following way:
    - We pair the 0^th string with the 2^nd string, as the reversed string of word[0] is "dc" and is equal to words[2].
    - We pair the 1^st string with the 3^rd string, as the reversed string of word[1] is "ca" and is equal to words[3].
    It can be proven that 2 is the maximum number of pairs that can be formed.

**Example 2:**
    
    
    **Input:** words = ["ab","ba","cc"]
    **Output:** 1
    **Explanation:** In this example, we can form 1 pair of strings in the following way:
    - We pair the 0^th string with the 1^st string, as the reversed string of words[1] is "ab" and is equal to words[0].
    It can be proven that 1 is the maximum number of pairs that can be formed.
    

**Example 3:**
    
    
    **Input:** words = ["aa","ab"]
    **Output:** 0
    **Explanation:** In this example, we are unable to form any pair of strings.
    

**Constraints:**

  * `1 <= words.length <= 50`
  * `words[i].length == 2`
  * `words` consists of distinct strings.
  * `words[i]` contains only lowercase English letters.

---

## ☕ Java Solutions

### 💡 Approach 1: 100% beat in java very easy code for beginners 😊. — [`Solution2744_FindMaximumNumberOfStringPairs.java`](./Solution2744_FindMaximumNumberOfStringPairs.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Intuition**

Upon reading the problem, it\'s apparent that we need to pair strings that are the reverse of each other. The first instinct is to use a data structure that allows quick lookups to check for the existence of a reversed word. A Python dictionary fits this need perfectly.

**Approach**

We\'ll start by initializing an empty dictionary and a counter variable to track the number of pairs. Next, we iterate through each word in the list. For each word, we generate its reversed counterpart and check if this reversed word is in the dictionary. If it is, we increment our counter and remove the reversed word from the dictionary, effectively forming a pair. If not, we add the original word to the dictionary. This process continues until we\'ve iterated through all the words. Finally, we return the counter as the result, which is the maximum number of pairs we can form.

**Complexity**

- Time complexity: The time complexity is \\(O(n)\\) where \\(n\\) is the length of the input list. This is because we\'re iterating through the list once.

- Space complexity: The space complexity is also \\(O(n)\\) in the worst-case scenario where no words can be paired and all words end up in the dictionary.

In the code, we\'ve used Python\'s string slicing feature to reverse the string and dictionary\'s quick lookup feature to find the reversed string. This solution thus efficiently solves the problem.

_Explanation source: [original post](https://leetcode.com/problems/find-maximum-number-of-string-pairs/solutions/3816585/)_

```java
import java.util.*;

public class Solution2744_FindMaximumNumberOfStringPairs {
    public int maximumNumberOfStringPairs(String[] words) {
        int ans = 0;

        for (int i = 0; i < words.length - 1; i++) {
            for (int j = i + 1; j < words.length; j++) {
                // Check if words are identical or if they are pairs that are reversals of each other
                if ( words[i] == words[j] || (words[i].charAt(0) ==  words[j].charAt(1) && words[i].charAt(1) ==  words[j].charAt(0) ) ) {
                    ans++;
                }
            }
        }

        return ans;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2744_FindMaximumNumberOfStringPairsTest.java`](../../../../../../test/java/leetcode/strings/lc_2744_find_maximum_number_of_string_pairs/java/Solution2744_FindMaximumNumberOfStringPairsTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
