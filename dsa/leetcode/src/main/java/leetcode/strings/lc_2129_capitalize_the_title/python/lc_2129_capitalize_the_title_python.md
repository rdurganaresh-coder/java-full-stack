[← Back to Strings](../../README.md)

# 🧩 #2129 — Capitalize the Title (Python)

## 📖 Problem Statement

You are given a string `title` consisting of one or more words separated by a single space, where each word consists of English letters. **Capitalize** the string by changing the capitalization of each word such that:

  * If the length of the word is `1` or `2` letters, change all letters to lowercase.
  * Otherwise, change the first letter to uppercase and the remaining letters to lowercase.



Return _the**capitalized** _`title`.

**Example 1:**
    
    
    **Input:** title = "capiTalIze tHe titLe"
    **Output:** "Capitalize The Title"
    **Explanation:**
    Since all the words have a length of at least 3, the first letter of each word is uppercase, and the remaining letters are lowercase.
    

**Example 2:**
    
    
    **Input:** title = "First leTTeR of EACH Word"
    **Output:** "First Letter of Each Word"
    **Explanation:**
    The word "of" has length 2, so it is all lowercase.
    The remaining words have a length of at least 3, so the first letter of each remaining word is uppercase, and the remaining letters are lowercase.
    

**Example 3:**
    
    
    **Input:** title = "i lOve leetcode"
    **Output:** "i Love Leetcode"
    **Explanation:**
    The word "i" has length 1, so it is lowercase.
    The remaining words have a length of at least 3, so the first letter of each remaining word is uppercase, and the remaining letters are lowercase.
    

**Constraints:**

  * `1 <= title.length <= 100`
  * `title` consists of words separated by a single space without any leading or trailing spaces.
  * Each word consists of uppercase and lowercase English letters and is **non-empty**.

---

## 🐍 Python Solutions

**Python tests:** [`Solution2129_CapitalizeTheTitle_Approach1_test.py`](../../../../../../test/python/strings/lc_2129_capitalize_the_title/Solution2129_CapitalizeTheTitle_Approach1_test.py) · [`Solution2129_CapitalizeTheTitle_Approach2_test.py`](../../../../../../test/python/strings/lc_2129_capitalize_the_title/Solution2129_CapitalizeTheTitle_Approach2_test.py)

### 🐍 Python 1: 2129. Capitalize the Title, Time complexity: O(N), Space complexity: O(N) — [`Solution2129_CapitalizeTheTitle_Approach1.py`](./Solution2129_CapitalizeTheTitle_Approach1.py)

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

_Explanation source: [original post](https://leetcode.com/problems/capitalize-the-title/solutions/6166621/)_

```python
class Solution2129_CapitalizeTheTitle_Approach1:
    def capitalizeTitle(self, title):
        words = title.split(' ')

        ret_val_list = []
        for i, word in enumerate(words):
            if (len(word) <= 2):
                ret_val_list.append(word.lower())
            else:
                ret_val_list.append(word[0].upper() + word[1:].lower())

        return ' '.join(ret_val_list)
```

### 🐍 Python 2: Simple & Clean ✨ | Beats 💯% | Easy to Understand 📚 | Beginner-Friendly 👶 | Efficient ⚡ — [`Solution2129_CapitalizeTheTitle_Approach2.py`](./Solution2129_CapitalizeTheTitle_Approach2.py)

#### 📝 Explanation

**📚 Title Capitalizer | Length-Based Case Transformation**

**Intuition**

This problem asks us to capitalize a title string based on word length rules: words with 1-2 characters should be lowercase, while words with 3+ characters should be capitalized (first letter uppercase, rest lowercase). We need to process each word individually and apply the appropriate transformation based on its length.

**Approach**

We'll use a word-by-word transformation strategy:
1. **Text splitting**: Break the title into individual words using `split()`
2. **Length-based processing**: For each word, check its character count
3. **Short word handling**: Words with 1-2 characters get converted to all lowercase
4. **Long word handling**: Words with 3+ characters get capitalized (first letter upper, rest lower)
5. **In-place modification**: Update each word in the list with its transformed version
6. **Reconstruction**: Join all processed words back into a single string with spaces

This approach applies different capitalization rules based on word length to create properly formatted titles.

**Complexity**

- Time complexity: $$O(n)$$
  Where n is the total number of characters in the title, for splitting, processing, and joining operations.

- Space complexity: $$O(w)$$
  Where w is the number of words, for storing the split word list.

_Explanation source: [original post](https://leetcode.com/problems/capitalize-the-title/solutions/7194514/)_

```python
class Solution2129_CapitalizeTheTitle_Approach2:
    def capitalizeTitle(self, title: str) -> str:
        words = title.split()
        for i in range(len(words)):
            word_len = len(words[i])

            if word_len <= 2:
                words[i] = words[i].lower()
            else:
                words[i] = words[i].capitalize()

        return " ".join(words)
```
