[← Back to Bit Manipulation & Math](../../README.md)

# 🧩 #318 — Maximum Product of Word Lengths (Python)

## 📖 Problem Statement

Given a string array `words`, return _the maximum value of_ `length(word[i]) * length(word[j])` _where the two words do not share common letters_. If no such two words exist, return `0`.

**Example 1:**
    
    
    **Input:** words = ["abcw","baz","foo","bar","xtfn","abcdef"]
    **Output:** 16
    **Explanation:** The two words can be "abcw", "xtfn".
    

**Example 2:**
    
    
    **Input:** words = ["a","ab","abc","d","cd","bcd","abcd"]
    **Output:** 4
    **Explanation:** The two words can be "ab", "cd".
    

**Example 3:**
    
    
    **Input:** words = ["a","aa","aaa","aaaa"]
    **Output:** 0
    **Explanation:** No such pair of words.
    

**Constraints:**

  * `2 <= words.length <= 1000`
  * `1 <= words[i].length <= 1000`
  * `words[i]` consists only of lowercase English letters.

---

## 🐍 Python Solutions

**Python tests:** [`Solution0318_MaximumProductOfWordLengths_test.py`](../../../../../../test/python/math_bits/lc_0318_maximum_product_of_word_lengths/Solution0318_MaximumProductOfWordLengths_test.py)

### 🐍 Python 1: [Easy Explaination] - Maximum Product of Word Lengths - Python - Bitmask — [`Solution0318_MaximumProductOfWordLengths.py`](./Solution0318_MaximumProductOfWordLengths.py)

#### 📝 Explanation

**Intuition**

Checking every pair of words character by character is wasteful. What matters is whether two words share any common letters. If we encode each word as a 26 bit mask where each bit represents a letter, we can check overlap using a single bitwise AND. Zero means no common letters and the pair is valid.

**Approach**

**Solution 1: Brute Force Character Checking**

This is the obvious first idea.

1. For every pair of words, compare their characters.

2. If any character overlaps, discard the pair.

3. Otherwise compute length product and track the maximum.

This works but it is slow because each comparison costs extra time proportional to word length.

**Solution 2: Bitmask Optimization (Optimal)**

This is the solution used in the code.

Key idea:

- Each word is represented as a 26 bit integer.

- Bit i is set if the word contains the letter chr(i + 'a').

Steps:

1. Precompute a bitmask for each word.

2. For every pair of words i and j:

   - Check if mask[i] & mask[j] == 0.

   - If true, the words share no characters.

3. Compute len(words[i]) * len(words[j]) and update the answer.

Why this works:

- Bitwise AND is constant time.

- Character overlap check becomes a single operation.

- We avoid repeated string scans completely.

Anything that checks characters repeatedly is strictly worse once you see this trick.

**Complexity**

**Solution 1: Brute Force**

Time Complexity: O(n² * L)

L is the average word length.

Space Complexity: O(1)

**Solution 2: Bitmask**

Time Complexity: O(n²)

Bit operations are constant time.

Space Complexity: O(n)

One integer mask per word.

The bitmask solution is optimal here. It trades a tiny amount of memory for a massive speedup.

_Explanation source: [original post](https://leetcode.com/problems/maximum-product-of-word-lengths/solutions/7489281/)_

```python
class Solution0318_MaximumProductOfWordLengths:
    def maxProduct(self, words: List[str]) -> int:
        #Solution2 (Optimal)
        ans = 0
        n = len(words)
        binary_rep = [0]*n
        for i in range(n):
            curr_word = words[i]
            for letter in curr_word:
                binary_rep[i] = binary_rep[i] | (1<<(ord(letter)-ord('a')))
            for j in range(i):
                if binary_rep[i] & binary_rep[j] == 0:
                    ans = max(ans, len(words[i])*len(words[j]))
        return ans
```
