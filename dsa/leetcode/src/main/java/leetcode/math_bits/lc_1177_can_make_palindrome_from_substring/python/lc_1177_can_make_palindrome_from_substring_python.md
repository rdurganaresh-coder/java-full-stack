[← Back to Bit Manipulation & Math](../../README.md)

# 🧩 #1177 — Can Make Palindrome from Substring (Python)

## 📖 Problem Statement

You are given a string `s` and array `queries` where `queries[i] = [left_i, right_i, k_i]`. We may rearrange the substring `s[left_i...right_i]` for each query and then choose up to `k_i` of them to replace with any lowercase English letter.

If the substring is possible to be a palindrome string after the operations above, the result of the query is `true`. Otherwise, the result is `false`.

Return a boolean array `answer` where `answer[i]` is the result of the `i^th` query `queries[i]`.

Note that each letter is counted individually for replacement, so if, for example `s[left_i...right_i] = "aaa"`, and `k_i = 2`, we can only replace two of the letters. Also, note that no query modifies the initial string `s`.

**Example :**
    
    
    **Input:** s = "abcda", queries = [[3,3,0],[1,2,0],[0,3,1],[0,3,2],[0,4,1]]
    **Output:** [true,false,false,true,true]
    **Explanation:**
    queries[0]: substring = "d", is palidrome.
    queries[1]: substring = "bc", is not palidrome.
    queries[2]: substring = "abcd", is not palidrome after replacing only 1 character.
    queries[3]: substring = "abcd", could be changed to "abba" which is palidrome. Also this can be changed to "baab" first rearrange it "bacd" then replace "cd" with "ab".
    queries[4]: substring = "abcda", could be changed to "abcba" which is palidrome.
    

**Example 2:**
    
    
    **Input:** s = "lyb", queries = [[0,1,0],[2,2,1]]
    **Output:** [false,true]
    

**Constraints:**

  * `1 <= s.length, queries.length <= 10^5`
  * `0 <= left_i <= right_i < s.length`
  * `0 <= k_i <= s.length`
  * `s` consists of lowercase English letters.

---

## 🐍 Python Solutions

**Python tests:** [`Solution1177_CanMakePalindromeFromSubstring_Approach1_test.py`](../../../../../../test/python/math_bits/lc_1177_can_make_palindrome_from_substring/Solution1177_CanMakePalindromeFromSubstring_Approach1_test.py) · [`Solution1177_CanMakePalindromeFromSubstring_Approach2_test.py`](../../../../../../test/python/math_bits/lc_1177_can_make_palindrome_from_substring/Solution1177_CanMakePalindromeFromSubstring_Approach2_test.py)

### 🐍 Python 1: python3 — [`Solution1177_CanMakePalindromeFromSubstring_Approach1.py`](./Solution1177_CanMakePalindromeFromSubstring_Approach1.py)

```python
class Solution1177_CanMakePalindromeFromSubstring_Approach1:
    def canMakePaliQueries(self, s: str, queries: List[List[int]]) -> List[bool]:
        n = len(s)
        prefix = [0] * (n + 1)

        for i in range(n):
            bit = 1 << (ord(s[i]) - ord('a'))
            prefix[i + 1] = prefix[i] ^ bit

        res = []

        for left, right, ki in queries:
            mask = prefix[right + 1] ^ prefix[left]
            odd_count = bin(mask).count('1')

            if odd_count <= 1 or ki >= odd_count // 2:
                res.append(True)
            else:
                res.append(False)

        return res
```

### 🐍 Python 2: Python 3 | Prefix Sum + Bit Manipulation + XOR | O(n) | 53 ms - Beats 87.56% | Detailed Explanation — [`Solution1177_CanMakePalindromeFromSubstring_Approach2.py`](./Solution1177_CanMakePalindromeFromSubstring_Approach2.py)

#### 📝 Explanation

**Intuition**

The idea is to keep a frequency counter of the letters from the start to a particular index. This can serve as a prefix array for finding the frequency of letters in any substring of *s*.

The next step of this idea came from the following train of thought:
1. Because we have a prefix sum array, we can get the count of frequencies of letters in any substring.
2. Because we are subtracting frequencies as a consequence of using a prefix sum array, we can only get an odd value if one of the counts is even, and the other is odd. i.e., if frequencies of a letter at indices ***q[0]*** and ***q[1]*** are both odd or both even, only then their subtraction will be even.
3. Since we only need to know whether the frequency of a letter in the prefix array is odd or even, we can use a bitmask instead of a counter.
4. Then, finding out the number of letters with an odd count between two indices, is equivalent to doing a XOR of the prefix sum values. This way, if both frequencies of a letter are odd (i.e. a 1 in the bit representation) or even (a 0 in the bit representation), then the result will be 0, otherwise 1.
5. Since we are allowed upto ***q[2]*** substitutions, and each substitution can convert 2 odd frequencies into 2 even frequencies, we need to only check if the XOR value we found in point 4 above, contains <= ***2 * q[2]*** number of bits set to 1. This stems from the idea that since we can rearrange the letters in a substring, we can form a palindrome if there are 1 or less letters having an odd frequency in the substring.

**Approach**

I initialize a *bitmask* array of length len(s) with 0's. I also have a *runningtotal* array to simplify creation of the bitmask.
For every letter in the string *s*, I see whether I currently have an odd(1) or even(0) frequency. If it is even, I set it to 1, and add $2^i$ to the bitmask, otherwise I set it to 0 and subtract $2^i$ from the bitmask. Here, i is its position in the runningtotal array, obtainable by calculating ***ord(letter) - ord('a')***.

After that, every query is an $$O(1)$$ calculation of finding out the difference between left and right indices, doing a xor, a bitcount on the xor result, and checking if there are at most *2 * q[2]* number bits set to 1.

Note that while I am using ***int.bit_count()*** function added in Python 3.10 to calculate the number of bits set to 1, there are a bunch of options with similar runtimes that can be used in a language agnostic manner:
- Using bin() and count()
- Using a bitwise and loop

Both give similar performance and can be cached if needed.

**Complexity**

- Time complexity:$$O(n)$$
We do a single pass on string s to create the bitmask array, and an $$O(1)$$ calculation per query.
<!-- Add your time complexity here, e.g. $$O(n^2)$$ -->

- Space complexity:$$O(n)$$
We are storing what is essentially a 26 bit number for every letter in s. This would be 32 bits of default integer size in a fixed type language, multiplied by the size of the string.
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

**Alternate return variable calculation**

_Explanation source: [original post](https://leetcode.com/problems/can-make-palindrome-from-substring/solutions/7347616/)_

```python
class Solution1177_CanMakePalindromeFromSubstring_Approach2:
    def canMakePaliQueries(self, s: str, queries: List[List[int]]) -> List[bool]:
        bitmask = [0]*len(s)
        runningtotal = [0]*26
        a = ord('a')
        val = 0
        for ii in range(len(s)):
            i = s[ii]
            pos = ord(i) - a
            if runningtotal[pos] == 0:
                runningtotal[pos] = 1
                val += 2**pos
            else:
                runningtotal[pos] = 0
                val -= 2**pos
            bitmask[ii] = val
        return [(bitmask[q[1]] if q[0] == 0 else bitmask[q[1]] ^ bitmask[q[0]-1]).bit_count() - 2*q[2] <= 1 for q in queries]
```
