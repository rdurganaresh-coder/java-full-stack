[← Back to Strings](../../README.md)

# 🧩 #2047 — Number of Valid Words in a Sentence (Python)

## 📖 Problem Statement

A sentence consists of lowercase letters (`'a'` to `'z'`), digits (`'0'` to `'9'`), hyphens (`'-'`), punctuation marks (`'!'`, `'.'`, and `','`), and spaces (`' '`) only. Each sentence can be broken down into **one or more tokens** separated by one or more spaces `' '`.

A token is a valid word if **all three** of the following are true:

  * It only contains lowercase letters, hyphens, and/or punctuation (**no** digits).
  * There is **at most one** hyphen `'-'`. If present, it **must** be surrounded by lowercase characters (`"a-b"` is valid, but `"-ab"` and `"ab-"` are not valid).
  * There is **at most one** punctuation mark. If present, it **must** be at the **end** of the token (`"ab,"`, `"cd!"`, and `"."` are valid, but `"a!b"` and `"c.,"` are not valid).



Examples of valid words include `"a-b."`, `"afad"`, `"ba-c"`, `"a!"`, and `"!"`.

Given a string `sentence`, return _the**number** of valid words in _`sentence`.

**Example 1:**
    
    
    **Input:** sentence = "_cat_ _and_  _dog_ "
    **Output:** 3
    **Explanation:** The valid words in the sentence are "cat", "and", and "dog".
    

**Example 2:**
    
    
    **Input:** sentence = "!this  1-s b8d!"
    **Output:** 0
    **Explanation:** There are no valid words in the sentence.
    "!this" is invalid because it starts with a punctuation mark.
    "1-s" and "b8d" are invalid because they contain digits.
    

**Example 3:**
    
    
    **Input:** sentence = "_alice_ _and_  _bob_ _are_ _playing_ stone-game10"
    **Output:** 5
    **Explanation:** The valid words in the sentence are "alice", "and", "bob", "are", and "playing".
    "stone-game10" is invalid because it contains digits.
    

**Constraints:**

  * `1 <= sentence.length <= 1000`
  * `sentence` only contains lowercase English letters, digits, `' '`, `'-'`, `'!'`, `'.'`, and `','`.
  * There will be at least `1` token.

---

## 🐍 Python Solutions

**Python tests:** [`Solution2047_NumberOfValidWordsInASentence_test.py`](../../../../../../test/python/strings/lc_2047_number_of_valid_words_in_a_sentence/Solution2047_NumberOfValidWordsInASentence_test.py)

### 🐍 Python 1: 2047. Number of Valid Words in a Sentence, Time complexity: O(N), Space complexity: O(N) — [`Solution2047_NumberOfValidWordsInASentence.py`](./Solution2047_NumberOfValidWordsInASentence.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity: O(N)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O(N)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/number-of-valid-words-in-a-sentence/solutions/6166525/)_

```python
class Solution2047_NumberOfValidWordsInASentence:
    def countValidWords(self, sentence: str) -> int:
        def is_valid_word(token):
            len_token = len(token)

            i = 0
            while (i < len_token):
                c = token[i]
                if (ord(c) not in range(ord('a'), ord('z') + 1)
                    and c != '-'
                    and c not in ('!', '.', ',')):
                    return False
                elif (c == '-'
                      and i > 1
                      and not token[:i].isalpha()):
                    return False
                elif (c == '-'
                      and i < len_token - 1
                      and (not token[i+1:].isalpha() and not (token[i+1:-1].isalpha() and token[-1] in ('!', '.', ',')))):
                    return False
                elif (c == '-'
                      and (i == 0 or i == len_token-1)):
                    return False
                elif (c in ('!', '.', ',')
                      and i < len_token - 1):
                    return False

                i += 1

            return True

        tokens = [t for t in sentence.split(' ') if t != '']
        count_valid_words = 0
        for token in tokens:
            print(token, is_valid_word(token))
            if (is_valid_word(token)):
                count_valid_words += 1

        return count_valid_words
```
