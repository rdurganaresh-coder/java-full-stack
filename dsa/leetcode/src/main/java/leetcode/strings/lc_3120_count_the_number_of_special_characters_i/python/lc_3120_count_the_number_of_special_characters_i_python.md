[← Back to Strings](../../README.md)

# 🧩 #3120 — Count the Number of Special Characters I (Python)

## 📖 Problem Statement

You are given a string `word`. A letter is called **special** if it appears **both** in lowercase and uppercase in `word`.

Return the number of __**special** letters in __`word`.

**Example 1:**

**Input:** word = "aaAbcBC"

**Output:** 3

**Explanation:**

The special characters in `word` are `'a'`, `'b'`, and `'c'`.

**Example 2:**

**Input:** word = "abc"

**Output:** 0

**Explanation:**

No character in `word` appears in uppercase.

**Example 3:**

**Input:** word = "abBCab"

**Output:** 1

**Explanation:**

The only special character in `word` is `'b'`.

**Constraints:**

  * `1 <= word.length <= 50`
  * `word` consists of only lowercase and uppercase English letters.

---

## 🐍 Python Solutions

**Python tests:** [`Solution3120_CountTheNumberOfSpecialCharactersI_Approach1_test.py`](../../../../../../test/python/strings/lc_3120_count_the_number_of_special_characters_i/Solution3120_CountTheNumberOfSpecialCharactersI_Approach1_test.py) · [`Solution3120_CountTheNumberOfSpecialCharactersI_Approach2_test.py`](../../../../../../test/python/strings/lc_3120_count_the_number_of_special_characters_i/Solution3120_CountTheNumberOfSpecialCharactersI_Approach2_test.py) · [`Solution3120_CountTheNumberOfSpecialCharactersI_Approach3_test.py`](../../../../../../test/python/strings/lc_3120_count_the_number_of_special_characters_i/Solution3120_CountTheNumberOfSpecialCharactersI_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution3120_CountTheNumberOfSpecialCharactersI_Approach1.py`](./Solution3120_CountTheNumberOfSpecialCharactersI_Approach1.py)

```python
class Solution3120_CountTheNumberOfSpecialCharactersI_Approach1:
    def numberOfSpecialChars(self, word: str) -> int:
        s = set(word)
        return sum(c in s and c.upper() in s for c in string.ascii_lowercase)
```

### 🐍 Python 2: Bitset is good|beats 100% — [`Solution3120_CountTheNumberOfSpecialCharactersI_Approach2.py`](./Solution3120_CountTheNumberOfSpecialCharactersI_Approach2.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
Using bitset to solve.
**📺 Full Video Explanation (C++/Py3)**

**Approach**

<!-- Describe your approach to solving the problem. -->
1. declare `bitset<26> a=0, A=0` where `a` for lowercase, `A` for uppercase
2. Proceed the loop:

3. Proceed bitwise and `a=a&A`
4. `a.count()` is the answer.
5. Thanks to @Kostiantyn Lazukin, add a branchless variant by using `bitset<27> A[2]`; it 's to note that the binary expressions `'a'=01100001, 'A'=01000001`
6. Python has no bitset, so make a bitmask version.
7. The bitmask version for C++ in the video is added
**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
$O(n+26)$
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
$O(26)$
**Code bitset|0ms**

**C++ bitset branchless|0ms**

**bitmask|Py3 ,C++ 0ms**

_Explanation source: [original post](https://leetcode.com/problems/count-the-number-of-special-characters-i/solutions/8293641/)_

```python
class Solution3120_CountTheNumberOfSpecialCharactersI_Approach2:
    def numberOfSpecialChars(self, word: str) -> int:
        A=[0, 0]
        for c in word:
            idx=ord(c)
            isLower=idx>=97
            A[isLower]|=(1<<(31&idx))
        return (A[0]&A[1]).bit_count()
```

### 🐍 Python 3: beats 100% | Using Bit masking | O(1) space | video solution available — [`Solution3120_CountTheNumberOfSpecialCharactersI_Approach3.py`](./Solution3120_CountTheNumberOfSpecialCharactersI_Approach3.py)

#### 📝 Explanation

**Intuition**

steps:
1. marks the bits in the lower(if in lowercase) and upper (if in uppercase)
2. select the bits that are present in both lowercase and uppercase
common = lower & upper
3. count number of special letters = number of set bits in common
__builtin_popcount(common)

_Explanation source: [original post](https://leetcode.com/problems/count-the-number-of-special-characters-i/solutions/8293678/)_

```python
class Solution3120_CountTheNumberOfSpecialCharactersI_Approach3:
    def numberOfSpecialChars(self, word: str) -> int:
        lower = 0
        upper = 0

        for ch in word:
            if ch.islower():
                lower |= (1 << (ord(ch) - ord('a')))
            else:
                upper |= (1 << (ord(ch) - ord('A')))

        common = lower & upper

        # counting number of set bits
        return common.bit_count()
```
