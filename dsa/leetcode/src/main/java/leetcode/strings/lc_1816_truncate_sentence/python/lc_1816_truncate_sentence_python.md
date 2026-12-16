[← Back to Strings](../../README.md)

# 🧩 #1816 — Truncate Sentence (Python)

## 📖 Problem Statement

A **sentence** is a list of words that are separated by a single space with no leading or trailing spaces. Each of the words consists of **only** uppercase and lowercase English letters (no punctuation).

  * For example, `"Hello World"`, `"HELLO"`, and `"hello world hello world"` are all sentences.



You are given a sentence `s`​​​​​​ and an integer `k`​​​​​​. You want to **truncate** `s`​​​​​​ such that it contains only the **first** `k`​​​​​​ words. Return `s`​​​​ _​​ after**truncating** it._

**Example 1:**
    
    
    **Input:** s = "Hello how are you Contestant", k = 4
    **Output:** "Hello how are you"
    **Explanation:**
    The words in s are ["Hello", "how", "are", "you", "Contestant"].
    The first 4 words are ["Hello", "how", "are", "you"].
    Hence, you should return "Hello how are you".
    

**Example 2:**
    
    
    **Input:** s = "What is the solution to this problem", k = 4
    **Output:** "What is the solution"
    **Explanation:**
    The words in s are ["What", "is", "the", "solution", "to", "this", "problem"].
    The first 4 words are ["What", "is", "the", "solution"].
    Hence, you should return "What is the solution".

**Example 3:**
    
    
    **Input:** s = "chopper is not a tanuki", k = 5
    **Output:** "chopper is not a tanuki"
    

**Constraints:**

  * `1 <= s.length <= 500`
  * `k` is in the range `[1, the number of words in s]`.
  * `s` consist of only lowercase and uppercase English letters and spaces.
  * The words in `s` are separated by a single space.
  * There are no leading or trailing spaces.

---

## 🐍 Python Solutions

**Python tests:** [`Solution1816_TruncateSentence_Approach1_test.py`](../../../../../../test/python/strings/lc_1816_truncate_sentence/Solution1816_TruncateSentence_Approach1_test.py) · [`Solution1816_TruncateSentence_Approach2_test.py`](../../../../../../test/python/strings/lc_1816_truncate_sentence/Solution1816_TruncateSentence_Approach2_test.py)

### 🐍 Python 1: Truncate Sentence | Very Easy Approach | 100% beat time🤩 | Just 2 Lines of Code✨🔥 — [`Solution1816_TruncateSentence_Approach1.py`](./Solution1816_TruncateSentence_Approach1.py)

#### 📝 Explanation

**Intuition**

The problem asks us to return the first k words from a given sentence.
Since words in the sentence are separated by spaces, the most straightforward idea is to split the sentence into words, take the first k words, and join them back into a sentence.

**Approach**

Split the string s using space " " as the delimiter.

This produces a list of words.

Extract the first k words using slicing.

Join these k words back into a single string using spaces.

This approach is simple, readable, and efficient.

**Complexity**

*Time Complexity:*

where n is the length of the string (splitting and joining traverse the string once).

*Space Complexity:*

due to the list created by splitting the string.

_Explanation source: [original post](https://leetcode.com/problems/truncate-sentence/solutions/7526963/)_

```python
class Solution1816_TruncateSentence_Approach1:
    def truncateSentence(self, s: str, k: int) -> str:
        s=s.split(" ")[:k]
        return " ".join(s)
```

### 🐍 Python 2: Clean ✅ | Simple ✨ | Beats 💯% | 2-Liner 📝| Easy to Understand 💡  — [`Solution1816_TruncateSentence_Approach2.py`](./Solution1816_TruncateSentence_Approach2.py)

#### 📝 Explanation

**Intuition**

This problem asks us to truncate a sentence to keep only the first k words. We need to split the sentence into words, take the first k words, then reconstruct a sentence with proper spacing between words. The key is handling spaces correctly - we need spaces between words but not after the last word.

**Approach**

We'll use a split-slice-join strategy:
1. **Word extraction**: Split the sentence by spaces to get individual words
2. **Iteration control**: Loop exactly k times to process only the required words
3. **Word accumulation**: Add each word to the result string
4. **Space management**: Add spaces between words, but not after the last word
5. **Conditional spacing**: Check if current word is not the last one before adding space

This approach builds the truncated sentence incrementally while managing inter-word spacing.

**Complexity**

- Time complexity: $$O(n)$$
  Where n is the length of the original sentence, for splitting and string concatenation operations.

- Space complexity: $$O(n)$$
  We store the word list and build a new result string.

**Code (My Initial Approach)**

_Explanation source: [original post](https://leetcode.com/problems/truncate-sentence/solutions/7259015/)_

```python
class Solution1816_TruncateSentence_Approach2:
    def truncateSentence(self, s: str, k: int) -> str:
        words = s.split()
        news = ""
        for i in range(k):
            news += words[i]
            if i != k-1:
                news += " "
        return news
```
