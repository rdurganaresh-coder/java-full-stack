[← Back to Dynamic Programming](../../README.md)

# 🧩 #2746 — Decremental String Concatenation (Python)

## 📖 Problem Statement

You are given a **0-indexed** array `words` containing `n` strings.

Let's define a **join** operation `join(x, y)` between two strings `x` and `y` as concatenating them into `xy`. However, if the last character of `x` is equal to the first character of `y`, one of them is **deleted**.

For example `join("ab", "ba") = "aba"` and `join("ab", "cde") = "abcde"`.

You are to perform `n - 1` **join** operations. Let `str_0 = words[0]`. Starting from `i = 1` up to `i = n - 1`, for the `i^th` operation, you can do one of the following:

  * Make `str_i = join(str_i - 1, words[i])`
  * Make `str_i = join(words[i], str_i - 1)`



Your task is to **minimize** the length of `str_n - 1`.

Return _an integer denoting the minimum possible length of_ `str_n - 1`.

**Example 1:**
    
    
    **Input:** words = ["aa","ab","bc"]
    **Output:** 4
    **Explanation:** In this example, we can perform join operations in the following order to minimize the length of str_2: 
    str_0 = "aa"
    str_1 = join(str_0, "ab") = "aab"
    str_2 = join(str_1, "bc") = "aabc" 
    It can be shown that the minimum possible length of str_2 is 4.

**Example 2:**
    
    
    **Input:** words = ["ab","b"]
    **Output:** 2
    **Explanation:** In this example, str_0 = "ab", there are two ways to get str_1: 
    join(str_0, "b") = "ab" or join("b", str_0) = "bab". 
    The first string, "ab", has the minimum length. Hence, the answer is 2.
    

**Example 3:**
    
    
    **Input:** words = ["aaa","c","aba"]
    **Output:** 6
    **Explanation:** In this example, we can perform join operations in the following order to minimize the length of str_2: 
    str_0 = "aaa"
    str_1 = join(str_0, "c") = "aaac"
    str_2 = join("aba", str_1) = "abaaac"
    It can be shown that the minimum possible length of str_2 is 6.
    

**Constraints:**

  * `1 <= words.length <= 1000`
  * `1 <= words[i].length <= 50`
  * Each character in `words[i]` is an English lowercase letter

---

## 🐍 Python Solutions

**Python tests:** [`Solution2746_DecrementalStringConcatenation_test.py`](../../../../../../test/python/dp/lc_2746_decremental_string_concatenation/Solution2746_DecrementalStringConcatenation_test.py)

### 🐍 Python 1: Bottom-Up DP In Python with detailed explanation — [`Solution2746_DecrementalStringConcatenation.py`](./Solution2746_DecrementalStringConcatenation.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
For each word in words array, we can append it or prepend it into the previously created string.
Our goal is to check every combinations and find minimum length in them.
If we implement brute-force approach, we must check every combinations. the algorithm will have O(2^(n-1)) complexity, it is too slow to be allow.

Noticing that: If this problem did not have constraint when combine string, then it simply become: calculating sum of all words'length, however, there is  constraint when we combine string:
> However, if the last character of x is equal to the first character of y, one of them is deleted.

What we can do about this constraint? We just need to check if there is overlap when concatenating the string, it is crucial point.

When we combine words, depends on whether or not the current words is appended or prepended into the string, the length may vary.

When Appended, the end of the current word will become the end of new word
When Prepended, the start of current word will become the start of new word.

**Approach**

<!-- Describe your approach to solving the problem. -->

**State**

Let Dp[i][first][last] become minimum length of word at i, whose first and last characters are first and last respectively.
Because, words are english lowercase, so its possible code is from 0-25
We create a 3D matrix:  n * 26 * 26
**Base case**

 dp[0][words[0][0]][words[0][-1]] is lenght of words[0]
**Recursion relation**

At each i from 1 to n, we will loop through 26 **start** characters and then 26 **end** characters.

If we append words[i] to the string, then :
When end == first word of the current word, we will -1 from the combined string'length
dp[i][start][last] = min(dp[i][start][last],dp[i-1][start][end] + size - (end == first))

Repeat the same for prepending case:
dp[i][first][end] = min(dp[i][first][end], dp[i-1][s][end] + size - (last == start))

Finally we will calculate min value from all combination at dp[-1]

**Complexity**

- Time complexity: O(n * 26^2)

<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O(n*26^2)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/decremental-string-concatenation/solutions/6956665/)_

```python
class Solution2746_DecrementalStringConcatenation:
    def minimizeConcatenatedLength(self, words: List[str]) -> int:
        # Set Max possible length of the words. Because each word can have max 50 characters and there would be 1000 words in the words array, so maximum possible lenght could be 50000, 50001 is edge value.
        # By doing so, we can avoid checking if the value is max or not (if we use MAX_INT, we should not add into it anymore when it is MAX), saving one operation. 
        MAX_POSSIBLE_VALUE = 50001 
        n = len(words)
        # dp[i][start][end] is minimum length of a string which  starts with words[i][0] and ends with words[i][-1].
        dp = [[[MAX_POSSIBLE_VALUE for i in range(26) ] for i in range(26) ] for i in range(n)]
        w1 = words[0]
        dp[0][toOrd(w1[0])][toOrd(w1[-1])] = len(w1) # Base case for the first words is always its length
        for i in range(1,n):
            # Loop through words from 1 - n
            first = toOrd(words[i][0]) 
            last = toOrd(words[i][-1])
            size = len(words[i])
            for s in range(26):
                for e in range(26):
                    # loop through 26 characters and calculate 2 case.
                    # 1: when the current word is appended into the previous word
                    dp[i][s][last] = min(dp[i][s][last], dp[i-1][s][e] + size - (e == first))
                    # 1: when the current word is prepended into the previous word
                    dp[i][first][e] = min(dp[i][first][e], dp[i-1][s][e] + size - (last == s))
        res = MAX_POSSIBLE_VALUE
        for s in range(26):
            # Find min value
            for e in range(26):
                res = min(res,dp[-1][s][e])
        return res




def toOrd(s):
    # return alphabet decimal value 0-25
    return ord(s) % 97
```
