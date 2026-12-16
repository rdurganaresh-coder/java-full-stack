<a id="top"></a>

[← Back to Strings](../../README.md)

<div align="center">

# 🧩 #966 — Vowel Spellchecker

### *Strings · Array, Hash Table, String*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#966** | 🟡 Medium | Array, Hash Table, String | [`Solution0966_VowelSpellchecker_Approach1.java`](./Solution0966_VowelSpellchecker_Approach1.java) · [`Solution0966_VowelSpellchecker_Approach2.java`](./Solution0966_VowelSpellchecker_Approach2.java) · [`Solution0966_VowelSpellchecker_Approach3.java`](./Solution0966_VowelSpellchecker_Approach3.java) | [Open Problem](https://leetcode.com/problems/vowel-spellchecker/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given a `wordlist`, we want to implement a spellchecker that converts a query word into a correct word.

For a given `query` word, the spell checker handles two categories of spelling mistakes:

  * Capitalization: If the query matches a word in the wordlist (**case-insensitive**), then the query word is returned with the same case as the case in the wordlist. 
    * Example: `wordlist = ["yellow"]`, `query = "YellOw"`: `correct = "yellow"`
    * Example: `wordlist = ["Yellow"]`, `query = "yellow"`: `correct = "Yellow"`
    * Example: `wordlist = ["yellow"]`, `query = "yellow"`: `correct = "yellow"`
  * Vowel Errors: If after replacing the vowels `('a', 'e', 'i', 'o', 'u')` of the query word with any vowel individually, it matches a word in the wordlist (**case-insensitive**), then the query word is returned with the same case as the match in the wordlist. 
    * Example: `wordlist = ["YellOw"]`, `query = "yollow"`: `correct = "YellOw"`
    * Example: `wordlist = ["YellOw"]`, `query = "yeellow"`: `correct = ""` (no match)
    * Example: `wordlist = ["YellOw"]`, `query = "yllw"`: `correct = ""` (no match)



In addition, the spell checker operates under the following precedence rules:

  * When the query exactly matches a word in the wordlist (**case-sensitive**), you should return the same word back.
  * When the query matches a word up to capitalization, you should return the first such match in the wordlist.
  * When the query matches a word up to vowel errors, you should return the first such match in the wordlist.
  * If the query has no matches in the wordlist, you should return the empty string.



Given some `queries`, return a list of words `answer`, where `answer[i]` is the correct word for `query = queries[i]`.

**Example 1:**
    
    
    **Input:** wordlist = ["KiTe","kite","hare","Hare"], queries = ["kite","Kite","KiTe","Hare","HARE","Hear","hear","keti","keet","keto"]
    **Output:** ["kite","KiTe","KiTe","Hare","hare","","","KiTe","","KiTe"]
    

**Example 2:**
    
    
    **Input:** wordlist = ["yellow"], queries = ["YellOw"]
    **Output:** ["yellow"]
    

**Constraints:**

  * `1 <= wordlist.length, queries.length <= 5000`
  * `1 <= wordlist[i].length, queries[i].length <= 7`
  * `wordlist[i]` and `queries[i]` consist only of only English letters.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution0966_VowelSpellchecker_Approach1.java`](./Solution0966_VowelSpellchecker_Approach1.java)

```java
import java.util.*;

public class Solution0966_VowelSpellchecker_Approach1 {
    Set<String> words_perfect;
    Map<String, String> words_cap;
    Map<String, String> words_vow;

    public String[] spellchecker(String[] wordlist, String[] queries) {
        words_perfect = new HashSet();
        words_cap = new HashMap();
        words_vow = new HashMap();

        for (String word: wordlist) {
            words_perfect.add(word);

            String wordlow = word.toLowerCase();
            words_cap.putIfAbsent(wordlow, word);

            String wordlowDV = devowel(wordlow);
            words_vow.putIfAbsent(wordlowDV, word);
        }

        String[] ans = new String[queries.length];
        int t = 0;
        for (String query: queries)
            ans[t++] = solve(query);
        return ans;
    }

