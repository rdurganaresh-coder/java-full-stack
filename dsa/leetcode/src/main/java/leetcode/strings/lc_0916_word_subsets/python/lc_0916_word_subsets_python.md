[← Back to Strings](../../README.md)

# 🧩 #916 — Word Subsets (Python)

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

## 🐍 Python Solutions

**Python tests:** [`Solution0916_WordSubsets_Approach1_test.py`](../../../../../../test/python/strings/lc_0916_word_subsets/Solution0916_WordSubsets_Approach1_test.py) · [`Solution0916_WordSubsets_Approach2_test.py`](../../../../../../test/python/strings/lc_0916_word_subsets/Solution0916_WordSubsets_Approach2_test.py) · [`Solution0916_WordSubsets_Approach3_test.py`](../../../../../../test/python/strings/lc_0916_word_subsets/Solution0916_WordSubsets_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution0916_WordSubsets_Approach1.py`](./Solution0916_WordSubsets_Approach1.py)

```python
class Solution0916_WordSubsets_Approach1:
    def wordSubsets(self, words1: List[str], words2: List[str]) -> List[str]:
        def count(word):
            ans = [0] * 26
            for letter in word:
                ans[ord(letter) - ord("a")] += 1
            return ans

        bmax = [0] * 26
        for b in words2:
            for i, c in enumerate(count(b)):
                bmax[i] = max(bmax[i], c)
        ans = []
        for a in words1:
            if all(x >= y for x, y in zip(count(a), bmax)):
                ans.append(a)
        return ans
```

### 🐍 Python 2: ✅ Simple Max Freq Array✅ Detailed Explanation Solution  — [`Solution0916_WordSubsets_Approach2.py`](./Solution0916_WordSubsets_Approach2.py)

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

```python
class Solution0916_WordSubsets_Approach2:
    def wordSubsets(self, words1: List[str], words2: List[str]) -> List[str]:
        maxCharFreq = [0] * 26
        tempCharFreq = [0] * 26

        for word in words2:
            for ch in word:
                tempCharFreq[ord(ch) - ord('a')] += 1
            for i in range(26):
                maxCharFreq[i] = max(maxCharFreq[i], tempCharFreq[i])
            tempCharFreq = [0] * 26

        universalWords = []

        for word in words1:
            for ch in word:
                tempCharFreq[ord(ch) - ord('a')] += 1
            isUniversal = True
            for i in range(26):
                if maxCharFreq[i] > tempCharFreq[i]:
                    isUniversal = False
                    break
            if isUniversal:
                universalWords.append(word)
            tempCharFreq = [0] * 26

        return universalWords
```

### 🐍 Python 3: Simple Brute Force Solution✅ || C++| Java | Python | JavaScript — [`Solution0916_WordSubsets_Approach3.py`](./Solution0916_WordSubsets_Approach3.py)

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

```python
class Solution0916_WordSubsets_Approach3:
    def wordSubsets(self, words1: List[str], words2: List[str]) -> List[str]:
        from collections import Counter

        req = Counter()
        for word in words2:
            cur = Counter(word)
            for ch in cur:
                req[ch] = max(req[ch], cur[ch])

        ans = []
        for word in words1:
            cur = Counter(word)
            if all(cur[ch] >= req[ch] for ch in req):
                ans.append(word)

        return ans
```
