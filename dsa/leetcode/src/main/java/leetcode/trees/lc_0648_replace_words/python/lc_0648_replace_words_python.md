[← Back to Trees & Tries](../../README.md)

# 🧩 #648 — Replace Words (Python)

## 📖 Problem Statement

In English, we have a concept called **root** , which can be followed by some other word to form another longer word - let's call this word **derivative**. For example, when the **root** `"help"` is followed by the word `"ful"`, we can form a derivative `"helpful"`.

Given a `dictionary` consisting of many **roots** and a `sentence` consisting of words separated by spaces, replace all the derivatives in the sentence with the **root** forming it. If a derivative can be replaced by more than one **root** , replace it with the **root** that has **the shortest length**.

Return _the`sentence`_ after the replacement.

**Example 1:**
    
    
    **Input:** dictionary = ["cat","bat","rat"], sentence = "the cattle was rattled by the battery"
    **Output:** "the cat was rat by the bat"
    

**Example 2:**
    
    
    **Input:** dictionary = ["a","b","c"], sentence = "aadsfasf absbs bbab cadsfafs"
    **Output:** "a a b c"
    

**Constraints:**

  * `1 <= dictionary.length <= 1000`
  * `1 <= dictionary[i].length <= 100`
  * `dictionary[i]` consists of only lower-case letters.
  * `1 <= sentence.length <= 10^6`
  * `sentence` consists of only lower-case letters and spaces.
  * The number of words in `sentence` is in the range `[1, 1000]`
  * The length of each word in `sentence` is in the range `[1, 1000]`
  * Every two consecutive words in `sentence` will be separated by exactly one space.
  * `sentence` does not have leading or trailing spaces.

---

## 🐍 Python Solutions

**Python tests:** [`Solution0648_ReplaceWords_Approach1_test.py`](../../../../../../test/python/trees/lc_0648_replace_words/Solution0648_ReplaceWords_Approach1_test.py) · [`Solution0648_ReplaceWords_Approach2_test.py`](../../../../../../test/python/trees/lc_0648_replace_words/Solution0648_ReplaceWords_Approach2_test.py) · [`Solution0648_ReplaceWords_Approach3_test.py`](../../../../../../test/python/trees/lc_0648_replace_words/Solution0648_ReplaceWords_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution0648_ReplaceWords_Approach1.py`](./Solution0648_ReplaceWords_Approach1.py)

```python
class Solution0648_ReplaceWords_Approach1:
    def replaceWords(self, dictionary: List[str], sentence: str) -> str:
        word_array = sentence.split()
        dict_set = set(dictionary)

        def shortest_root(word, dict_set):
            # Find the shortest root of the word in the dictionary
            for i in range(len(word)):
                root = word[0:i]
                if root in dict_set:
                    return root
            # There is not a corresponding root in the dictionary
            return word

        # Replace each word in sentence with the corresponding shortest root
        for word in range(len(word_array)):
            word_array[word] = shortest_root(word_array[word], dict_set)

        return " ".join(word_array)
```

### 🐍 Python 2: Official Editorial #2 — [`Solution0648_ReplaceWords_Approach2.py`](./Solution0648_ReplaceWords_Approach2.py)

```python
class TrieNode:
    def __init__(self):
        self.isEnd = False
        self.children = [None] * 26


class Trie:
    def __init__(self):
        self.root = TrieNode()

    def insert(self, word):
        current = self.root
        for c in word:
            if current.children[ord(c) - ord("a")] is None:
                current.children[ord(c) - ord("a")] = TrieNode()
            current = current.children[ord(c) - ord("a")]
        current.isEnd = True

    # Find the shortest root of the word in the trie
    def shortest_root(self, word):
        current = self.root
        for i in range(len(word)):
            c = word[i]
            if current.children[ord(c) - ord("a")] is None:
                # There is not a corresponding root in the trie
                return word
            current = current.children[ord(c) - ord("a")]
            if current.isEnd:
                return word[: i + 1]
        # There is not a corresponding root in the trie
        return word


class Solution0648_ReplaceWords_Approach2:
    def replaceWords(self, dictionary: List[str], sentence: str) -> str:
        word_array = sentence.split()

        dict_trie = Trie()
        for word in dictionary:
            dict_trie.insert(word)

        # Replace each word in the sentence with the corresponding shortest root
        for word in range(len(word_array)):
            word_array[word] = dict_trie.shortest_root(word_array[word])

        return " ".join(word_array)
```

### 🐍 Python 3: Easy Solution | Beats 97% | Python | Java | O(N + S) — [`Solution0648_ReplaceWords_Approach3.py`](./Solution0648_ReplaceWords_Approach3.py)

#### 📝 Explanation

**Intuition**

**For each word in the sentence, we need to find the shortest root from the dictionary that is a prefix of that word. By using a Trie we can traverse that word's letters one by one and stop at the first complete root that we encounter**

---

**Approach**

- We build a Trie from all the words present in the `dictionary` and mark the last letter of each word as the terminal node
- Split the `sentence` into words
- For each word we traverse the Trie letter by letter
    - If the current node is a terminal node, we return the prefix that we have traversed so far
    - If the next letter has no child in the Trie, we return the original word
    - Otherwise we continue traversing and if we reach the end of the word having found no terminal node, we return the original word itself
- Finally we join the resulting words back with spaces and return the result

---

**Complexity**

**Let $$N$$ be the total number of characters across all `dictionary` words and let $$S$$ be the total number of characters in the `sentence`**

- Time complexity: $$O(N + S)$$ — $$O(N)$$ to build the Trie and $$O(S)$$ for replacing every word since each character is visited at most once during lookup
- Space complexity:  $$O(N \cdot 26)$$ for an array-backed Trie or $$O(N)$$ for a hashmap-backed Trie

---

**If this helped, please Upvote! 🙂**

---

_Explanation source: [original post](https://leetcode.com/problems/replace-words/solutions/8106521/)_

```python
class Solution0648_ReplaceWords_Approach3:
    def add_in_trie(self, trie, word):
        n = trie


        for letter in word:
            if letter not in n:
                n[letter] = {'*' : False}


            n = n[letter]


        n['*'] = True


    def get_replacement(self, trie, word):
        n = trie


        for i in range(len(word)):
            if n['*']:
                return word[0 : i]
            if word[i] not in n:
                break


            n = n[word[i]]


        return word


    def replaceWords(self, dictionary: List[str], sentence: str) -> str:
        trie = {'*' : False}
        arr = sentence.split(" ")


        for word in dictionary:
            self.add_in_trie(trie, word)


        for i in range(len(arr)):
            arr[i] = self.get_replacement(trie, arr[i])


        return " ".join(arr)
```
