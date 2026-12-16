[← Back to Dynamic Programming](../../README.md)

# 🧩 #1147 — Longest Chunked Palindrome Decomposition (Python)

## 📖 Problem Statement

You are given a string `text`. You should split it to k substrings `(subtext_1, subtext_2, ..., subtext_k)` such that:

  * `subtext_i` is a **non-empty** string.
  * The concatenation of all the substrings is equal to `text` (i.e., `subtext_1 + subtext_2 + ... + subtext_k == text`).
  * `subtext_i == subtext_k - i + 1` for all valid values of `i` (i.e., `1 <= i <= k`).



Return the largest possible value of `k`.

**Example 1:**
    
    
    **Input:** text = "ghiabcdefhelloadamhelloabcdefghi"
    **Output:** 7
    **Explanation:** We can split the string on "(ghi)(abcdef)(hello)(adam)(hello)(abcdef)(ghi)".
    

**Example 2:**
    
    
    **Input:** text = "merchant"
    **Output:** 1
    **Explanation:** We can split the string on "(merchant)".
    

**Example 3:**
    
    
    **Input:** text = "antaprezatepzapreanta"
    **Output:** 11
    **Explanation:** We can split the string on "(a)(nt)(a)(pre)(za)(tep)(za)(pre)(a)(nt)(a)".
    

**Constraints:**

  * `1 <= text.length <= 1000`
  * `text` consists only of lowercase English characters.

---

## 🐍 Python Solutions

**Python tests:** [`Solution1147_LongestChunkedPalindromeDecomposition_test.py`](../../../../../../test/python/dp/lc_1147_longest_chunked_palindrome_decomposition/Solution1147_LongestChunkedPalindromeDecomposition_test.py)

### 🐍 Python 1: Most Easiest Approach Without DP and Rolling Hash , Works 100 %  — [`Solution1147_LongestChunkedPalindromeDecomposition.py`](./Solution1147_LongestChunkedPalindromeDecomposition.py)

#### 📝 Explanation

**Intuition**

The problem is to divide the string text into maximmum possible substrings such that
- subtext is a non-empty string.
- The concatenation of all the substrings is equal to text (i.e., subtext1 + subtext2 + ... + subtextk == text).
- subtexti == subtextk - i + 1 for all valid values of i (i.e., 1 <= i <= k).

So In order to identify similar strings from the start and the end , I took the 4 pointer approach.
> Making 2 pointers as start and end of starting substring
Making another 2 pointers as start and end of the ending substring
<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->
I have taken 4 pointers mainly
- str1_start = 0
- str1_end = 0
- str2_start = n-1
- str2_end = n
So Now we use the while condition to ensure the str1_end does not overlap with the str2_start , and if that case arises ,then the loop will stop.

We are going to check whether the first letter and last letter is same , if not we will **increment the str1_end** and **decrement the str2_end** respectively until we find a match .

Now if we find a match then we have to update all the four pointers , Since the str1_end and str2_start updates at the end of each iteration,  We wil update the **str1_start=str1_end+1** and **str2_end=str2_start**

We have a pointer k as well to count the number of sub strings we are dividing finally ,

The totallen (totallength) variable is used to address the issue where if there exists exactly the same words from either sides and leaves no odd strings ,
Then we need to return k * 2
Or else we need to return k * 2 + 1

The total len calcualtes the length of the substrings once it is foud on the both ends.

**Complexity**

- Time complexity:
<$$O(n)$$

- Space complexity:
$$O(1)$$

_Explanation source: [original post](https://leetcode.com/problems/longest-chunked-palindrome-decomposition/solutions/6253836/)_

```python
class Solution1147_LongestChunkedPalindromeDecomposition:
    def longestDecomposition(self, text: str) -> int:
        n=len(text);k=0;totallen=0
        str1_start=0
        str1_end=0
        str2_start=n-1
        str2_end=n
        while str1_end<str2_start:
            if text[str1_start:str1_end+1]==text[str2_start:str2_end]:
                totallen+=len(text[str2_start:str2_end]*2)
                k+=1;str1_start=str1_end+1;str2_end=str2_start
            str1_end+=1;str2_start-=1
        if(totallen<n):
            return (k*2)+1
        return k*2
```
