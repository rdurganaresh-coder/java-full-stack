<a id="top"></a>

[← Back to Strings](../../README.md)

<div align="center">

# 🧩 #791 — Custom Sort String

### *Strings · Hash Table, String, Sorting*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#791** | 🟡 Medium | Hash Table, String, Sorting | [`Solution0791_CustomSortString_Approach1.java`](./Solution0791_CustomSortString_Approach1.java) · [`Solution0791_CustomSortString_Approach2.java`](./Solution0791_CustomSortString_Approach2.java) · [`Solution0791_CustomSortString_Approach3.java`](./Solution0791_CustomSortString_Approach3.java) | [Open Problem](https://leetcode.com/problems/custom-sort-string/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given two strings `order` and `s`. All the characters of `order` are **unique** and were sorted in some custom order previously.

Permute the characters of `s` so that they match the order that `order` was sorted. More specifically, if a character `x` occurs before a character `y` in `order`, then `x` should occur before `y` in the permuted string.

Return _any permutation of_`s` _that satisfies this property_.

**Example 1:**

**Input:** order = "cba", s = "abcd" 

**Output:** "cbad" 

**Explanation:** `"a"`, `"b"`, `"c"` appear in order, so the order of `"a"`, `"b"`, `"c"` should be `"c"`, `"b"`, and `"a"`.

Since `"d"` does not appear in `order`, it can be at any position in the returned string. `"dcba"`, `"cdba"`, `"cbda"` are also valid outputs.

**Example 2:**

**Input:** order = "bcafg", s = "abcd" 

**Output:** "bcad" 

**Explanation:** The characters `"b"`, `"c"`, and `"a"` from `order` dictate the order for the characters in `s`. The character `"d"` in `s` does not appear in `order`, so its position is flexible.

Following the order of appearance in `order`, `"b"`, `"c"`, and `"a"` from `s` should be arranged as `"b"`, `"c"`, `"a"`. `"d"` can be placed at any position since it's not in order. The output `"bcad"` correctly follows this rule. Other arrangements like `"dbca"` or `"bcda"` would also be valid, as long as `"b"`, `"c"`, `"a"` maintain their order.

**Constraints:**

  * `1 <= order.length <= 26`
  * `1 <= s.length <= 200`
  * `order` and `s` consist of lowercase English letters.
  * All the characters of `order` are **unique**.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution0791_CustomSortString_Approach1.java`](./Solution0791_CustomSortString_Approach1.java)

```java
import java.util.*;

public class Solution0791_CustomSortString_Approach1 {
    public String customSortString(String order, String s) {
        // Create char array for editing
        int N = s.length();
        Character[] result = new Character[N];
        for (int i = 0; i < N; i++) {
            result[i] = s.charAt(i);
        }

        // Define the custom comparator
        Arrays.sort(result, (c1, c2) -> {
            // The index of the character in order determines the value to be sorted by
            return order.indexOf(c1) - order.indexOf(c2);
        });

        // Return the result
        String resultString = "";
        for (Character c: result) {
            resultString += c;
        }
        return resultString;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution0791_CustomSortString_Approach2.java`](./Solution0791_CustomSortString_Approach2.java)

```java
import java.util.*;

public class Solution0791_CustomSortString_Approach2 {
    public String customSortString(String order, String s) {
        // Create a frequency table
        Map<Character, Integer> freq = new HashMap<>();

        // Initialize frequencies of letters
        // freq[c] = frequency of char c in s
        int N = s.length();
        for (int i = 0; i < N; i++) {
            char letter = s.charAt(i);
            freq.put(letter, freq.getOrDefault(letter, 0) + 1);
        }

        // Iterate order string to append to result
        int K = order.length();
        StringBuilder result = new StringBuilder();
        for (int i = 0; i < K; i++) {
            char letter = order.charAt(i);
            while (freq.getOrDefault(letter, 0) > 0) {
                result.append(letter);
                freq.put(letter, freq.get(letter) - 1);
            }
        }

        // Iterate through freq and append remaining letters
        // This is necessary because some letters may not appear in `order`
        for (char letter : freq.keySet()) {
            int count = freq.get(letter);
            while (count > 0) {
                result.append(letter);
                count--;
            }
        }

        // Return the result
        return result.toString();
    }
}
```

### 💡 Approach 3: Simple and easy to understand java solution using HashMap — [`Solution0791_CustomSortString_Approach3.java`](./Solution0791_CustomSortString_Approach3.java)

#### 📝 Explanation

**Intuition and Approach**

- Keep the character and frequency count from s string to a Map

- Iterate on `order` string, and add each char in order, with total frequency and update the freq = 0

- Afterwords, Iterate `s` string, and append all chars for which frequency > 0

**Complexity**

- Time complexity: O(n)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O(n)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/custom-sort-string/solutions/4208761/)_

```java
import java.util.*;

public class Solution0791_CustomSortString_Approach3 {
    public String customSortString(String order, String s) {
        // Step 1: Count frequency of each character in string s
        Map<Character, Integer> map = new HashMap<>() ;
        
        for(char c: s.toCharArray()){
            map.put(c, map.getOrDefault(c, 0) + 1);
        }
        
        StringBuilder sb = new StringBuilder();

        // Step 2: Append characters in the order specified by 'order'
        for (char o : order.toCharArray()) {
            if (map.containsKey(o)) {
                int count = map.get(o);
                while (count > 0) {
                    sb.append(o);
                    count--;
                }
                // Mark character as processed
                map.put(o, 0); 
            }
        }
        
        // Step 3: Append any remaining characters that were not in 'order'
        for (char c : s.toCharArray()) {
            if (map.get(c) > 0) {
                sb.append(c);
            }
        }
        
        return sb.toString();
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0791_CustomSortString_Approach1Test.java`](../../../../../../test/java/leetcode/strings/lc_0791_custom_sort_string/java/Solution0791_CustomSortString_Approach1Test.java)
- [`Solution0791_CustomSortString_Approach2Test.java`](../../../../../../test/java/leetcode/strings/lc_0791_custom_sort_string/java/Solution0791_CustomSortString_Approach2Test.java)
- [`Solution0791_CustomSortString_Approach3Test.java`](../../../../../../test/java/leetcode/strings/lc_0791_custom_sort_string/java/Solution0791_CustomSortString_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