    public String solve(String query) {
        if (words_perfect.contains(query))
            return query;

        String queryL = query.toLowerCase();
        if (words_cap.containsKey(queryL))
            return words_cap.get(queryL);

        String queryLV = devowel(queryL);
        if (words_vow.containsKey(queryLV))
            return words_vow.get(queryLV);

        return "";
    }

    public String devowel(String word) {
        StringBuilder ans = new StringBuilder();
        for (char c: word.toCharArray())
            ans.append(isVowel(c) ? '*' : c);
        return ans.toString();
    }

    public boolean isVowel(char c) {
        return (c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u');
    }
}
```

### 💡 Approach 2: 🎯 SUPER SIMPLE  || 📝 EASY & CLEAN || 🔡 VOWEL ERROR SPELLCHECKER — [`Solution0966_VowelSpellchecker_Approach2.java`](./Solution0966_VowelSpellchecker_Approach2.java)

#### 📝 Explanation

**🔑 Intuition**

We want to check queries against the dictionary (wordlist) under 3 levels of tolerance:

1. **Exact match (case-sensitive)**

* If the query appears exactly as in the wordlist → return it directly.

2. **Case-insensitive match**

* Convert both the query and wordlist words to lowercase.

* If they match → return the first occurrence of the word in the wordlist.

3. **Vowel-error match**

* Sometimes vowels are wrong. So we normalize words by replacing all vowels with a wildcard (say *).

* Example: "kite" → "k*t*", "keti" → "k*t*".

* If they match → return the first occurrence in the wordlist.

If none of these rules match → return "".

The **priority order** is important:
Exact > Case-insensitive > Vowel-error > "".

********************
********************

**⚙️ Approach**

1. **Preprocessing wordlist**

* Store all words in a set for exact lookup.

* Store lowercase → original mapping in a map. (Only keep the first occurrence).

* Store devoweled(lowercase) → original mapping in another map.

2. **Answering queries**
For each query:

* If exact match exists → return query.

* Else if lowercase form exists in caseMap → return mapped word.

* Else if devoweled form exists in vowelMap → return mapped word.

* Else return "".

********************
********************

**⏱️ Time Complexity**

**Preprocessing wordlist: O(N * L)** where

N = wordlist.size(),

L = max word length (≤ 7)

(Because converting to lowercase & devowel takes O(L) per word).

**Answering queries: O(M * L)** where

M = queries.size().

    Total: O((N + M) * L)

With constraints (N, M ≤ 5000, L ≤ 7), this is very efficient.

********************
********************

**💾 Space Complexity**

**O(N * L)** for:

Storing exact words in a set.

Storing lowercase → original in map.

Storing devoweled → original in map.

Since L ≤ 7, this is **effectively O(N)**.

********************
********************

_Explanation source: [original post](https://leetcode.com/problems/vowel-spellchecker/solutions/7187439/)_

```java
import java.util.*;

public class Solution0966_VowelSpellchecker_Approach2 {
    public String[] spellchecker(String[] wordlist, String[] queries) {
        Set<String> exact = new HashSet<>(Arrays.asList(wordlist));
        Map<String, String> caseMap = new HashMap<>();
        Map<String, String> vowelMap = new HashMap<>();

        for (String w : wordlist) {
            String lower = toLower(w);
            String devowel = deVowel(lower);
            caseMap.putIfAbsent(lower, w);
            vowelMap.putIfAbsent(devowel, w);
        }
        String[] result = new String[queries.length];
        for (int i = 0; i < queries.length; i++) {
            String q = queries[i];
            if (exact.contains(q)) {
                result[i] = q;
            } else {
                String lower = toLower(q);
                String devowel = deVowel(lower);
                if (caseMap.containsKey(lower)) result[i] = caseMap.get(lower);
                else if (vowelMap.containsKey(devowel)) result[i] = vowelMap.get(devowel);
                else result[i] = "";
            }
        }
        return result;
    }
    private String toLower(String s) {
        return s.toLowerCase();
    }
    private String deVowel(String s) {
        char[] ch = s.toCharArray();
        for (int i = 0; i < ch.length; i++) {
            if (isVowel(ch[i])) ch[i] = '*';
        }
        return new String(ch);
    }
    private boolean isVowel(char c) {
        return "aeiou".indexOf(Character.toLowerCase(c)) >= 0;
    }
}
```

### 💡 Approach 3: 🔥BEATS 💯 % 🎯 |✨SUPER EASY BEGINNERS 👏| JAVA | C | C++ | PYTHON| JAVASCRIPT | DART — [`Solution0966_VowelSpellchecker_Approach3.java`](./Solution0966_VowelSpellchecker_Approach3.java)

#### 📝 Explanation

----
-----

**Intuition**

We need to check each query against the given word list with three levels of matching:

1. **Exact Match** → If query is exactly in the word list.
2. **Case-Insensitive Match** → If query differs only by capitalization.
3. **Vowel-Error Match** → If query matches when vowels (`a, e, i, o, u`) are treated as wildcards (`*`).

If none of the above rules match, we return an empty string.

---

**Approach**

1. **Preprocessing wordList**

   * Store all words in a `Set` for O(1) exact lookups.
   * Build a **map for lowercase words** to the original word (first occurrence priority).
   * Build a **map for vowel-normalized words** (where vowels are replaced with `*`).

2. **Processing queries**

   * First check exact match.
   * Then check case-insensitive map.
   * Then check vowel-normalized map.
   * If none match, return `""`.

---

**Complexity**

* **Time Complexity:**

  * Preprocessing: O(n \* k) where n = number of words, k = average word length.
  * Querying: O(m \* k) where m = number of queries.
  * Total: O((n + m) \* k).

* **Space Complexity:** O(n \* k) for storing maps and sets.

---

_Explanation source: [original post](https://leetcode.com/problems/vowel-spellchecker/solutions/7187969/)_

```java
import java.util.*;

public class Solution0966_VowelSpellchecker_Approach3 {
    public String[] spellchecker(String[] wordlist, String[] queries) {
        Set<String> exactMatchSet = new HashSet<>(Arrays.asList(wordlist));
        Map<String, String> caseInsensitiveMap = new HashMap<>();
        Map<String, String> vowelInsensitiveMap = new HashMap<>();

        // Helper function: normalize vowels
        String normalizeVowels(String word) {
            return word.toLowerCase().replaceAll("[aeiou]", "*");
        }

        // Build maps
        for (String word : wordlist) {
            String lower = word.toLowerCase();
            caseInsensitiveMap.putIfAbsent(lower, word);
            vowelInsensitiveMap.putIfAbsent(normalizeVowels(lower), word);
        }

        String[] results = new String[queries.length];
        for (int i = 0; i < queries.length; i++) {
            String query = queries[i];
            if (exactMatchSet.contains(query)) {
                results[i] = query;
                continue;
            }

            String lowerQuery = query.toLowerCase();
            if (caseInsensitiveMap.containsKey(lowerQuery)) {
                results[i] = caseInsensitiveMap.get(lowerQuery);
                continue;
            }

            String vowelNormalized = normalizeVowels(lowerQuery);
            if (vowelInsensitiveMap.containsKey(vowelNormalized)) {
                results[i] = vowelInsensitiveMap.get(vowelNormalized);
                continue;
            }

            results[i] = "";
        }
        return results;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0966_VowelSpellchecker_Approach1Test.java`](../../../../../../test/java/leetcode/strings/lc_0966_vowel_spellchecker/java/Solution0966_VowelSpellchecker_Approach1Test.java)
- [`Solution0966_VowelSpellchecker_Approach2Test.java`](../../../../../../test/java/leetcode/strings/lc_0966_vowel_spellchecker/java/Solution0966_VowelSpellchecker_Approach2Test.java)
- [`Solution0966_VowelSpellchecker_Approach3Test.java`](../../../../../../test/java/leetcode/strings/lc_0966_vowel_spellchecker/java/Solution0966_VowelSpellchecker_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
