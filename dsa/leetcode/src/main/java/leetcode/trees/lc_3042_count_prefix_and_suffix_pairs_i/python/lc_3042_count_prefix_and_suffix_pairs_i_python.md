[← Back to Trees & Tries](../../README.md)

# 🧩 #3042 — Count Prefix and Suffix Pairs I (Python)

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

## 🐍 Python Solutions

**Python tests:** [`Solution3042_CountPrefixAndSuffixPairsI_Approach1_test.py`](../../../../../../test/python/trees/lc_3042_count_prefix_and_suffix_pairs_i/Solution3042_CountPrefixAndSuffixPairsI_Approach1_test.py) · [`Solution3042_CountPrefixAndSuffixPairsI_Approach2_test.py`](../../../../../../test/python/trees/lc_3042_count_prefix_and_suffix_pairs_i/Solution3042_CountPrefixAndSuffixPairsI_Approach2_test.py) · [`Solution3042_CountPrefixAndSuffixPairsI_Approach3_test.py`](../../../../../../test/python/trees/lc_3042_count_prefix_and_suffix_pairs_i/Solution3042_CountPrefixAndSuffixPairsI_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution3042_CountPrefixAndSuffixPairsI_Approach1.py`](./Solution3042_CountPrefixAndSuffixPairsI_Approach1.py)

```python
class Solution3042_CountPrefixAndSuffixPairsI_Approach1:
    def countPrefixSuffixPairs(self, words: List[str]) -> int:
        n = len(words)
        count = 0

        # Step 1: Iterate through each pair of words
        for i in range(n):
            for j in range(i + 1, n):
                str1 = words[i]
                str2 = words[j]

                # Step 2: Skip if the first string is larger than the second
                if len(str1) > len(str2):
                    continue

                # Step 3: Check if str1 is both the prefix and suffix of str2
                if str2.startswith(str1) and str2.endswith(str1):
                    count += 1

        # Step 4: Return the total count of prefix-suffix pairs
        return count
```

### 🐍 Python 2: Official Editorial #2 — [`Solution3042_CountPrefixAndSuffixPairsI_Approach2.py`](./Solution3042_CountPrefixAndSuffixPairsI_Approach2.py)

```python
class Node:
    def __init__(self):
        self.links = [None] * 26

    # Check if the character is present in the current node
    def _contains(self, c: str) -> bool:
        return self.links[ord(c) - ord("a")] is not None

    # Insert a new node for the character
    def _put(self, c: str, node: "Node") -> None:
        self.links[ord(c) - ord("a")] = node

    # Get the next node for the character
    def _next(self, c: str) -> "Node":
        return self.links[ord(c) - ord("a")]


class Trie:
    def __init__(self):
        self.root = Node()

    # Insert a word into the Trie
    def insert(self, word: str) -> None:
        node = self.root
        for c in word:
            if not node._contains(c):
                node._put(c, Node())
            node = node._next(c)

    # Check if the Trie contains a given prefix
    def starts_with(self, prefix: str) -> bool:
        node = self.root
        for c in prefix:
            if not node._contains(c):
                return False
            node = node._next(c)
        return True


class Solution3042_CountPrefixAndSuffixPairsI_Approach2:
    def countPrefixSuffixPairs(self, words: List[str]) -> int:
        n = len(words)
        count = 0

        # Step 1: Iterate over each word
        for i in range(n):
            prefix_trie = Trie()
            suffix_trie = Trie()

            # Step 2: Insert the current word into the prefix Trie
            prefix_trie.insert(words[i])

            # Step 3: Reverse the word and insert it into the suffix Trie
            rev_word = words[i][::-1]
            suffix_trie.insert(rev_word)

            # Step 4: Iterate over all previous words
            for j in range(i):
                # Step 5: Skip words[j] if it is longer than words[i]
                if len(words[j]) > len(words[i]):
                    continue

                # Step 6: Extract the prefix and reversed prefix of words[j]
                prefix_word = words[j]
                rev_prefix_word = prefix_word[::-1]

                # Step 7: Check if words[j] is both a prefix and suffix of words[i]
                if prefix_trie.starts_with(
                    prefix_word
                ) and suffix_trie.starts_with(rev_prefix_word):
                    count += 1

        # Step 8: Return the total count of valid pairs
        return count
```

### 🐍 Python 3: Beats100% Simple | Trie 2 methods Detailed Solution  — [`Solution3042_CountPrefixAndSuffixPairsI_Approach3.py`](./Solution3042_CountPrefixAndSuffixPairsI_Approach3.py)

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

```python
class Solution3042_CountPrefixAndSuffixPairsI_Approach3:
    def isPrefixAndSuffix(self, str1: str, str2: str) -> bool:
        n1, n2 = len(str1), len(str2)
        if n1 > n2:
            return False
        return str2[:n1] == str1 and str2[-n1:] == str1

    def countPrefixSuffixPairs(self, words: List[str]) -> int:
        n = len(words)
        count = 0
        for i in range(n):
            for j in range(i + 1, n):
                if self.isPrefixAndSuffix(words[i], words[j]):
                    count += 1
        return count
```
