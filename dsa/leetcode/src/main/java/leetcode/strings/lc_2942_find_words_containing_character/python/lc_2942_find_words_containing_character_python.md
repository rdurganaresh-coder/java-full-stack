[← Back to Strings](../../README.md)

# 🧩 #2942 — Find Words Containing Character (Python)

## 📖 Problem Statement

You are given a **0-indexed** array of strings `words` and a character `x`.

Return _an**array of indices** representing the words that contain the character _`x`.

**Note** that the returned array may be in **any** order.

**Example 1:**
    
    
    **Input:** words = ["leet","code"], x = "e"
    **Output:** [0,1]
    **Explanation:** "e" occurs in both words: "l** _ee_** t", and "cod _**e**_ ". Hence, we return indices 0 and 1.
    

**Example 2:**
    
    
    **Input:** words = ["abc","bcd","aaaa","cbc"], x = "a"
    **Output:** [0,2]
    **Explanation:** "a" occurs in "**_a_** bc", and "_**aaaa**_ ". Hence, we return indices 0 and 2.
    

**Example 3:**
    
    
    **Input:** words = ["abc","bcd","aaaa","cbc"], x = "z"
    **Output:** []
    **Explanation:** "z" does not occur in any of the words. Hence, we return an empty array.
    

**Constraints:**

  * `1 <= words.length <= 50`
  * `1 <= words[i].length <= 50`
  * `x` is a lowercase English letter.
  * `words[i]` consists only of lowercase English letters.

---

## 🐍 Python Solutions

**Python tests:** [`Solution2942_FindWordsContainingCharacter_Approach1_test.py`](../../../../../../test/python/strings/lc_2942_find_words_containing_character/Solution2942_FindWordsContainingCharacter_Approach1_test.py) · [`Solution2942_FindWordsContainingCharacter_Approach2_test.py`](../../../../../../test/python/strings/lc_2942_find_words_containing_character/Solution2942_FindWordsContainingCharacter_Approach2_test.py) · [`Solution2942_FindWordsContainingCharacter_Approach3_test.py`](../../../../../../test/python/strings/lc_2942_find_words_containing_character/Solution2942_FindWordsContainingCharacter_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution2942_FindWordsContainingCharacter_Approach1.py`](./Solution2942_FindWordsContainingCharacter_Approach1.py)

```python
class Solution2942_FindWordsContainingCharacter_Approach1:
    def findWordsContaining(self, words: List[str], x: str) -> List[int]:
        res = []
        n = len(words)
        for i in range(n):
            if x in words[i]:
                res.append(i)
        return res
```

### 🐍 Python 2: Easy string ->1-liner|C C++ Py3 beats 100% — [`Solution2942_FindWordsContainingCharacter_Approach2.py`](./Solution2942_FindWordsContainingCharacter_Approach2.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
Very easy. Use `find`. C code is made without any function.
**Approach**

<!-- Describe your approach to solving the problem. -->
1. Proceed

2. Python code using find is a 1-liner
3. C++ for_each version is made.
**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
$O(\sum_{w\in words}|w|)$ at worst
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
$O(1)$
**Code without using any wheels|C 0ms**

**Code|C++ 0ms**

**Python 1 -line|0ms**

_Explanation source: [original post](https://leetcode.com/problems/find-words-containing-character/solutions/6774397/)_

```python
class Solution2942_FindWordsContainingCharacter_Approach2:
    def findWordsContaining(self, words: List[str], x: str) -> List[int]:
        return [i for i, w in enumerate(words) if w.find(x)!=-1]
```

### 🐍 Python 3: 💯 Beats  | Clean ✨ | Easy to Understand 🧠 | Efficient ⚡ | Beginner-Friendly 👶 — [`Solution2942_FindWordsContainingCharacter_Approach3.py`](./Solution2942_FindWordsContainingCharacter_Approach3.py)

#### 📝 Explanation

**Intuition**

This problem asks us to find the indices of all words that contain a specific character x. We need to examine each word in the array, check if it contains the target character, and collect the indices of matching words. This is a straightforward filtering operation that maintains positional information.

**Approach**

We'll use an index-based iteration with character searching:
1. **Index iteration**: Loop through the words array using indices from 0 to len(words)-1
2. **Character containment**: For each word, check if the target character x exists using the `in` operator
3. **Index collection**: When a word contains x, append its index to the result list
4. **Sequential processing**: Process words in order to maintain index accuracy
5. **Result compilation**: Return the list of indices where matching words were found

This approach combines position tracking with content filtering to provide the required index-based results.

**Complexity**

- Time complexity: $$O(n \times m)$$
  Where n is the number of words and m is the average word length, for checking character containment in each word.

- Space complexity: $$O(k)$$
  Where k is the number of words containing the target character, for storing the result indices.

_Explanation source: [original post](https://leetcode.com/problems/find-words-containing-character/solutions/7204591/)_

```python
class Solution2942_FindWordsContainingCharacter_Approach3(object):
    def findWordsContaining(self, words, x):
        l = []
        for i in range (len(words)):
            if x in words[i]:
                l.append(i)
        return l
```
