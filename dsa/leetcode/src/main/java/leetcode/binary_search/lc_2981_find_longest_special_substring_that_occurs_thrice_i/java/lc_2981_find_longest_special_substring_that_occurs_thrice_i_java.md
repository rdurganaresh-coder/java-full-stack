<a id="top"></a>

[← Back to Binary Search](../../README.md)

<div align="center">

# 🧩 #2981 — Find Longest Special Substring That Occurs Thrice I

### *Binary Search · Hash Table, String, Binary Search, Sliding Window, Counting*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2981** | 🟡 Medium | Hash Table, String, Binary Search, Sliding Window, Counting | [`Solution2981_FindLongestSpecialSubstringThatOccursThriceI_Approach1.java`](./Solution2981_FindLongestSpecialSubstringThatOccursThriceI_Approach1.java) · [`Solution2981_FindLongestSpecialSubstringThatOccursThriceI_Approach2.java`](./Solution2981_FindLongestSpecialSubstringThatOccursThriceI_Approach2.java) | [Open Problem](https://leetcode.com/problems/find-longest-special-substring-that-occurs-thrice-i/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a string `s` that consists of lowercase English letters.

A string is called **special** if it is made up of only a single character. For example, the string `"abc"` is not special, whereas the strings `"ddd"`, `"zz"`, and `"f"` are special.

Return _the length of the**longest special substring** of _`s` _which occurs**at least thrice**_ , _or_`-1` _if no special substring occurs at least thrice_.

A **substring** is a contiguous **non-empty** sequence of characters within a string.

**Example 1:**
    
    
    **Input:** s = "aaaa"
    **Output:** 2
    **Explanation:** The longest special substring which occurs thrice is "aa": substrings "_**aa**_ aa", "a _**aa**_ a", and "aa _**aa**_ ".
    It can be shown that the maximum length achievable is 2.
    

**Example 2:**
    
    
    **Input:** s = "abcdef"
    **Output:** -1
    **Explanation:** There exists no special substring which occurs at least thrice. Hence return -1.
    

**Example 3:**
    
    
    **Input:** s = "abcaba"
    **Output:** 1
    **Explanation:** The longest special substring which occurs thrice is "a": substrings "_**a**_ bcaba", "abc _**a**_ ba", and "abcab _**a**_ ".
    It can be shown that the maximum length achievable is 1.
    

**Constraints:**

  * `3 <= s.length <= 50`
  * `s` consists of only lowercase English letters.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution2981_FindLongestSpecialSubstringThatOccursThriceI_Approach1.java`](./Solution2981_FindLongestSpecialSubstringThatOccursThriceI_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**PLEASE UPVOTE IF IT HELPED**

---

**Approaches**

(Also explained in the code)

1. **Map Structure:** Uses a `map<pair<char, int>, int>` to store the count of character sequences along with their lengths.
1. **Iterating through String:** Iterates through the string to count the length of each character sequence.
1. **Storing Counts:** Stores the count of each character sequence along with its length in the map.
1. **Finding Maximum Length:** Traverses the map and finds the maximum length of sequences that appear at least three times.
1. **Return Value:** Returns the maximum length of the sequence that appears at least three times, else returns -1.

**Complexity**

- Time complexity:
   $$O(n^2)$$

- Space complexity:
   $$O(n^2)$$

**PLEASE UPVOTE IF IT HELPED**

---
---

---

_Explanation source: [original post](https://leetcode.com/problems/find-longest-special-substring-that-occurs-thrice-i/solutions/4481194/)_

```java
import java.util.*;

public class Solution2981_FindLongestSpecialSubstringThatOccursThriceI_Approach1 {

    public int maximumLength(String s) {
        // Create a HashMap to store the count of all substrings
        HashMap<String, Integer> count = new HashMap<>();

        // Iterate through the string to create substrings
        for (int start = 0; start < s.length(); start++) {
            StringBuilder currString = new StringBuilder();

            for (int end = start; end < s.length(); end++) {
                // If the string is empty, or the current character is equal to
                // the previously added character, then add it to the HashMap.
                // Otherwise, break the iteration.
                if (
                    currString.length() == 0 ||
                    currString.charAt(currString.length() - 1) == s.charAt(end)
                ) {
                    currString.append(s.charAt(end)); // Use append instead of concatenation
                    count.put(
                        currString.toString(),
                        count.getOrDefault(currString.toString(), 0) + 1
                    );
                } else {
                    break;
                }
            }
        }

        // Create a variable ans to store the longest length of substring with
        // frequency at least 3.
        int ans = 0;
        for (String str : count.keySet()) {
            if (count.get(str) >= 3 && str.length() > ans) ans = str.length();
        }

        if (ans == 0) return -1;
        return ans;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution2981_FindLongestSpecialSubstringThatOccursThriceI_Approach2.java`](./Solution2981_FindLongestSpecialSubstringThatOccursThriceI_Approach2.java)

```java
import java.util.*;

public class Solution2981_FindLongestSpecialSubstringThatOccursThriceI_Approach2 {

    public int maximumLength(String s) {
        // Create a map to store the count of all substrings
        Map<Pair<Character, Integer>, Integer> count = new HashMap<>();
        int substringLength = 0;

        for (int start = 0; start < s.length(); start++) {
            char character = s.charAt(start);
            substringLength = 0;

            for (int end = start; end < s.length(); end++) {
                // If the current character matches the initial character, increment the count
                if (character == s.charAt(end)) {
                    substringLength++;
                    Pair<Character, Integer> key = new Pair<>(
                        character,
                        substringLength
                    );
                    count.put(key, count.getOrDefault(key, 0) + 1);
                } else {
                    break;
                }
            }
        }

        // Variable to store the longest substring length with frequency at least 3
        int ans = -1;
        for (Map.Entry<
            Pair<Character, Integer>,
            Integer
        > entry : count.entrySet()) {
            int length = entry.getKey().getValue();
            if (entry.getValue() >= 3 && length > ans) {
                ans = length;
            }
        }

        return ans;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2981_FindLongestSpecialSubstringThatOccursThriceI_Approach1Test.java`](../../../../../../test/java/leetcode/binary_search/lc_2981_find_longest_special_substring_that_occurs_thrice_i/java/Solution2981_FindLongestSpecialSubstringThatOccursThriceI_Approach1Test.java)
- [`Solution2981_FindLongestSpecialSubstringThatOccursThriceI_Approach2Test.java`](../../../../../../test/java/leetcode/binary_search/lc_2981_find_longest_special_substring_that_occurs_thrice_i/java/Solution2981_FindLongestSpecialSubstringThatOccursThriceI_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
