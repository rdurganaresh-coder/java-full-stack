[← Back to Sliding Window & Two Pointers](../../README.md)

# 🧩 #1156 — Swap For Longest Repeated Character Substring (Python)

## 📖 Problem Statement

You are given a string `text`. You can swap two of the characters in the `text`.

Return _the length of the longest substring with repeated characters_.

**Example 1:**
    
    
    **Input:** text = "ababa"
    **Output:** 3
    **Explanation:** We can swap the first 'b' with the last 'a', or the last 'b' with the first 'a'. Then, the longest repeated character substring is "aaa" with length 3.
    

**Example 2:**
    
    
    **Input:** text = "aaabaaa"
    **Output:** 6
    **Explanation:** Swap 'b' with the last 'a' (or the first 'a'), and we get longest repeated character substring "aaaaaa" with length 6.
    

**Example 3:**
    
    
    **Input:** text = "aaaaa"
    **Output:** 5
    **Explanation:** No need to swap, longest repeated character substring is "aaaaa" with length is 5.
    

**Constraints:**

  * `1 <= text.length <= 2 * 10^4`
  * `text` consist of lowercase English characters only.

---

## 🐍 Python Solutions

**Python tests:** [`Solution1156_SwapForLongestRepeatedCharacterSubstring_Approach1_test.py`](../../../../../../test/python/two_pointers/lc_1156_swap_for_longest_repeated_character_substring/Solution1156_SwapForLongestRepeatedCharacterSubstring_Approach1_test.py) · [`Solution1156_SwapForLongestRepeatedCharacterSubstring_Approach2_test.py`](../../../../../../test/python/two_pointers/lc_1156_swap_for_longest_repeated_character_substring/Solution1156_SwapForLongestRepeatedCharacterSubstring_Approach2_test.py) · [`Solution1156_SwapForLongestRepeatedCharacterSubstring_Approach3_test.py`](../../../../../../test/python/two_pointers/lc_1156_swap_for_longest_repeated_character_substring/Solution1156_SwapForLongestRepeatedCharacterSubstring_Approach3_test.py)

### 🐍 Python 1: Python 3   ||   groupby, w/ example   ||   T/S: 95% / 15% — [`Solution1156_SwapForLongestRepeatedCharacterSubstring_Approach1.py`](./Solution1156_SwapForLongestRepeatedCharacterSubstring_Approach1.py)

#### 📝 Explanation

[https://leetcode.com/problems/swap-for-longest-repeated-character-substring/submissions/1274356397/](https://leetcode.com/problems/swap-for-longest-repeated-character-substring/submissions/1274356397/)

I could be wrong, but I think that time is *O*(*N*) and space is *O*(*N*), in which *N* ~ `len(text)`.

_Explanation source: [original post](https://leetcode.com/problems/swap-for-longest-repeated-character-substring/solutions/2919301/)_

```python
class Solution1156_SwapForLongestRepeatedCharacterSubstring_Approach1:
    def maxRepOpt1(self, text: str) -> int:                     #  Example:  text = "babbab"

        c = Counter(text)                                       #               c = {'a':2, 'b':4}

        ch, ct = zip(*[(k, sum(1 for _ in g))                   #              ch = ('b','a','b','a','b')
                       for k, g in groupby(text)])              #              ct = ( 1 , 1 , 2 , 1 , 1 )

        n = len(ch)

        ans = max(ct[i]+(ct[i]<c[ch[i]]) for i in range(n))     #          ans = max (2 , 2,  3,  2,  2 ) = 3

        for i in range(1, n-1):                                 #       i     sm+(sm<c[ch[i-1]])    ans
                                                                #    –––––––  ––––––––––––––––––    –––
            if ch[i-1] == ch[i+1] and ct[i] == 1:               #       0                            3
                sm = ct[i-1]+ct[i+1]                            #       1       3 + (3 < 4) = 4      4
                ans = max(ans, sm + (sm < c[ch[i-1]]))          #       2                            4
                                                                #       3       3 + (3 < 4) = 4      4
        return ans                                              #       4                            4 <–– return
```

### 🐍 Python 2: Sliding — [`Solution1156_SwapForLongestRepeatedCharacterSubstring_Approach2.py`](./Solution1156_SwapForLongestRepeatedCharacterSubstring_Approach2.py)

#### 📝 Explanation

**Intuition**

We are allowed to swap at most one pair of characters in the string.

To form the longest repeated-character substring, we can:

    Choose a character c
    Try to create the longest substring consisting mostly of c
    Allow at most one non-c character inside the window (since we can swap it)
    But we cannot exceed the total number of c available in the string

So for every character, we attempt to build the best possible window.

**Algorithm**

    Count total frequency of each character.

    For each character c:
        - Use a sliding window.
        - Maintain how many c are inside the window.
        - If the window contains more than 1 non-c, shrink it.

The valid window size is:

    min(window size, total count of c)

Return the maximum among all characters.

Complexity Analysis

Time Complexity: O(26×n)≈O(n)
Space Complexity: O(1) (since only lowercase letters)

_Explanation source: [original post](https://leetcode.com/problems/swap-for-longest-repeated-character-substring/solutions/7574306/)_

```python
from collections import Counter

class Solution1156_SwapForLongestRepeatedCharacterSubstring_Approach2:
    def maxRepOpt1(self, text: str) -> int:
        total = Counter(text)
        n = len(text)
        ans = 0

        for ch in total:
            left = 0
            count = 0  

            for right in range(n):
                if text[right] == ch:
                    count += 1

                while (right - left + 1) - count > 1:
                    if text[left] == ch:
                        count -= 1
                    left += 1

                ans = max(ans, min(right - left + 1, total[ch]))

        return ans
```

### 🐍 Python 3: Python3 | Classic Sliding Window Solution 🔥🔥🔥 — [`Solution1156_SwapForLongestRepeatedCharacterSubstring_Approach3.py`](./Solution1156_SwapForLongestRepeatedCharacterSubstring_Approach3.py)

#### 📝 Explanation

**Approach**

<!-- Describe your approach to solving the problem. -->
I solved this question with a sliding window approach.

The logic for this problem here is, we reate a frequency dicitonary to cap possible swaps, because we know we can't swap out letters if there are none to swap it with. Then for each unique character we iterate through the given string, we attempt to find the longest by trying to ignore one unmatching character if we can swap it out later.

Whenever we realize we have more than one incorrect characters or if there are no more characters we can swap with, we start to shrink the window, by removing the previous incorrect characters out of the current window along with other characters.

We then update our result every single iteration to keep our result up to date and return our result in the end.
**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
$$O(n)$$
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
$$O(1)$$
**PLEASE UPVOTE IF THIS WAS HELPFUL!!!**

_Explanation source: [original post](https://leetcode.com/problems/swap-for-longest-repeated-character-substring/solutions/7519180/)_

```python
class Solution1156_SwapForLongestRepeatedCharacterSubstring_Approach3:
    def maxRepOpt1(self, text: str) -> int:
        n = len(text)
        res = 0
        freq = {}
        for i in text:
            freq[i] = freq.get(i, 0) + 1

        for char in set(text):
            left = 0
            count = 0
            for right in range(n):
                if text[right] != char:
                    count += 1

                while count > 1 or right-left+1 > freq[char]:
                    if text[left] != char:
                        count -= 1
                    left += 1

                res = max(right-left+1, res)

        return res
```
