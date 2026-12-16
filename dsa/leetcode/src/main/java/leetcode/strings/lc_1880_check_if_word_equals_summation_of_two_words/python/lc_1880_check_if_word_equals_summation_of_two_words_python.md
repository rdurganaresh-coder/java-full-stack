[← Back to Strings](../../README.md)

# 🧩 #1880 — Check if Word Equals Summation of Two Words (Python)

## 📖 Problem Statement

The **letter value** of a letter is its position in the alphabet **starting from 0** (i.e. `'a' -> 0`, `'b' -> 1`, `'c' -> 2`, etc.).

The **numerical value** of some string of lowercase English letters `s` is the **concatenation** of the **letter values** of each letter in `s`, which is then **converted** into an integer.

  * For example, if `s = "acb"`, we concatenate each letter's letter value, resulting in `"021"`. After converting it, we get `21`.



You are given three strings `firstWord`, `secondWord`, and `targetWord`, each consisting of lowercase English letters `'a'` through `'j'` **inclusive**.

Return `true` _if the**summation** of the **numerical values** of _`firstWord` _and_`secondWord` _equals the**numerical value** of _`targetWord` _, or_`false` _otherwise._

**Example 1:**
    
    
    **Input:** firstWord = "acb", secondWord = "cba", targetWord = "cdb"
    **Output:** true
    **Explanation:**
    The numerical value of firstWord is "acb" -> "021" -> 21.
    The numerical value of secondWord is "cba" -> "210" -> 210.
    The numerical value of targetWord is "cdb" -> "231" -> 231.
    We return true because 21 + 210 == 231.
    

**Example 2:**
    
    
    **Input:** firstWord = "aaa", secondWord = "a", targetWord = "aab"
    **Output:** false
    **Explanation:** 
    The numerical value of firstWord is "aaa" -> "000" -> 0.
    The numerical value of secondWord is "a" -> "0" -> 0.
    The numerical value of targetWord is "aab" -> "001" -> 1.
    We return false because 0 + 0 != 1.
    

**Example 3:**
    
    
    **Input:** firstWord = "aaa", secondWord = "a", targetWord = "aaaa"
    **Output:** true
    **Explanation:** 
    The numerical value of firstWord is "aaa" -> "000" -> 0.
    The numerical value of secondWord is "a" -> "0" -> 0.
    The numerical value of targetWord is "aaaa" -> "0000" -> 0.
    We return true because 0 + 0 == 0.
    

**Constraints:**

  * `1 <= firstWord.length, ``secondWord.length, ``targetWord.length <= 8`
  * `firstWord`, `secondWord`, and `targetWord` consist of lowercase English letters from `'a'` to `'j'` **inclusive**.

---

## 🐍 Python Solutions

**Python tests:** [`Solution1880_CheckIfWordEqualsSummationOfTwoWords_test.py`](../../../../../../test/python/strings/lc_1880_check_if_word_equals_summation_of_two_words/Solution1880_CheckIfWordEqualsSummationOfTwoWords_test.py)

### 🐍 Python 1: 1880. Check if Word Equals Summation of T... Time complexity: O(N), Space complexity: O(1) — [`Solution1880_CheckIfWordEqualsSummationOfTwoWords.py`](./Solution1880_CheckIfWordEqualsSummationOfTwoWords.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity: O(N)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O(1)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/check-if-word-equals-summation-of-two-words/solutions/6165838/)_

```python
class Solution1880_CheckIfWordEqualsSummationOfTwoWords:
    def isSumEqual(self, first_word, second_word, target_word):
        def numerical_value(s):
            numerical_val_str = ''
            len_s = len(s)
            i = 0
            while (i < len_s):
                c = s[i]
                numerical_val_str += str(ord(c) - ord('a'))
                i += 1

            return int(numerical_val_str)

        numerical_val_1 = numerical_value(first_word)
        numerical_val_2 = numerical_value(second_word)
        numerical_val_target = numerical_value(target_word)

        return numerical_val_1 + numerical_val_2 == numerical_val_target
```
