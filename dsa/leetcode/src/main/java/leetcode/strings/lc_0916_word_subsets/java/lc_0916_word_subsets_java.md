<a id="top"></a>

[← Back to Strings](../../README.md)

<div align="center">

# 🧩 #916 — Word Subsets

### *Strings · Array, Hash Table, String*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#916** | 🟡 Medium | Array, Hash Table, String | [`Solution0916_WordSubsets_Approach1.java`](./Solution0916_WordSubsets_Approach1.java) · [`Solution0916_WordSubsets_Approach2.java`](./Solution0916_WordSubsets_Approach2.java) · [`Solution0916_WordSubsets_Approach3.java`](./Solution0916_WordSubsets_Approach3.java) | [Open Problem](https://leetcode.com/problems/word-subsets/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given two string arrays `words1` and `words2`.

A string `b` is a **subset** of string `a` if every letter in `b` occurs in `a` including multiplicity.

  * For example, `"wrr"` is a subset of `"warrior"` but is not a subset of `"world"`.



A string `a` from `words1` is **universal** if for every string `b` in `words2`, `b` is a subset of `a`.

Return an array of all the **universal** strings in `words1`. You may return the answer in **any order**.

**Example 1:**

**Input:** words1 = ["amazon","apple","facebook","google","leetcode"], words2 = ["e","o"]

**Output:** ["facebook","google","leetcode"]

**Example 2:**

**Input:** words1 = ["amazon","apple","facebook","google","leetcode"], words2 = ["lc","eo"]

**Output:** ["leetcode"]

**Example 3:**

**Input:** words1 = ["acaac","cccbb","aacbb","caacc","bcbbb"], words2 = ["c","cc","b"]

**Output:** ["cccbb"]

**Constraints:**

  * `1 <= words1.length, words2.length <= 10^4`
  * `1 <= words1[i].length, words2[i].length <= 10`
  * `words1[i]` and `words2[i]` consist only of lowercase English letters.
  * All the strings of `words1` are **unique**.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution0916_WordSubsets_Approach1.java`](./Solution0916_WordSubsets_Approach1.java)

```java
import java.util.*;

public class Solution0916_WordSubsets_Approach1 {

    public List<String> wordSubsets(String[] words1, String[] words2) {
        int[] bmax = count("");
        for (String b : words2) {
            int[] bCount = count(b);
            for (int i = 0; i < 26; ++i) bmax[i] = Math.max(bmax[i], bCount[i]);
        }

        List<String> ans = new ArrayList();
        search: for (String a : words1) {
            int[] aCount = count(a);
            for (int i = 0; i < 26; ++i) if (
                aCount[i] < bmax[i]
            ) continue search;
            ans.add(a);
        }

        return ans;
    }

    public int[] count(String S) {
        int[] ans = new int[26];
        for (char c : S.toCharArray()) ans[c - 'a']++;
        return ans;
    }
}
```

### 💡 Approach 2: ✅ Simple Max Freq Array✅ Detailed Explanation Solution  — [`Solution0916_WordSubsets_Approach2.java`](./Solution0916_WordSubsets_Approach2.java)

#### 📝 Explanation

**🧠 **Intuition**

The problem revolves around determining which words in `words1` meet the frequency requirements defined by the words in `words2`. A word in `words1` is considered **universal** if it contains all the characters from each word in `words2` with at least the same frequency.
For instance, if a word from `words2` contains two `e`s, then a valid word in `words1` must contain at least two `e`s. The main challenge is to efficiently compare all words in `words1` against the frequency conditions set by `words2`.
[Telegram](http://surl.li/ecgtio)

**Key Insights**

- **🔄 Maximum Frequency Requirement:** We need to figure out the **maximum frequency** required for each character across all words in `words2`. This ensures that we don't miss any critical character frequency.
- **🔍 Checking Each Word in `words1`:** After determining the required frequencies, we can check each word in `words1` to see if it satisfies the frequency requirements for all characters in `words2`.

---

**🔍 **Approach**

**Step 1: 🧮 Calculate Maximum Frequency of Characters in `words2`**

To ensure that any word from `words1` is **universal**, we first need to compute the **maximum frequency** of each character that must be present across all words in `words2`.
For example, if one word in `words2` requires 2 occurrences of `'a'`, and another requires 1 occurrence of `'a'`, we set the required frequency of `'a'` to 2.Because then all smaller `'a'` requirment will be completed.
- We initialize an array `maxCharFreq[26]` to store the maximum frequency for each letter in the alphabet.
- For each word in `words2`, we calculate its character frequencies and update `maxCharFreq` for each letter based on the highest frequency found.

**Example**

Given:
- `words2 = ["e", "o"]`

We compute the frequencies for each word:
- `"e"`: Frequency of `e = 1`
- `"o"`: Frequency of `o = 1`

So, `maxCharFreq` will be updated to `[0, 0, 0, 0, ..., 1 (e), ..., 1 (o), ..., 0]`.

---

**Step 2: 📝 Check Each Word in `words1`**

Once we have the **maximum required frequencies** for all characters, we move on to verifying each word in `words1`. For each word:
- We compute the frequency of its characters.
- We compare the computed frequency with the required frequency in `maxCharFreq`. If for any character the frequency in the word is less than the required frequency, the word is not universal.
- If a word satisfies all the frequency conditions, we consider it universal and add it to the result.

**Example**

Given:
- `words1 = ["amazon", "apple", "facebook", "google", "leetcode"]`
- `maxCharFreq` from the previous step is `[0, 0, 0, ..., 1 (e), ..., 1 (o), ..., 0]`

We check each word:
- `"amazon"` does not contain `e` and `o`, so it is not universal ❌.
- `"apple"` does not contain `o`, so it is not universal ❌.
- `"facebook"`, `"google"`, and `"leetcode"` all contain at least 1 `e` and 1 `o`, so they are universal ✅.

---

**📊 **Time and Space Complexity**

**⏱️ **Time Complexity**

- **Step 1 - Building the Frequency Array for `words2`:**
  This step processes each word in `words2` and counts character frequencies, resulting in a time complexity of $$O(m \cdot k)$$, where:
  - `m` is the number of words in `words2`
  - `k` is the average length of the words in `words2`

- **Step 2 - Checking Each Word in `words1`:**
  For each word in `words1`, we compute character frequencies and compare them with the required frequencies, resulting in a time complexity of $$O(n \cdot k)$$, where:
  - `n` is the number of words in `words1`
  - `k` is the average length of the words in `words1`

- **Total Time Complexity:**
  The total time complexity is:
  $$O(n \cdot k + m \cdot k)$$
  This accounts for both processing `words1` and `words2`.

**💾 **Space Complexity**

- We use two arrays `maxCharFreq[26]` and `tempCharFreq[26]` to store character frequencies. Both have a fixed size of 26 (since we are working with the English alphabet), so the space complexity is $$O(1)$$.
- The space complexity for storing the result is proportional to the number of universal words, which in the worst case can be all words from `words1`. So the overall space complexity is $$O(n)$$.

celebrating 400k on linkdin : https://shorturl.at/c34WW
---

**💻 **Code**

_Explanation source: [original post](https://leetcode.com/problems/word-subsets/solutions/6257553/)_

```java
import java.util.*;

