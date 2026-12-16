[← Back to Strings](../../README.md)

# 🧩 #966 — Vowel Spellchecker (Python)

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

## 🐍 Python Solutions

**Python tests:** [`Solution0966_VowelSpellchecker_Approach1_test.py`](../../../../../../test/python/strings/lc_0966_vowel_spellchecker/Solution0966_VowelSpellchecker_Approach1_test.py) · [`Solution0966_VowelSpellchecker_Approach2_test.py`](../../../../../../test/python/strings/lc_0966_vowel_spellchecker/Solution0966_VowelSpellchecker_Approach2_test.py) · [`Solution0966_VowelSpellchecker_Approach3_test.py`](../../../../../../test/python/strings/lc_0966_vowel_spellchecker/Solution0966_VowelSpellchecker_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution0966_VowelSpellchecker_Approach1.py`](./Solution0966_VowelSpellchecker_Approach1.py)

```python
class Solution0966_VowelSpellchecker_Approach1(object):
    def spellchecker(self, wordlist, queries):
        def devowel(word):
            return "".join('*' if c in 'aeiou' else c
                           for c in word)

        words_perfect = set(wordlist)
        words_cap = {}
        words_vow = {}

        for word in wordlist:
            wordlow = word.lower()
            words_cap.setdefault(wordlow, word)
            words_vow.setdefault(devowel(wordlow), word)

        def solve(query):
            if query in words_perfect:
                return query

            queryL = query.lower()
            if queryL in words_cap:
                return words_cap[queryL]

            queryLV = devowel(queryL)
            if queryLV in words_vow:
                return words_vow[queryLV]
            return ""

        return map(solve, queries)
```

### 🐍 Python 2: 🎯 SUPER SIMPLE  || 📝 EASY & CLEAN || 🔡 VOWEL ERROR SPELLCHECKER — [`Solution0966_VowelSpellchecker_Approach2.py`](./Solution0966_VowelSpellchecker_Approach2.py)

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

```python
class Solution0966_VowelSpellchecker_Approach2:
    def spellchecker(self, wordlist, queries):
        exact = set(wordlist)
        caseMap = {}
        vowelMap = {}

        for w in wordlist:
            lower = w.lower()
            devowel = self.deVowel(lower)
            if lower not in caseMap:
                caseMap[lower] = w
            if devowel not in vowelMap:
                vowelMap[devowel] = w

        result = []
        for q in queries:
            if q in exact:
                result.append(q)
            else:
                lower = q.lower()
                devowel = self.deVowel(lower)
                if lower in caseMap:
                    result.append(caseMap[lower])
                elif devowel in vowelMap:
                    result.append(vowelMap[devowel])
                else:
                    result.append("")
        return result

    def deVowel(self, s):
        return ''.join('*' if c in 'aeiou' else c for c in s)
```

### 🐍 Python 3: 🔥BEATS 💯 % 🎯 |✨SUPER EASY BEGINNERS 👏| JAVA | C | C++ | PYTHON| JAVASCRIPT | DART — [`Solution0966_VowelSpellchecker_Approach3.py`](./Solution0966_VowelSpellchecker_Approach3.py)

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

```python
class Solution0966_VowelSpellchecker_Approach3:
    def spellchecker(self, wordlist, queries):
        exact_match_set = set(wordlist)
        case_insensitive_map = {}
        vowel_insensitive_map = {}

        def normalize_vowels(word: str) -> str:
            vowels = set("aeiou")
            return "".join("*" if c in vowels else c for c in word)

        # Build maps
        for word in wordlist:
            lower_word = word.lower()
            case_insensitive_map.setdefault(lower_word, word)
            vowel_insensitive_map.setdefault(normalize_vowels(lower_word), word)

        results = []
        for query in queries:
            if query in exact_match_set:
                results.append(query)
                continue

            lower_query = query.lower()
            if lower_query in case_insensitive_map:
                results.append(case_insensitive_map[lower_query])
                continue

            vowel_normalized = normalize_vowels(lower_query)
            if vowel_normalized in vowel_insensitive_map:
                results.append(vowel_insensitive_map[vowel_normalized])
                continue

            results.append("")  # No match found

        return results
```
