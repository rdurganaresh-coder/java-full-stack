[← Back to Strings](../../README.md)

# 🧩 #2114 — Maximum Number of Words Found in Sentences (Python)

## 📖 Problem Statement

A **sentence** is a list of **words** that are separated by a single space with no leading or trailing spaces.

You are given an array of strings `sentences`, where each `sentences[i]` represents a single **sentence**.

Return _the**maximum number of words** that appear in a single sentence_.

**Example 1:**
    
    
    **Input:** sentences = ["alice and bob love leetcode", "i think so too", _"this is great thanks very much"_]
    **Output:** 6
    **Explanation:** 
    - The first sentence, "alice and bob love leetcode", has 5 words in total.
    - The second sentence, "i think so too", has 4 words in total.
    - The third sentence, "this is great thanks very much", has 6 words in total.
    Thus, the maximum number of words in a single sentence comes from the third sentence, which has 6 words.
    

**Example 2:**
    
    
    **Input:** sentences = ["please wait", _"continue to fight"_ , _"continue to win"_]
    **Output:** 3
    **Explanation:** It is possible that multiple sentences contain the same number of words. 
    In this example, the second and third sentences (underlined) have the same number of words.
    

**Constraints:**

  * `1 <= sentences.length <= 100`
  * `1 <= sentences[i].length <= 100`
  * `sentences[i]` consists only of lowercase English letters and `' '` only.
  * `sentences[i]` does not have leading or trailing spaces.
  * All the words in `sentences[i]` are separated by a single space.

---

## 🐍 Python Solutions

**Python tests:** [`Solution2114_MaximumNumberOfWordsFoundInSentences_test.py`](../../../../../../test/python/strings/lc_2114_maximum_number_of_words_found_in_sentences/Solution2114_MaximumNumberOfWordsFoundInSentences_test.py)

### 🐍 Python 1: Very Simple to understand | Easy Approach |  Count Spaces — [`Solution2114_MaximumNumberOfWordsFoundInSentences.py`](./Solution2114_MaximumNumberOfWordsFoundInSentences.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
The problem asks us to **find the sentence with the maximum number of words in an array of strings**.

Each sentence contains words separated by spaces, so the number of words in a sentence equals the number of spaces plus one.
**Approach**

<!-- Describe your approach to solving the problem. -->

Iterate through each sentence in the given array.

Split each sentence by spaces (" ") to get an array of words.

Count the number of words (i.e., the length of the split array).

Keep track of the maximum number of words found so far.

Return the maximum count after processing all sentences.

**Complexity**

- Time complexity: O(n * m)
where n is the number of sentences and m is the average length of each sentence (due to splitting).
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O(1) (ignoring the temporary split array used for counting).
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/maximum-number-of-words-found-in-sentences/solutions/7305061/)_

```python
class Solution2114_MaximumNumberOfWordsFoundInSentences:
    def mostWordsFound(self, s: List[str]) -> int:
        max_words = 0
        for sentence in s:
            cnt = len(sentence.split(" "))
            max_words = max(max_words, cnt)
        return max_words
```
