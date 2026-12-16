[← Back to Strings](../../README.md)

# 🧩 #2131 — Longest Palindrome by Concatenating Two Letter Words (Python)

## 📖 Problem Statement

You are given an array of strings `words`. Each element of `words` consists of **two** lowercase English letters.

Create the **longest possible palindrome** by selecting some elements from `words` and concatenating them in **any order**. Each element can be selected **at most once**.

Return _the**length** of the longest palindrome that you can create_. If it is impossible to create any palindrome, return `0`.

A **palindrome** is a string that reads the same forward and backward.

**Example 1:**
    
    
    **Input:** words = ["lc","cl","gg"]
    **Output:** 6
    **Explanation:** One longest palindrome is "lc" + "gg" + "cl" = "lcggcl", of length 6.
    Note that "clgglc" is another longest palindrome that can be created.
    

**Example 2:**
    
    
    **Input:** words = ["ab","ty","yt","lc","cl","ab"]
    **Output:** 8
    **Explanation:** One longest palindrome is "ty" + "lc" + "cl" + "yt" = "tylcclyt", of length 8.
    Note that "lcyttycl" is another longest palindrome that can be created.
    

**Example 3:**
    
    
    **Input:** words = ["cc","ll","xx"]
    **Output:** 2
    **Explanation:** One longest palindrome is "cc", of length 2.
    Note that "ll" is another longest palindrome that can be created, and so is "xx".
    

**Constraints:**

  * `1 <= words.length <= 10^5`
  * `words[i].length == 2`
  * `words[i]` consists of lowercase English letters.

---

## 🐍 Python Solutions

**Python tests:** [`Solution2131_LongestPalindromeByConcatenatingTwoLetterWords_Approach1_test.py`](../../../../../../test/python/strings/lc_2131_longest_palindrome_by_concatenating_two_letter_words/Solution2131_LongestPalindromeByConcatenatingTwoLetterWords_Approach1_test.py) · [`Solution2131_LongestPalindromeByConcatenatingTwoLetterWords_Approach2_test.py`](../../../../../../test/python/strings/lc_2131_longest_palindrome_by_concatenating_two_letter_words/Solution2131_LongestPalindromeByConcatenatingTwoLetterWords_Approach2_test.py) · [`Solution2131_LongestPalindromeByConcatenatingTwoLetterWords_Approach3_test.py`](../../../../../../test/python/strings/lc_2131_longest_palindrome_by_concatenating_two_letter_words/Solution2131_LongestPalindromeByConcatenatingTwoLetterWords_Approach3_test.py)

### 🐍 Python 1: 🔥SIMPLE💯 % 🎯 |✨SUPER EASY BEGINNERS 👏| JAVA | C | C++ | PYTHON| JAVASCRIPT | DART  — [`Solution2131_LongestPalindromeByConcatenatingTwoLetterWords_Approach1.py`](./Solution2131_LongestPalindromeByConcatenatingTwoLetterWords_Approach1.py)

#### 📝 Explanation

---

**🧠 Intuition**

We are given a list of two-letter words. Our task is to form the **longest possible palindrome** by concatenating these words.

A palindrome reads the same forwards and backwards. So, if we can pair a word with its reverse (like "ab" with "ba"), it will contribute to the palindrome. Also, if a word is already a palindrome (like "aa"), we can use it in the center.

---

**⚙️ Approach**

1. **Frequency Map**: Count the frequency of each word using a hash map.
2. **Pair Matching**:

   * For words that are not palindromes (e.g., "ab"), look for their reverse ("ba") and form pairs.
   * For palindromic words (e.g., "aa"), use as many pairs as possible (even count), and keep track if an odd one can go in the center.
3. **Length Calculation**:

   * Each pair contributes `4` characters to the result.
   * If there's one palindromic word left (like one "aa"), it can be placed in the middle, adding `2` to the total length.

---

**⏱ Complexity**

* **Time complexity:** $O(n)$ — We iterate over all words once and process them in constant time.
* **Space complexity:** $O(n)$ — For storing word frequencies.

---

---

 {:style='width:250px'}

_Explanation source: [original post](https://leetcode.com/problems/longest-palindrome-by-concatenating-two-letter-words/solutions/6779249/)_

```python
from collections import Counter

class Solution2131_LongestPalindromeByConcatenatingTwoLetterWords_Approach1:
    def longestPalindrome(self, words):
        freq = Counter(words)
        ans = 0
        has_center = False

        for word in list(freq.keys()):
            rev = word[::-1]
            if word == rev:
                pairs = freq[word] // 2
                ans += pairs * 4
                freq[word] -= pairs * 2
                if freq[word] == 1:
                    has_center = True
            else:
                if rev in freq:
                    pairs = min(freq[word], freq[rev])
                    ans += pairs * 4
                    freq[word] -= pairs
                    freq[rev] -= pairs

        if has_center:
            ans += 2

        return ans
```

### 🐍 Python 2: 2D array/Counter Freq count C/C++/Py3||beats 100% — [`Solution2131_LongestPalindromeByConcatenatingTwoLetterWords_Approach2.py`](./Solution2131_LongestPalindromeByConcatenatingTwoLetterWords_Approach2.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
Since each word in `words` has 2 letters, use a 2D-array `freq` to count.
Python code uses Counter which is a submodule of dict
**Approach**

<!-- Describe your approach to solving the problem. -->
[Please turn on English subtitles if necessary]
1. Declare the array `freq[26][26]={{0}}`
2. Use a loop to count `i=w[0]-'a', j=w[1]-'a';
            freq[i][j]++;` for w in `words`
3. Initialize `pal=0`
4. Deal with `fi=freq[i][i]` for i=0...25:

5. `pal+=hasDouble*2`
6. Deal with the double loop over (i, j) with i<j for i, j=0...25: `pal+=min(freq[i][j], freq[j][i])*4`
7. return `pal`
8. C code is almost the same as C++.
8. Python code uses Counter which is a submodule of dict(hashmap)
**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
$O(n+26^2)$
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
$O(26^2)$
**Code||C++/C 0ms 100%|Py3 39ms Beats 95.85%**

_Explanation source: [original post](https://leetcode.com/problems/longest-palindrome-by-concatenating-two-letter-words/solutions/6778069/)_

```python
class Solution2131_LongestPalindromeByConcatenatingTwoLetterWords_Approach2:
    def longestPalindrome(self, words: List[str]) -> int:
        freq=Counter(words)
        pal=0
        hasDouble=False
        for key, val in freq.items():
            if key[0]==key[1]:
                pal+=val//2*4
                if val&1: hasDouble=True
            elif key[0]<key[1]:
                rev=key[1]+key[0]
                pal+=min(val, freq[rev] )*4
        return pal+hasDouble*2
```

### 🐍 Python 3: ✅ Three Simple Lines of Code — [`Solution2131_LongestPalindromeByConcatenatingTwoLetterWords_Approach3.py`](./Solution2131_LongestPalindromeByConcatenatingTwoLetterWords_Approach3.py)

#### 📝 Explanation

(Disclaimer: this is not an example to follow in a real project - it is written for fun and training mostly)

_Explanation source: [original post](https://leetcode.com/problems/longest-palindrome-by-concatenating-two-letter-words/solutions/6779597/)_

```python
class Solution2131_LongestPalindromeByConcatenatingTwoLetterWords_Approach3:
    def longestPalindrome(self, a: List[str]) -> int:
        z = Counter(a)
        return (sum((min(z[s],z[s[::-1]]),z[s]//2*2)[s[0]==s[1]] for s in z)
            +any(f&1 for s,f in z.items() if s[0]==s[1]))*2
```
