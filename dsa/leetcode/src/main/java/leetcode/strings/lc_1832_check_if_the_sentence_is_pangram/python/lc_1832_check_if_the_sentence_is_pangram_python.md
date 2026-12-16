[← Back to Strings](../../README.md)

# 🧩 #1832 — Check if the Sentence Is Pangram (Python)

## 📖 Problem Statement

A **pangram** is a sentence where every letter of the English alphabet appears at least once.

Given a string `sentence` containing only lowercase English letters, return __`true` _if_`sentence` _is a**pangram** , or _`false` _otherwise._

**Example 1:**
    
    
    **Input:** sentence = "thequickbrownfoxjumpsoverthelazydog"
    **Output:** true
    **Explanation:** sentence contains at least one of every letter of the English alphabet.
    

**Example 2:**
    
    
    **Input:** sentence = "leetcode"
    **Output:** false
    

**Constraints:**

  * `1 <= sentence.length <= 1000`
  * `sentence` consists of lowercase English letters.

---

## 🐍 Python Solutions

**Python tests:** [`Solution1832_CheckIfTheSentenceIsPangram_test.py`](../../../../../../test/python/strings/lc_1832_check_if_the_sentence_is_pangram/Solution1832_CheckIfTheSentenceIsPangram_test.py)

### 🐍 Python 1: Clean ✅ | Simple ✨ | Beats 💯% | Easy to Understand 💡 | Efficient ⚡ — [`Solution1832_CheckIfTheSentenceIsPangram.py`](./Solution1832_CheckIfTheSentenceIsPangram.py)

#### 📝 Explanation

**Intuition**

My first thought was that a pangram must contain all 26 letters of the alphabet. If the sentence is shorter than 26 characters, it can't possibly be a pangram. Then I just need to check if each letter from 'a' to 'z' appears in the sentence.

**Approach**

The solution follows a simple verification strategy:
1. First, check if the sentence length is less than 26
   - If yes, immediately return `False` since it can't contain all 26 letters
2. Loop through numbers 0 to 25 (representing the 26 letters)
3. For each number `i`, convert it to the corresponding lowercase letter:
   - `chr(97+i)` converts to a letter (97 is ASCII code for 'a')
   - When i=0, we get 'a'; when i=1, we get 'b', and so on
4. Check if this letter exists in the sentence using the `in` operator
5. If any letter is missing, return `False` immediately
6. If all 26 letters are found, return `True`

**Complexity**

- Time complexity: $$O(n)$$ We check 26 letters (constant), and for each letter, the `in` operator scans through the sentence in O(n) time where n is the sentence length. So total is O(26·n) = O(n).

- Space complexity: $$O(1)$$ We only use a constant amount of extra space for the loop variable and the character being checked. No additional data structures are created.

_Explanation source: [original post](https://leetcode.com/problems/check-if-the-sentence-is-pangram/solutions/7277627/)_

```python
class Solution1832_CheckIfTheSentenceIsPangram(object):
    def checkIfPangram(self, sentence):
        if len(sentence) < 26:
            return False

        for i in range(26):
            if chr(97+i) not in sentence:
                return False
        return True
```
