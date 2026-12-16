[← Back to Sliding Window & Two Pointers](../../README.md)

# 🧩 #2953 — Count Complete Substrings (Python)

## 📖 Problem Statement

You are given a string `word` and an integer `k`.

A substring `s` of `word` is **complete** if:

  * Each character in `s` occurs **exactly** `k` times.
  * The difference between two adjacent characters is **at most** `2`. That is, for any two adjacent characters `c1` and `c2` in `s`, the absolute difference in their positions in the alphabet is **at most** `2`.



Return _the number of**complete** substrings of_ `word`.

A **substring** is a **non-empty** contiguous sequence of characters in a string.

**Example 1:**
    
    
    **Input:** word = "igigee", k = 2
    **Output:** 3
    **Explanation:** The complete substrings where each character appears exactly twice and the difference between adjacent characters is at most 2 are: _**igig**_ ee, igig _**ee**_ , _**igigee**_.
    

**Example 2:**
    
    
    **Input:** word = "aaabbbccc", k = 3
    **Output:** 6
    **Explanation:** The complete substrings where each character appears exactly three times and the difference between adjacent characters is at most 2 are: **_aaa_** bbbccc, aaa _**bbb**_ ccc, aaabbb _**ccc**_ , **_aaabbb_** ccc, aaa _**bbbccc**_ , _**aaabbbccc**_.
    

**Constraints:**

  * `1 <= word.length <= 10^5`
  * `word` consists only of lowercase English letters.
  * `1 <= k <= word.length`

---

## 🐍 Python Solutions

**Python tests:** [`Solution2953_CountCompleteSubstrings_test.py`](../../../../../../test/python/two_pointers/lc_2953_count_complete_substrings/Solution2953_CountCompleteSubstrings_test.py)

### 🐍 Python 1: Count Complete Substrings — [`Solution2953_CountCompleteSubstrings.py`](./Solution2953_CountCompleteSubstrings.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/count-complete-substrings/solutions/7405796/)_

```python
class Solution2953_CountCompleteSubstrings:
    def countCompleteSubstrings(self, word: str, k: int) -> int:
        n=len(word)
        last=0
        ans=0

        # aba 2

        def solve(start, end):
            unique_char=1
            result=0
            while unique_char <=26 and (unique_char*k)<=(end-start+1) :
                i=start
                d=[0]*26
                good = 0
                windowLength = unique_char*k
                for j in range(start, end+1):
                    ch =word[j]
                    d[ord(ch)-ord('a')]+=1

                    if d[ord(ch)-ord('a')]==k:
                        good+=1
                    elif d[ord(ch)-ord('a')]==k+1:
                        good-=1

                    if (j-i+1)>windowLength:
                        if d[ord(word[i])-ord('a')]==k:
                            good-=1
                        elif d[ord(word[i])-ord('a')]==k+1:
                            good+=1


                        d[ord(word[i])-ord('a')]-=1
                        i+=1

                    if good==unique_char:
                        result+=1


                unique_char+=1
            return result

        for i in range(1, n+1):
            if i==n or abs(ord(word[i])-ord(word[i-1]))>2:
                ans+=solve(last,i-1)
                last=i
        return ans
```
