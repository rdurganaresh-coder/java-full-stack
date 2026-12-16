[← Back to Trees & Tries](../../README.md)

# 🧩 #2452 — Words Within Two Edits of Dictionary (Python)

## 📖 Problem Statement

You are given two string arrays, `queries` and `dictionary`. All words in each array comprise of lowercase English letters and have the same length.

In one **edit** you can take a word from `queries`, and change any letter in it to any other letter. Find all words from `queries` that, after a **maximum** of two edits, equal some word from `dictionary`.

Return _a list of all words from_`queries` _,__that match with some word from_`dictionary` _after a maximum of**two edits**_. Return the words in the **same order** they appear in `queries`.

**Example 1:**
    
    
    **Input:** queries = ["word","note","ants","wood"], dictionary = ["wood","joke","moat"]
    **Output:** ["word","note","wood"]
    **Explanation:**
    - Changing the 'r' in "word" to 'o' allows it to equal the dictionary word "wood".
    - Changing the 'n' to 'j' and the 't' to 'k' in "note" changes it to "joke".
    - It would take more than 2 edits for "ants" to equal a dictionary word.
    - "wood" can remain unchanged (0 edits) and match the corresponding dictionary word.
    Thus, we return ["word","note","wood"].
    

**Example 2:**
    
    
    **Input:** queries = ["yes"], dictionary = ["not"]
    **Output:** []
    **Explanation:**
    Applying any two edits to "yes" cannot make it equal to "not". Thus, we return an empty array.
    

**Constraints:**

  * `1 <= queries.length, dictionary.length <= 100`
  * `n == queries[i].length == dictionary[j].length`
  * `1 <= n <= 100`
  * All `queries[i]` and `dictionary[j]` are composed of lowercase English letters.

---

## 🐍 Python Solutions

**Python tests:** [`Solution2452_WordsWithinTwoEditsOfDictionary_Approach1_test.py`](../../../../../../test/python/trees/lc_2452_words_within_two_edits_of_dictionary/Solution2452_WordsWithinTwoEditsOfDictionary_Approach1_test.py) · [`Solution2452_WordsWithinTwoEditsOfDictionary_Approach2_test.py`](../../../../../../test/python/trees/lc_2452_words_within_two_edits_of_dictionary/Solution2452_WordsWithinTwoEditsOfDictionary_Approach2_test.py) · [`Solution2452_WordsWithinTwoEditsOfDictionary_Approach3_test.py`](../../../../../../test/python/trees/lc_2452_words_within_two_edits_of_dictionary/Solution2452_WordsWithinTwoEditsOfDictionary_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution2452_WordsWithinTwoEditsOfDictionary_Approach1.py`](./Solution2452_WordsWithinTwoEditsOfDictionary_Approach1.py)

```python
class Solution2452_WordsWithinTwoEditsOfDictionary_Approach1:
    def twoEditWords(self, queries, dictionary):
        ans = []
        for query in queries:
            for s in dictionary:
                dis = 0
                for i in range(len(query)):
                    if query[i] != s[i]:
                        dis += 1
                if dis <= 2:
                    ans.append(query)
                    break
        return ans
```

### 🐍 Python 2: Official Editorial #2 — [`Solution2452_WordsWithinTwoEditsOfDictionary_Approach2.py`](./Solution2452_WordsWithinTwoEditsOfDictionary_Approach2.py)

```python
class TrieNode:
    def __init__(self):
        self.child = [None] * 26
        self.isEnd = False


class Solution2452_WordsWithinTwoEditsOfDictionary_Approach2:
    def __init__(self):
        self.root = TrieNode()

    def insert(self, word):
        node = self.root
        for c in word:
            idx = ord(c) - ord("a")
            if not node.child[idx]:
                node.child[idx] = TrieNode()
            node = node.child[idx]
        node.isEnd = True

    def dfs(self, word, i, node, cnt):
        if cnt > 2 or not node:
            return False

        if i == len(word):
            return node.isEnd

        idx = ord(word[i]) - ord("a")

        # no changes made
        if node.child[idx] and self.dfs(word, i + 1, node.child[idx], cnt):
            return True

        # made changes
        if cnt < 2:
            for c in range(26):
                if c == idx:
                    continue
                if node.child[c] and self.dfs(
                    word, i + 1, node.child[c], cnt + 1
                ):
                    return True

        return False

    def twoEditWords(self, queries, dictionary):
        for w in dictionary:
            self.insert(w)

        res = []
        for q in queries:
            if self.dfs(q, 0, self.root, 0):
                res.append(q)
        return res
```

### 🐍 Python 3: ⚡️Solution of the Day || 🎯95.46% Beats || ✅ Step by Step Explanation — [`Solution2452_WordsWithinTwoEditsOfDictionary_Approach3.py`](./Solution2452_WordsWithinTwoEditsOfDictionary_Approach3.py)

#### 📝 Explanation

**Intuition**

All words have the same length, so the only thing that matters is:

👉 **How many positions differ between two words?**

This is basically checking a simplified version of Hamming Distance.

- If differences ≤ 2 → valid
- If differences > 2 → reject immediately

So for every query word:

- Compare it with every dictionary word
- Count mismatches
- Stop early if mismatches exceed 2

**Approach (Step-by-step)**

**1. Loop through each query**

For every word in `queries`, try to match it with some word in `dictionary`.

---

**2. Compare with each dictionary word**

For each pair:

- Initialize `edit = 0`
- Compare characters one by one

---

**3. Count mismatches**

---

**4. Early break optimization**

This avoids unnecessary comparisons once it's already invalid.

**5. If valid → add to result**

Break ensures:
👉 Once a match is found, no need to check other dictionary words

---

**Key Insight**

You're not transforming strings.

You're just checking if transformation is possible within `2 edits`.

---

**Final Takeaway**

This problem is not about editing strings — it's about:

👉 Counting differences efficiently and stopping early

---
**Visual Diagram**

---

**Complexity**

- Time complexity:
$$O(Q∗M∗N)$$

- Space complexity:
$$O(1)$$

_Explanation source: [original post](https://leetcode.com/problems/words-within-two-edits-of-dictionary/solutions/8041680/)_

```python
class Solution2452_WordsWithinTwoEditsOfDictionary_Approach3:
    def twoEditWords(self, queries: List[str], dictionary: List[str]) -> List[str]:
        def _get_distance(s1,s2):
            cnt = 0
            for i in range(len(s1)):
                if s1[i]!=s2[i]:
                    cnt+=1
                if cnt==3:
                    return False
            return True

        good = []
        for query in queries:
            for d in dictionary:
                dist = _get_distance(query,d)
                if dist:
                    good.append(query)
                    break
        return good
```
