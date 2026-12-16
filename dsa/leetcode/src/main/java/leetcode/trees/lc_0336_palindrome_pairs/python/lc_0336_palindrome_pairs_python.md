[← Back to Trees & Tries](../../README.md)

# 🧩 #336 — Palindrome Pairs (Python)

## 📖 Problem Statement

You are given a **0-indexed** array of **unique** strings `words`.

A **palindrome pair** is a pair of integers `(i, j)` such that:

  * `0 <= i, j < words.length`,
  * `i != j`, and
  * `words[i] + words[j]` (the concatenation of the two strings) is a palindrome.



Return _an array of all the**palindrome pairs** of _`words`.

You must write an algorithm with `O(sum of words[i].length)` runtime complexity.

**Example 1:**
    
    
    **Input:** words = ["abcd","dcba","lls","s","sssll"]
    **Output:** [[0,1],[1,0],[3,2],[2,4]]
    **Explanation:** The palindromes are ["abcddcba","dcbaabcd","slls","llssssll"]
    

**Example 2:**
    
    
    **Input:** words = ["bat","tab","cat"]
    **Output:** [[0,1],[1,0]]
    **Explanation:** The palindromes are ["battab","tabbat"]
    

**Example 3:**
    
    
    **Input:** words = ["a",""]
    **Output:** [[0,1],[1,0]]
    **Explanation:** The palindromes are ["a","a"]
    

**Constraints:**

  * `1 <= words.length <= 5000`
  * `0 <= words[i].length <= 300`
  * `words[i]` consists of lowercase English letters.

---

## 🐍 Python Solutions

**Python tests:** [`Solution0336_PalindromePairs_test.py`](../../../../../../test/python/trees/lc_0336_palindrome_pairs/Solution0336_PalindromePairs_test.py)

### 🐍 Python 1: 🔄 Palindrome Pairs: Efficient String Matching with HashMap Magic — [`Solution0336_PalindromePairs.py`](./Solution0336_PalindromePairs.py)

#### 📝 Explanation

**🔄 Palindrome Pairs: Efficient String Matching with HashMap Magic**

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
The key insight is that for two words to form a palindrome when concatenated, one must be (partially or fully) the reverse of the other. Instead of checking every pair (which would be O(n²)), we can store reversed words in a HashMap for O(1) lookups. We then check three scenarios:
1. Empty string pairs with any palindrome word
2. A word's prefix matches a reversed word, and the remaining suffix is a palindrome
3. A word's suffix matches a reversed word, and the remaining prefix is a palindrome

**Approach**

<!-- Describe your approach to solving the problem. -->
1. **Build a reverse map**: Store each word's reverse with its index for quick lookup
2. **Handle empty strings**: If an empty string exists, pair it with all palindromic words
3. **Split and check**: For each word, split it at every position:
   - Check if the left part's reverse exists AND the right part is a palindrome
   - Check if the right part's reverse exists AND the left part is a palindrome
4. Ensure we don't pair a word with itself using index checks

**Complexity**

- Time complexity: $$O(n \cdot k^2)$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
Where n is the number of words and k is the average word length. We iterate through each word (n), split at each position (k), and check palindrome (k)

- Space complexity: $$O(n \cdot k)$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
HashMap stores n words, each of average length k

_Explanation source: [original post](https://leetcode.com/problems/palindrome-pairs/solutions/7466347/)_

```python
class Solution0336_PalindromePairs:
    def isPalindrome(self, s: str) -> bool:
        return s == s[::-1]

    def palindromePairs(self, words: List[str]) -> List[List[int]]:
        ans = []
        word_map = {}

        # Store reversed words with their indices
        for i, word in enumerate(words):
            word_map[word[::-1]] = i

        # Handle empty string case
        if "" in word_map:
            empty_idx = word_map[""]
            for i, word in enumerate(words):
                if word != "" and self.isPalindrome(word):
                    ans.append([i, empty_idx])

        # Check all splits of each word
        for i, word in enumerate(words):
            for j in range(len(word)):
                left = word[:j + 1]
                right = word[j + 1:]

                if left in word_map and self.isPalindrome(right) and word_map[left] != i:
                    ans.append([i, word_map[left]])

                if right in word_map and self.isPalindrome(left) and word_map[right] != i:
                    ans.append([word_map[right], i])

        return ans
```
