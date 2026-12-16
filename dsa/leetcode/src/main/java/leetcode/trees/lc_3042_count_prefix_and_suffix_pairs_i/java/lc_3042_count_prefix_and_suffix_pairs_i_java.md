<a id="top"></a>

[← Back to Trees & Tries](../../README.md)

<div align="center">

# 🧩 #3042 — Count Prefix and Suffix Pairs I

### *Trees & Tries · Array, String, Trie, Rolling Hash, String Matching, Hash Function*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3042** | 🟢 Easy | Array, String, Trie, Rolling Hash, String Matching, Hash Function | [`Solution3042_CountPrefixAndSuffixPairsI_Approach1.java`](./Solution3042_CountPrefixAndSuffixPairsI_Approach1.java) · [`Solution3042_CountPrefixAndSuffixPairsI_Approach2.java`](./Solution3042_CountPrefixAndSuffixPairsI_Approach2.java) · [`Solution3042_CountPrefixAndSuffixPairsI_Approach3.java`](./Solution3042_CountPrefixAndSuffixPairsI_Approach3.java) | [Open Problem](https://leetcode.com/problems/count-prefix-and-suffix-pairs-i/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a **0-indexed** string array `words`.

Let's define a **boolean** function `isPrefixAndSuffix` that takes two strings, `str1` and `str2`:

  * `isPrefixAndSuffix(str1, str2)` returns `true` if `str1` is **both** a prefix and a suffix of `str2`, and `false` otherwise.



For example, `isPrefixAndSuffix("aba", "ababa")` is `true` because `"aba"` is a prefix of `"ababa"` and also a suffix, but `isPrefixAndSuffix("abc", "abcd")` is `false`.

Return _an integer denoting the**number** of index pairs _`(i, j)`_such that_`i < j` _, and_`isPrefixAndSuffix(words[i], words[j])`_is_`true` _._

**Example 1:**
    
    
    **Input:** words = ["a","aba","ababa","aa"]
    **Output:** 4
    **Explanation:** In this example, the counted index pairs are:
    i = 0 and j = 1 because isPrefixAndSuffix("a", "aba") is true.
    i = 0 and j = 2 because isPrefixAndSuffix("a", "ababa") is true.
    i = 0 and j = 3 because isPrefixAndSuffix("a", "aa") is true.
    i = 1 and j = 2 because isPrefixAndSuffix("aba", "ababa") is true.
    Therefore, the answer is 4.

**Example 2:**
    
    
    **Input:** words = ["pa","papa","ma","mama"]
    **Output:** 2
    **Explanation:** In this example, the counted index pairs are:
    i = 0 and j = 1 because isPrefixAndSuffix("pa", "papa") is true.
    i = 2 and j = 3 because isPrefixAndSuffix("ma", "mama") is true.
    Therefore, the answer is 2.  

**Example 3:**
    
    
    **Input:** words = ["abab","ab"]
    **Output:** 0
    **Explanation:** In this example, the only valid index pair is i = 0 and j = 1, and isPrefixAndSuffix("abab", "ab") is false.
    Therefore, the answer is 0.

**Constraints:**

  * `1 <= words.length <= 50`
  * `1 <= words[i].length <= 10`
  * `words[i]` consists only of lowercase English letters.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution3042_CountPrefixAndSuffixPairsI_Approach1.java`](./Solution3042_CountPrefixAndSuffixPairsI_Approach1.java)

```java
import java.util.*;

public class Solution3042_CountPrefixAndSuffixPairsI_Approach1 {

