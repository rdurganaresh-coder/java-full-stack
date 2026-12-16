[← Back to Stacks & Queues](../../README.md)

# 🧩 #880 — Decoded String at Index (Python)

## 📖 Problem Statement

You are given an encoded string `s`. To decode the string to a tape, the encoded string is read one character at a time and the following steps are taken:

  * If the character read is a letter, that letter is written onto the tape.
  * If the character read is a digit `d`, the entire current tape is repeatedly written `d - 1` more times in total.



Given an integer `k`, return _the_`k^th` _letter (**1-indexed)** in the decoded string_.

**Example 1:**
    
    
    **Input:** s = "leet2code3", k = 10
    **Output:** "o"
    **Explanation:** The decoded string is "leetleetcodeleetleetcodeleetleetcode".
    The 10^th letter in the string is "o".
    

**Example 2:**
    
    
    **Input:** s = "ha22", k = 5
    **Output:** "h"
    **Explanation:** The decoded string is "hahahaha".
    The 5^th letter is "h".
    

**Example 3:**
    
    
    **Input:** s = "a2345678999999999999999", k = 1
    **Output:** "a"
    **Explanation:** The decoded string is "a" repeated 8301530446056247680 times.
    The 1^st letter is "a".
    

**Constraints:**

  * `2 <= s.length <= 100`
  * `s` consists of lowercase English letters and digits `2` through `9`.
  * `s` starts with a letter.
  * `1 <= k <= 10^9`
  * It is guaranteed that `k` is less than or equal to the length of the decoded string.
  * The decoded string is guaranteed to have less than `2^63` letters.

---

## 🐍 Python Solutions

**Python tests:** [`Solution0880_DecodedStringAtIndex_test.py`](../../../../../../test/python/stacks_queues/lc_0880_decoded_string_at_index/Solution0880_DecodedStringAtIndex_test.py)

### 🐍 Python 1: Python 3   ||   11 lines, w/ example   ||   T/S: 96%/99% — [`Solution0880_DecodedStringAtIndex.py`](./Solution0880_DecodedStringAtIndex.py)

#### 📝 Explanation

[https://leetcode.com/problems/decoded-string-at-index/submissions/1272794564/](https://leetcode.com/problems/decoded-string-at-index/submissions/1272794564/)

I could be wrong, but I think that time complexity is *O*(*N*) and space complexity is *O*(1), in which *N* ~ `len(s)`.

_Explanation source: [original post](https://leetcode.com/problems/decoded-string-at-index/solutions/2818744/)_

```python
class Solution0880_DecodedStringAtIndex:
    def decodeAtIndex(self, s: str, k: int) -> str:

        while k:
            Len = 0                                     #  Ex: s = "leet2code3"    k = 16
                                                        #           0123456789
            for i,ch in enumerate(s):
                prev = Len                              #    i    ch   Len     k
                                                        #   –––   –––  –––    ––– 
                if ch.isalpha():                        #    0     l     1     16
                    Len+= 1                             #    1     e     2
                                                        #    2     e     3
                    if Len == k: return ch              #    3     t     4
                                                        #    4     6    24
                else:                                   #  Because Len >= k, k = 1+(16-1)%4
                    Len*= int(ch)                       # 
                                                        #    0     l     0      4  
                    if Len >= k:                        #    1     e     2
                        k = 1 + (k-1)% prev             #    2     3     3
                                                        #    3     t     4
                                                        #   Because Len == k, answer is t
```