public class Solution0916_WordSubsets_Approach2 {
    public List<String> wordSubsets(String[] words1, String[] words2) {
        int[] maxCharFreq = new int[26];
        int[] tempCharFreq = new int[26];

        for (String word : words2) {
            Arrays.fill(tempCharFreq, 0);
            for (char ch : word.toCharArray()) {
                tempCharFreq[ch - 'a']++;
            }
            for (int i = 0; i < 26; ++i) {
                maxCharFreq[i] = Math.max(maxCharFreq[i], tempCharFreq[i]);
            }
        }

        List<String> universalWords = new ArrayList<>();

        for (String word : words1) {
            Arrays.fill(tempCharFreq, 0);
            for (char ch : word.toCharArray()) {
                tempCharFreq[ch - 'a']++;
            }

            boolean isUniversal = true;
            for (int i = 0; i < 26; ++i) {
                if (maxCharFreq[i] > tempCharFreq[i]) {
                    isUniversal = false;
                    break;
                }
            }
            if (isUniversal) {
                universalWords.add(word);
            }
        }

        return universalWords;
    }
}
```

### 💡 Approach 3: Simple Brute Force Solution✅ || C++| Java | Python | JavaScript — [`Solution0916_WordSubsets_Approach3.java`](./Solution0916_WordSubsets_Approach3.java)

#### 📝 Explanation

**⬆️Upvote if it helps ⬆️**

---

**Connect with me on Linkedin [Bijoy Sing]**

---

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
We need to determine whether each word in `words1` contains all the characters required by `words2`, respecting the multiplicity of characters.

**Approach**

<!-- Describe your approach to solving the problem. -->
1. Precompute the maximum frequency of each character across all words in `words2`.
2. For each word in `words1`, compute its character frequency and check if it meets the requirement.

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
  - Precomputing the `req` array: \(O(m \cdot k)\), where \(m\) is the number of words in `words2` and \(k\) is the average word length.
  - Checking all words in `words1`: \(O(n \cdot p)\), where \(n\) is the number of words in `words1` and \(p\) is the average word length.
  - Total: \(O(m \cdot k + n \cdot p)\).

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
  - \(O(26)\) for the frequency arrays.

**If you have any questions or need further clarification, feel free to drop a comment! 😊**

_Explanation source: [original post](https://leetcode.com/problems/word-subsets/solutions/6258168/)_

```java
import java.util.*;

public class Solution0916_WordSubsets_Approach3 {
    public List<String> wordSubsets(String[] words1, String[] words2) {
        int[] req = new int[26];
        for (String word : words2) {
            int[] cur = new int[26];
            for (char c : word.toCharArray()) {
                cur[c - 'a']++;
                req[c - 'a'] = Math.max(req[c - 'a'], cur[c - 'a']);
            }
        }
        
        List<String> ans = new ArrayList<>();
        for (String word : words1) {
            int[] cur = new int[26];
            for (char c : word.toCharArray()) cur[c - 'a']++;
            
            boolean isValid = true;
            for (int i = 0; i < 26; i++) {
                if (cur[i] < req[i]) {
                    isValid = false;
                    break;
                }
            }
            
            if (isValid) ans.add(word);
        }
        
        return ans;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0916_WordSubsets_Approach1Test.java`](../../../../../../test/java/leetcode/strings/lc_0916_word_subsets/java/Solution0916_WordSubsets_Approach1Test.java)
- [`Solution0916_WordSubsets_Approach2Test.java`](../../../../../../test/java/leetcode/strings/lc_0916_word_subsets/java/Solution0916_WordSubsets_Approach2Test.java)
- [`Solution0916_WordSubsets_Approach3Test.java`](../../../../../../test/java/leetcode/strings/lc_0916_word_subsets/java/Solution0916_WordSubsets_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