    public int countPrefixSuffixPairs(String[] words) {
        int n = words.length;
        int count = 0;

        // Step 1: Iterate through each pair of words
        for (int i = 0; i < n; ++i) {
            for (int j = i + 1; j < n; ++j) {
                String str1 = words[i];
                String str2 = words[j];

                // Step 2: Skip if the first string is larger than the second
                if (str1.length() > str2.length()) continue;

                // Step 3: Check if str1 is both the prefix and suffix of str2
                if (str2.startsWith(str1) && str2.endsWith(str1)) {
                    ++count;
                }
            }
        }

        // Step 4: Return the total count of prefix-suffix pairs
        return count;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution3042_CountPrefixAndSuffixPairsI_Approach2.java`](./Solution3042_CountPrefixAndSuffixPairsI_Approach2.java)

```java
import java.util.*;

class Node {

    private Node[] links = new Node[26];

    // Check if the character is present in the current node
    public boolean contains(char c) {
        return links[c - 'a'] != null;
    }

    // Insert a new node for the character
    public void put(char c, Node node) {
        links[c - 'a'] = node;
    }

    // Get the next node for the character
    public Node next(char c) {
        return links[c - 'a'];
    }
}

class Trie {

    private Node root;

    public Trie() {
        root = new Node();
    }

    // Insert a word into the Trie
    public void insert(String word) {
        Node node = root;
        for (char c : word.toCharArray()) {
            if (!node.contains(c)) {
                node.put(c, new Node());
            }
            node = node.next(c);
        }
    }

    // Check if the Trie contains a given prefix
    public boolean startsWith(String prefix) {
        Node node = root;
        for (char c : prefix.toCharArray()) {
            if (!node.contains(c)) {
                return false;
            }
            node = node.next(c);
        }
        return true;
    }
}

public class Solution3042_CountPrefixAndSuffixPairsI_Approach2 {

    public int countPrefixSuffixPairs(String[] words) {
        int n = words.length;
        int count = 0;

        // Step 1: Iterate over each word
        for (int i = 0; i < n; i++) {
            Trie prefixTrie = new Trie();
            Trie suffixTrie = new Trie();

            // Step 2: Insert the current word into the prefix Trie
            prefixTrie.insert(words[i]);

            // Step 3: Reverse the word and insert it into the suffix Trie
            String revWord = new StringBuilder(words[i]).reverse().toString();
            suffixTrie.insert(revWord);

            // Step 4: Iterate over all previous words
            for (int j = 0; j < i; j++) {
                // Step 5: Skip words[j] if it is longer than words[i]
                if (words[j].length() > words[i].length()) continue;

                // Step 6: Extract the prefix and reversed prefix of words[j]
                String prefixWord = words[j];
                String revPrefixWord = new StringBuilder(prefixWord)
                    .reverse()
                    .toString();

                // Step 7: Check if words[j] is both a prefix and suffix of words[i]
                if (
                    prefixTrie.startsWith(prefixWord) &&
                    suffixTrie.startsWith(revPrefixWord)
                ) {
                    count++;
                }
            }
        }

        // Step 8: Return the total count of valid pairs
        return count;
    }
}
```

### 💡 Approach 3: Beats100% Simple | Trie 2 methods Detailed Solution  — [`Solution3042_CountPrefixAndSuffixPairsI_Approach3.java`](./Solution3042_CountPrefixAndSuffixPairsI_Approach3.java)

#### 📝 Explanation

**🌟 Intuition**

💡 The problem requires identifying whether a string is both a prefix and a suffix of another string in a list.
🧠 By comparing substrings of the larger string, we can determine if the smaller string satisfies both conditions.

**9 January Soluton : https://shorturl.at/7MCe9**

**Link for Video SOlution**

**Telegram for ideas and intution ideas : https://t.me/leetmath**

---

**🚀 Approach**

**1. 🔧 **Helper Function: `isPrefixAndSuffix`**

- This function checks if one string (`str1`) is both a prefix and suffix of another string (`str2`).
- **Steps**:
  ✅ **Length Check**: If `str1` is longer than `str2`, it cannot be a valid prefix or suffix, so return `false`.
  ✅ **Prefix Comparison**: Compare the first `n1` characters of `str2` with `str1` (where `n1 = str1.length()`).
  ✅ **Suffix Comparison**: Compare the last `n1` characters of `str2` with `str1`.
  ✅ Return `true` if both conditions are satisfied.

**Example:**
|| `str1 = "abc"`, `str2 = "abcxyzabc"` ||
- Prefix Check: `"abc" == str2.substr(0, 3)` → ✅ True
- Suffix Check: `"abc" == str2.substr(6, 3)` → ✅ True
- Result: `true`

---

**2. 🔁 **Counting Pairs**

- Use a nested loop to iterate through all pairs `(i, j)` in the `words` array.
- Check if `words[i]` is a prefix and suffix of `words[j]`.
- Increment the count for each valid pair.

**Example:**
|| `words = ["abc", "abcxyzabc", "xyz", "xyabc"]` ||
- Pair (0, 1): `"abc"` is both prefix and suffix of `"abcxyzabc"` → ✅ Count = 1
- Pair (0, 3): `"abc"` is not both prefix and suffix of `"xyabc"` → ❌
- Final Count: **1**

---

**📊 Complexity**

- **Time Complexity**:
  🔄 Outer loop iterates through `n` strings, and inner loop iterates through the remaining strings.
  - Total comparisons: $$O(n^2)$$
  - Prefix and suffix checks: $$O(m)$$, where `m` is the average string length.
  - Overall: $$O(n^2 \cdot m)$$

- **Space Complexity**:
  - No additional data structures are used.
  - **Space: $$O(1)$$**

Workin on more methods
---

**💻 Code**

**Using Trie + Hash**

_Explanation source: [original post](https://leetcode.com/problems/count-prefix-and-suffix-pairs-i/solutions/6246610/)_

```java
import java.util.*;

public class Solution3042_CountPrefixAndSuffixPairsI_Approach3 {
    private boolean isPrefixAndSuffix(String str1, String str2) {
        int n1 = str1.length(), n2 = str2.length();
        if (n1 > n2) {
            return false;
        }
        return str2.substring(0, n1).equals(str1) && str2.substring(n2 - n1).equals(str1);
    }

    public int countPrefixSuffixPairs(String[] words) {
        int n = words.length, count = 0;
        for (int i = 0; i < n; ++i) {
            for (int j = i + 1; j < n; ++j) {
                if (isPrefixAndSuffix(words[i], words[j])) {
                    count++;
                }
            }
        }
        return count;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3042_CountPrefixAndSuffixPairsI_Approach1Test.java`](../../../../../../test/java/leetcode/trees/lc_3042_count_prefix_and_suffix_pairs_i/java/Solution3042_CountPrefixAndSuffixPairsI_Approach1Test.java)
- [`Solution3042_CountPrefixAndSuffixPairsI_Approach2Test.java`](../../../../../../test/java/leetcode/trees/lc_3042_count_prefix_and_suffix_pairs_i/java/Solution3042_CountPrefixAndSuffixPairsI_Approach2Test.java)
- [`Solution3042_CountPrefixAndSuffixPairsI_Approach3Test.java`](../../../../../../test/java/leetcode/trees/lc_3042_count_prefix_and_suffix_pairs_i/java/Solution3042_CountPrefixAndSuffixPairsI_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
