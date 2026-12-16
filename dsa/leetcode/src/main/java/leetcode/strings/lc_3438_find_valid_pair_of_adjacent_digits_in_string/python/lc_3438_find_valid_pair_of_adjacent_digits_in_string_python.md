[← Back to Strings](../../README.md)

# 🧩 #3438 — Find Valid Pair of Adjacent Digits in String (Python)

## 📖 Problem Statement

You are given a string `s` consisting only of digits. A **valid pair** is defined as two **adjacent** digits in `s` such that:

  * The first digit is **not equal** to the second.
  * Each digit in the pair appears in `s` **exactly** as many times as its numeric value.



Return the first **valid pair** found in the string `s` when traversing from left to right. If no valid pair exists, return an empty string.

**Example 1:**

**Input:** s = "2523533"

**Output:** "23"

**Explanation:**

Digit `'2'` appears 2 times and digit `'3'` appears 3 times. Each digit in the pair `"23"` appears in `s` exactly as many times as its numeric value. Hence, the output is `"23"`.

**Example 2:**

**Input:** s = "221"

**Output:** "21"

**Explanation:**

Digit `'2'` appears 2 times and digit `'1'` appears 1 time. Hence, the output is `"21"`.

**Example 3:**

**Input:** s = "22"

**Output:** ""

**Explanation:**

There are no valid adjacent pairs.

**Constraints:**

  * `2 <= s.length <= 100`
  * `s` only consists of digits from `'1'` to `'9'`.

---

## 🐍 Python Solutions

**Python tests:** [`Solution3438_FindValidPairOfAdjacentDigitsInString_Approach1_test.py`](../../../../../../test/python/strings/lc_3438_find_valid_pair_of_adjacent_digits_in_string/Solution3438_FindValidPairOfAdjacentDigitsInString_Approach1_test.py) · [`Solution3438_FindValidPairOfAdjacentDigitsInString_Approach2_test.py`](../../../../../../test/python/strings/lc_3438_find_valid_pair_of_adjacent_digits_in_string/Solution3438_FindValidPairOfAdjacentDigitsInString_Approach2_test.py) · [`Solution3438_FindValidPairOfAdjacentDigitsInString_Approach3_test.py`](../../../../../../test/python/strings/lc_3438_find_valid_pair_of_adjacent_digits_in_string/Solution3438_FindValidPairOfAdjacentDigitsInString_Approach3_test.py)

### 🐍 Python 1: Python3 || 7 lines, freq counting || T/S: 99% / 93% — [`Solution3438_FindValidPairOfAdjacentDigitsInString_Approach1.py`](./Solution3438_FindValidPairOfAdjacentDigitsInString_Approach1.py)

#### 📝 Explanation

[https://leetcode.com/problems/find-valid-pair-of-adjacent-digits-in-string/submissions/1527726730/](https://leetcode.com/problems/find-valid-pair-of-adjacent-digits-in-string/submissions/1527726730/)

I could be wrong, but I think that time complexity is *O*(*N*) and space complexity is *O*(1), in which *N* ~ `len(s)`.

_Explanation source: [original post](https://leetcode.com/problems/find-valid-pair-of-adjacent-digits-in-string/solutions/6358360/)_

```python
class Solution3438_FindValidPairOfAdjacentDigitsInString_Approach1:
    def findValidPair(self, s: str) -> str:

        ctr = Counter(s)
        valid = set(digit for digit in ctr if str(ctr[digit]) == digit)

        for digit1, digit2 in pairwise(s):
            if digit1 == digit2: continue
            if digit1 in valid and digit2 in valid:
                return digit1 + digit2

        return ""
```

### 🐍 Python 2: [Python3/C++/Java/Go] Counter - Simple Solution — [`Solution3438_FindValidPairOfAdjacentDigitsInString_Approach2.py`](./Solution3438_FindValidPairOfAdjacentDigitsInString_Approach2.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->
**Code Description**

The code aims to find a pair of adjacent characters within a given string `s` that satisfies the following conditions:
1. The two characters in the pair must be different.
2. The number of times each character appears in the entire string `s` must be equal to its numerical value. For example, if the character is '3', it should appear exactly three times in the string.

**Execution Analysis**

**1. Initialization**:
   - The code starts by importing the `collections` module, which is used for its `Counter` class.
   - It then defines a class `Solution` containing the `findValidPair` method.

**2. Counting Character Frequencies**:
   - Inside `findValidPair`, `collections.Counter(s)` creates a dictionary `cnt` where each key is a character from the input string `s`, and its value is the number of times that character appears in `s`.

**3. Iterating Through the String**:
   - The code then iterates through the string `s` using a `for` loop and `enumerate` to get both the index `i` and character `c` of each element.
   - `if i == 0: continue` skips the first character since there's no preceding character to form a pair with.

**4. Checking for Valid Pair**:
   - The core logic is in the `if` statement:
     - `s[i] != s[i - 1]`: Checks if the current character is different from the previous one.
     - `cnt[s[i]] == int(s[i])`: Checks if the count of the current character equals its integer value.
     - `cnt[s[i - 1]] == int(s[i - 1])`: Checks if the count of the previous character equals its integer value.
   - If all these conditions are true, it means a valid pair is found.

**5. Returning the Result**:
   - `return s[i - 1: i + 1]`: If a valid pair is found, the function returns the two-character substring that forms the pair.
   - `return ""`: If no valid pair is found after iterating through the entire string, the function returns an empty string.

**Example**

Let's consider the string `s = "122333"`:
- `cnt` will be `{'1': 1, '2': 2, '3': 3}`.
- The loop will iterate as follows:
  - `i=1, c='2'`: `s[1] != s[0]` (2 != 1), `cnt['2'] == int('2')` (2 == 2), `cnt['1'] == int('1')` (1 == 1). All conditions are true, so "12" is returned.

**In essence, this code efficiently identifies a pair of adjacent characters in a string where each character's frequency matches its numerical value, and the characters are different. It utilizes the `Counter` class to simplify the counting process and returns the valid pair as soon as it's found.**

**Complexity**

- Time complexity: $$O(N)$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: $$O(10)$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/find-valid-pair-of-adjacent-digits-in-string/solutions/6357816/)_

```python
class Solution3438_FindValidPairOfAdjacentDigitsInString_Approach2:
    def findValidPair(self, s: str) -> str:
        cnt = collections.Counter(s)
        for i, c in enumerate(s):
            if i == 0: continue
            if s[i] != s[i - 1] and cnt[s[i]] == int(s[i]) and cnt[s[i - 1]] == int(s[i - 1]):
                return s[i - 1: i + 1] 
        return ""
```

### 🐍 Python 3: Python Elegant & Short | Counter — [`Solution3438_FindValidPairOfAdjacentDigitsInString_Approach3.py`](./Solution3438_FindValidPairOfAdjacentDigitsInString_Approach3.py)

#### 📝 Explanation

**Complexity**

- Time complexity: $$O(n)$$
- Space complexity: $$O(n)$$

_Explanation source: [original post](https://leetcode.com/problems/find-valid-pair-of-adjacent-digits-in-string/solutions/6366672/)_

```python
class Solution3438_FindValidPairOfAdjacentDigitsInString_Approach3:
    def findValidPair(self, string: str) -> str:
        count = Counter(string)

        for a, b in pairwise(string):
            if a != b and count[a] == int(a) and count[b] == int(b):
                return a + b

        return ''
```
