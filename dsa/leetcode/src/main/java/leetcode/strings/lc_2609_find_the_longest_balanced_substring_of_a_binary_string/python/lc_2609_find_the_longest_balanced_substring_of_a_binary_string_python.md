[← Back to Strings](../../README.md)

# 🧩 #2609 — Find the Longest Balanced Substring of a Binary String (Python)

## 📖 Problem Statement

You are given a binary string `s` consisting only of zeroes and ones.

A substring of `s` is considered balanced if**all zeroes are before ones** and the number of zeroes is equal to the number of ones inside the substring. Notice that the empty substring is considered a balanced substring.

Return _the length of the longest balanced substring of_`s`.

A **substring** is a contiguous sequence of characters within a string.

**Example 1:**
    
    
    **Input:** s = "01000111"
    **Output:** 6
    **Explanation:** The longest balanced substring is "000111", which has length 6.
    

**Example 2:**
    
    
    **Input:** s = "00111"
    **Output:** 4
    **Explanation:** The longest balanced substring is "0011", which has length 4. 
    

**Example 3:**
    
    
    **Input:** s = "111"
    **Output:** 0
    **Explanation:** There is no balanced substring except the empty substring, so the answer is 0.
    

**Constraints:**

  * `1 <= s.length <= 50`
  * `'0' <= s[i] <= '1'`

---

## 🐍 Python Solutions

**Python tests:** [`Solution2609_FindTheLongestBalancedSubstringOfABinaryString_Approach1_test.py`](../../../../../../test/python/strings/lc_2609_find_the_longest_balanced_substring_of_a_binary_string/Solution2609_FindTheLongestBalancedSubstringOfABinaryString_Approach1_test.py) · [`Solution2609_FindTheLongestBalancedSubstringOfABinaryString_Approach2_test.py`](../../../../../../test/python/strings/lc_2609_find_the_longest_balanced_substring_of_a_binary_string/Solution2609_FindTheLongestBalancedSubstringOfABinaryString_Approach2_test.py)

### 🐍 Python 1: Python 3   ||   5 lines, iteration,  w/example   ||   T/S: 99% / 99% — [`Solution2609_FindTheLongestBalancedSubstringOfABinaryString_Approach1.py`](./Solution2609_FindTheLongestBalancedSubstringOfABinaryString_Approach1.py)

#### 📝 Explanation

[https://leetcode.com/problems/find-the-longest-balanced-substring-of-a-binary-string/submissions/926762677/](https://leetcode.com/problems/find-the-longest-balanced-substring-of-a-binary-string/submissions/926762677/)

I could be wrong, but I think that time complexity is *O*(*N* ^2) and space complexity is *O*(*N*).

_Explanation source: [original post](https://leetcode.com/problems/find-the-longest-balanced-substring-of-a-binary-string/solutions/3371757/)_

```python
class Solution2609_FindTheLongestBalancedSubstringOfABinaryString_Approach1:
    def findTheLongestBalancedSubstring(self, s: str) -> int:

        string = ''                             #  Example: "01000111101"

        for i in range(25):                     #   i    string              s     
                                                #  –––   ––––––        ––––––––––––––
            string = '0'+ string + '1'          #   0    ""           "01000111101"
            if string not in s: return 2*i      #   1    "01"         "|01|00|01|111|01|"
                                                #   2    "0011"       "010|0011|1101"
        return 50                               #   3    "000111"     "01|000111|101" 

                                                #      return 2*3 = 6
```

### 🐍 Python 2: ✅ Simple One Pass — [`Solution2609_FindTheLongestBalancedSubstringOfABinaryString_Approach2.py`](./Solution2609_FindTheLongestBalancedSubstringOfABinaryString_Approach2.py)

#### 📝 Explanation

**Approach**

We care only about substrings 0...01..1. So we go through the string and count zeros and ones. If we see 0 and there were 1s before we are not interested in this substring anymore and we reset the counters. Otherwise we keep counting 0s and 1s and for each iteration subsequence length is 2 * min(zeros, ones).

**Complexity**

- Time complexity: $$O(n)$$
- Space complexity: $$O(1)$$

_Explanation source: [original post](https://leetcode.com/problems/find-the-longest-balanced-substring-of-a-binary-string/solutions/7478486/)_

```python
class Solution2609_FindTheLongestBalancedSubstringOfABinaryString_Approach2:
    def findTheLongestBalancedSubstring(self, s: str) -> int:
        result = zeros = ones = 0
        for char in s:
            if char == "0":
                # We not interested in 1s before 0s therefore reset
                if ones > 0:
                    zeros = ones = 0
                zeros += 1
            else:
                ones += 1
            result = max(result, min(zeros, ones) * 2)

        return result
```
